# Design Smells Analysis

## Identified Design Smells

### 1. Feature Envy (FaviconDownloader & FaviconExtractor)
**Problem:**
- The `FaviconDownloader` class relies heavily on `FaviconExtractor` to process the HTML page and extract the favicon.
- This suggests `FaviconDownloader` has knowledge about `FaviconExtractor`'s internal logic, violating encapsulation.

**Evidence:**
- `FaviconDownloader` creates an instance of `FaviconExtractor` and calls its `readPage()` method directly.
- High coupling between the two classes.

**Refactoring Suggestion:**
- Move the responsibility of downloading the favicon to `FaviconExtractor` so that `FaviconDownloader` only interacts with high-level methods.

---

### 2. God Class (FaviconDownloader)
**Problem:**
- `FaviconDownloader` handles multiple responsibilities:
  - Extracting favicon URLs from web pages.
  - Guessing favicon locations.
  - Downloading favicon files.
  - Handling MIME types.

**Evidence:**
- The class has more than **100 lines** of code.
- It contains multiple unrelated methods (`downloadFaviconFromPage()`, `getFaviconUrl()`, `downloadFavicon()`), violating the **Single Responsibility Principle (SRP)**.

**Refactoring Suggestion:**
- Split this class into multiple smaller classes:
  - `FaviconUrlExtractor` (for finding favicon URLs).
  - `FaviconDownloader` (for handling file downloads).
  - `MimeTypeHandler` (for managing MIME type mappings).

---

### 3. Inappropriate Intimacy (RssExtractor & FeedChooserStrategy)
**Problem:**
- `RssExtractor` extracts a list of feed URLs, but `FeedChooserStrategy` is responsible for selecting one.

**Evidence:**
- `FeedChooserStrategy.guess(List<String> feedList)` directly accesses the feed list extracted by `RssExtractor`, creating unnecessary dependency.

**Refactoring Suggestion:**
- Move the feed selection logic inside `RssExtractor`, reducing unnecessary class dependency.

---

### 4. Magic Strings (FaviconExtractor & RssExtractor)
**Problem:**
- The code relies on hardcoded strings for detecting favicon and feed URLs.

**Evidence:**
- `FaviconExtractor`: "shortcut icon", "icon".
- `RssExtractor`: "alternate", "application/rss+xml", "application/atom+xml".

**Refactoring Suggestion:**
- Replace hardcoded values with constants or an Enum.

---

### 5. Lack of Proper Exception Handling (Multiple Classes)
**Problem:**
- The classes catch exceptions but don't always handle them properly.

**Evidence:**
- Example from `FaviconDownloader`:
  ```java
  catch (Exception e) {
      log.error("Error extracting icon from feed HTML page", e);
  }
  ```
  - The program logs the error but does not provide fallback behavior.

**Refactoring Suggestion:**
- Use a more structured exception-handling mechanism:
  - Implement specific exception types (e.g., `FaviconDownloadException`).
  - Use fallback mechanisms for missing favicon or feeds.

---

### 6. Violation of Open-Closed Principle (FaviconDownloader MIME Type Map)
**Problem:**
- `FAVICON_MIME_TYPE_MAP` is a fixed immutable map.

**Evidence:**
- Declared as:
  ```java
  final public ImmutableMap<String, String> FAVICON_MIME_TYPE_MAP = new ImmutableMap.Builder<String, String>()
  ```
- If a new image type needs to be supported, the class must be modified.

**Refactoring Suggestion:**
- Make this configurable by:
  - Storing MIME types in an external file or database.
  - Allowing runtime modifications via a configuration class.

---

# Designite Design smells :

Here's the classification based on the number of occurrences for each code smell:
1. **Unutilized Abstraction**: 51 instances  
2. **Deficient Encapsulation**: 7 instances  
3. **Insufficient Modularization**: 7 instances  
4. **Broken Modularization**: 3 instances  
5. **Cyclic-Dependent Modularization**: 3 instances  
6. **Unnecessary Abstraction**: 2 instances  

These appear to be metrics or issues related to software design and architecture.

1. **Unutilized Abstraction (51 instances)**  
   - **What it means**: This occurs when abstract classes, interfaces, or methods are created but not actually used in the codebase. It can lead to unnecessary complexity without providing any benefit.
   - **Implication**: High numbers (like 51) suggest over-engineering. It can make the code harder to maintain and understand.
   - **Action**: Review and remove unnecessary abstractions unless they’re intended for future extensibility.

2. **Deficient Encapsulation (7 instances)**  
   - **What it means**: This happens when internal details of a class are exposed unnecessarily, breaking the principle of encapsulation. It often leads to tight coupling and fragile code.
   - **Implication**: While not as high as unutilized abstraction, 7 instances could still indicate classes exposing too many details, making the system harder to maintain.
   - **Action**: Restrict access to class members using access modifiers (e.g., `private`, `protected`).

3. **Insufficient Modularization (7 instances)**  
   - **What it means**: The code lacks proper separation into modules, making it harder to maintain, scale, or test.
   - **Implication**: These 7 instances suggest areas of the code might be too monolithic or intertwined.
   - **Action**: Refactor code into more discrete, independent modules with clear responsibilities.

4. **Broken Modularization (3 instances)**  
   - **What it means**: Modules are not correctly implemented or separated, leading to functionality bleeding across modules.
   - **Implication**: Although only 3 instances, these could cause significant issues in maintainability and scalability.
   - **Action**: Re-evaluate the design of these modules to ensure clear boundaries and responsibilities.

5. **Cyclic-Dependent Modularization (3 instances)**  
   - **What it means**: This refers to modules that depend on each other in a cycle, which can lead to issues like infinite loops, difficult debugging, and brittle code.
   - **Implication**: Cyclic dependencies can severely affect the stability and testability of the system.
   - **Action**: Refactor to break these cycles, possibly through dependency inversion or creating intermediary layers.

6. **Unnecessary Abstraction (2 instances)**  
   - **What it means**: Similar to unutilized abstraction, but in this case, abstraction exists where simpler, more direct solutions would suffice.
   - **Implication**: While only 2 instances, unnecessary abstractions can make code more complex than needed.
   - **Action**: Simplify these areas to reduce cognitive load.

---

### Overall Analysis:
- The **most critical issue** is the **51 instances of unutilized abstraction**. This suggests a pattern of overengineering or speculative design.
- The **modularization issues** (13 instances total across insufficient, broken, and cyclic dependencies) suggest structural design problems that could impact maintainability.
- The **encapsulation issues** indicate some potential breaches in good object-oriented design principles, though not overwhelming in number.

### Suggested Next Steps:
1. Prioritize reviewing areas with **unutilized abstraction**—this is the biggest pain point.
2. Address **modularization issues**, especially cyclic dependencies, as they can cause serious runtime issues.
3. Tackle **encapsulation** and **unnecessary abstraction** to clean up and simplify the code.

---

# Code Quality Report for `reader/core` by SonarQube

## Summary

> | Module        | Lines of Code | Bugs | Vulnerabilities | Code Smells | Security Hotspots | Coverage | Duplications |
> |---------------|---------------|------|-----------------|-------------|-------------------|----------|--------------|
> | **Total**     | 6,247         | 8    | 2               | 178         | 6                 | 0.0%     | 5.6%         |
> | `constant`    | 24            | 0    | 0               | 0           | 1                 | 0.0%     | 0.0%         |
> | `dao`         | 3,230         | 1    | 2               | 92          | 1                 | 0.0%     | 2.2%         |
> | `event`       | 140           | 0    | 0               | 0           | 0                 | 0.0%     | 0.0%         |
> | `listener`    | 511           | 3    | 0               | 30          | 4                 | 0.0%     | 9.5%         |
> | `model`       | 1,230         | 1    | 0               | 12          | 0                 | 0.0%     | 15.7%        |
> | `service`     | 521           | 0    | 0               | 20          | 0                 | 0.0%     | 0.0%         |
> | `util`        | 591           | 3    | 0               | 24          | 0                 | 0.0%     | 0.0%         |

---

## Analysis

### **1. Bugs and Vulnerabilities**
- **High Bugs Concentration:**  
  - The `reader/core` module has a total of **8 bugs**, with `listener` and `util` contributing the most (3 bugs each).
  - `dao` and `model` have 1 bug each.
  
- **Vulnerabilities:**  
  - Only the `dao` module reports vulnerabilities (**2** in total), indicating a potential security concern in the data access layer.

### **2. Code Smells**
- **Overall Code Smells:**  
  - The project has **178 code smells**, with `dao` contributing **92**, which is over 50% of the total.
  - `listener` also has a notable number of code smells (**30**).
  
- **Clean Modules:**  
  - The `constant` and `event` modules are completely free from code smells.

### **3. Security Hotspots**
- **Security Concerns:**  
  - The `listener` module has **4 security hotspots**, which is the highest in the project.
  - The `constant` and `dao` modules have **1** security hotspot each.

### **4. Test Coverage**
- **Coverage Issues:**  
  - **0.0% test coverage** across all modules is not because there are no tests. but we are not running the tests because, all the reader-web testcases are giving Binding errors. this issue should have to be solved.

### **5. Code Duplication**
- **Duplications Identified:**  
  - The `model` module has the highest duplication rate at **15.7%**, which could lead to maintenance difficulties and higher chances of introducing bugs.
  - `listener` also has a significant duplication rate of **9.5%**.
  - `dao` has **2.2%** duplications, while other modules have none.

---

## Recommendations

1. **Address Critical Bugs and Vulnerabilities:**
   - Focus on resolving bugs in the `listener` and `util` modules.
   - Address the vulnerabilities in the `dao` module immediately to mitigate security risks.

2. **Reduce Code Smells:**
   - Refactor the `dao` and `listener` modules to reduce code smells and improve maintainability.

3. **Increase Test Coverage:**
   - Introduce unit and integration tests across all modules to improve test coverage.
   - Prioritize testing for `dao`, `listener`, and `util` as they have the most issues.

4. **Eliminate Code Duplication:**
   - Refactor duplicated code in the `model` and `listener` modules to enhance maintainability.

5. **Review Security Hotspots:**
   - Conduct a security review of the `listener`, `dao`, and `constant` modules to address the identified hotspots.

---
