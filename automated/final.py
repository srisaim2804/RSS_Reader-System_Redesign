import os
import subprocess
import requests
from google import genai
from pydantic import BaseModel
import json
from github import Github  # For GitHub PR handling
from git import Repo  # For local repository management

# Function to get issues from SonarQube
def get_issues():
    SONAR_HOST_URL = "http://localhost:9000"
    PROJECT_KEY = "some"  # Replace with your SonarQube project key

    api_url = f"{SONAR_HOST_URL}/api/issues/search"
    params = {"componentKeys": PROJECT_KEY, "ps": 3}
    auth = (SONAR_TOKEN, "")

    try:
        response = requests.get(api_url, params=params, auth=auth)
        response.raise_for_status()
        issues_data = response.json().get("issues", [])
        final_issues = []

        for each_issue in issues_data:
            issue_details = {
                "severity": each_issue.get("severity", "N/A"),
                "file_location": each_issue.get("component", "N/A"),
                "line_of_function": each_issue.get("line", "N/A"),
                "message": each_issue.get("message", "N/A"),
                "issue_type": each_issue.get("type", "N/A"),
                "scope_of_issue": each_issue.get("scope", "N/A"),
                "time_needed_to_solve": each_issue.get("effort", "N/A")
            }
            final_issues.append(issue_details)

        return final_issues

    except requests.exceptions.RequestException as e:
        print(f"An error occurred: {e}")
        return []


class Answer(BaseModel):
    file_name: str
    refactored_file_data: list[str]

# Function to send data to LLM
def send_data_to_llm(data):
    api_key_val = os.getenv("GEMINI_API_KEY")
    if not api_key_val:
        print("GEMINI_API_KEY is not set in environment variables.")
        return None

    client = genai.Client(api_key=api_key_val)
    response = client.models.generate_content(
        model='gemini-2.0-flash',
        contents='I am providing you file data and issues in it. Please refactor the file and give only the refactored file.: ' + data,
        config={'response_mime_type': 'application/json', 'response_schema': Answer},
    )

    try:
        Refactored_File = response.parsed
        return Refactored_File
    except Exception as e:
        print(f"Error parsing response: {e}")
        return None


# Clone the repository
def clone_repo(repo_url, clone_dir):
    if not os.path.exists(clone_dir):
        os.makedirs(clone_dir)

    repo_name = repo_url.rstrip('/').split('/')[-1].replace('.git', '')
    repo_path = os.path.join(clone_dir, repo_name)

    if os.path.exists(repo_path):
        print(f"Repository already cloned at {repo_path}")
    else:
        print(f"Cloning repository from {repo_url}...")
        Repo.clone_from(repo_url, repo_path)

    return repo_path


# Read a file from the repo
def read_a_file(path_dir, file_name):
    file_name = file_name.split(':')[-1]
    file_name = file_name.replace('/', os.sep)
    full_path = os.path.join(path_dir, file_name)

    if os.path.exists(full_path):
        with open(full_path, 'r', encoding='utf-8') as file:
            return file.read()
    print(f"{file_name} not found in the repository.")
    return None


# Write refactored data back to file
def write_to_file(repo_path, file_name, refactored_data):
    file_name = file_name.split(':')[-1].replace('/', os.sep)
    file_path = os.path.join(repo_path, file_name)

    try:
        with open(file_path, 'w', encoding='utf-8') as file:
            file.write("\n".join(refactored_data))
        print(f"Successfully wrote refactored data to {file_path}")
    except Exception as e:
        print(f"Failed to write to {file_path}: {e}")


# Create a pull request using PyGithub
def create_pull_request(repo_path, github_token, repo_owner, repo_name, pr_title, pr_body):
    try:
        # Initialize the local repository
        repo_local = Repo(repo_path)
        origin = repo_local.remote(name='origin')
        
        # Ensure we're starting from the master/main branch
        base_branch = "master"
        automate_branch = "automate"

        repo_local.git.checkout(base_branch)
        repo_local.git.pull()

        # Create and switch to the automate branch
        try:
            repo_local.git.checkout('-b', automate_branch)
        except Exception:
            print(f"Branch '{automate_branch}' already exists. Switching to it.")
            repo_local.git.checkout(automate_branch)
            
            # Rebase to update local branch with remote changes
            try:
                repo_local.git.pull('--rebase', origin.name, automate_branch)
            except Exception as e:
                print(f"Rebase failed: {e}")
                # If rebase fails, you may need to resolve conflicts or force push if safe

        # Add, commit, and push changes
        repo_local.git.add(A=True)
        repo_local.index.commit("Automated refactoring fixes")

        try:
            repo_local.git.push('--set-upstream', origin.name, automate_branch)
        except Exception as e:
            print(f"Push failed due to non-fast-forward: {e}")
            print("Force pushing as the branch is used for automation...")
            repo_local.git.push('--force', origin.name, automate_branch)

        # Create the pull request
        g = Github(github_token)
        repo = g.get_repo(f"{repo_owner}/{repo_name}")

        pr = repo.create_pull(
            title=pr_title,
            body=pr_body,
            head=automate_branch,
            base=base_branch
        )

        print(f"Pull request created: {pr.html_url}")

        # Optionally, merge the PR automatically
        pr.merge(merge_method="squash")
        print("Pull request merged successfully.")

    except Exception as e:
        print(f"Failed to create pull request: {e}")



# Main execution
repo_url = "https://github.com/SE-course-serc/project-1-team-10.git"
# github_token = os.getenv("GITHUB_TOKEN")  # Set this in your environment for security
repo_owner = "SE-course-serc"
repo_name = repo_url.rstrip('/').split('/')[-1].replace('.git', '')
pr_title = "Refactor code based on LLM suggestions"
clone_dir = "cloned_repos"

try:
    repo_path = clone_repo(repo_url, clone_dir)
except Exception as e:
    print("Unable to clone the repo:", e)
    exit()

issues = get_issues()
if not issues:
    print("No issues found.")
    exit()

for each_issue in issues:
    file_name = each_issue["file_location"]
    file_data = read_a_file(repo_path, file_name)
    if file_data:
        each_issue["file_Data"] = file_data

one_file_data = json.dumps(issues[1], indent=4)
print("------ Generating response ----------")
response = send_data_to_llm(one_file_data)
# response = True

if response:
    write_to_file(repo_path, response.file_name, response.refactored_file_data)
    create_pull_request(repo_path, github_token, repo_owner, repo_name, pr_title, "Generated by GEMINI LM")
else:
    print("No response from LLM.")
