## Design Smells in SearchResource.java
### File_Path: reader-web/src/main/java/com/sismics/reader/rest/resource/SearchResource.java

## **1) Unutilized Abstraction** 
### **Definition:**
Unutilized Abstraction occurs when a class extends another class but does not utilize the inherited functionality, making the inheritance unnecessary. This introduces unnecessary complexity and reduces code maintainability.

### **How It Applies to `SearchResource`:**
`SearchResource` extends `BaseResource`, but there is no indication that it uses any functionality provided by `BaseResource`. If `BaseResource` has methods or properties that are not leveraged by `SearchResource`, then the inheritance is redundant and should be reconsidered.

### **Potential Issues:**
- Unnecessary inheritance increases complexity without adding value.
- The child class is coupled to a parent class, reducing flexibility.
- If `BaseResource` changes, `SearchResource` might be affected, even if it doesn’t use its functionality.
- Violates the **Interface Segregation Principle (ISP)** and **Single Responsibility Principle (SRP)** by introducing unneeded dependencies.

## **2) Broken Hierarchy** 
### **Definition:**
Broken Hierarchy occurs when a subclass incorrectly inherits from a parent class in a way that breaks the logical relationship or contracts between them. This can lead to issues like:
- The subclass overriding methods incorrectly.
- The subclass failing to follow the behavior expected by the parent.
- Methods in the parent class that do not apply to the subclass.

### **How It Applies to `SearchResource`:**
- `SearchResource` inherits from `BaseResource`, but `BaseResource` might not be designed for REST resources dealing with search operations.
- If `BaseResource` contains unrelated methods or responsibilities, `SearchResource` is inheriting unnecessary complexity.
- If `BaseResource` enforces behavior that doesn’t align with `SearchResource`, the hierarchy is broken.

### **Potential Issues:**
- **Incorrect behavior propagation**: If `BaseResource` enforces behaviors like logging, security, or validation in a way that doesn’t fit `SearchResource`, bugs can emerge.
- **Inflexibility**: `SearchResource` cannot be easily modified or reused without affecting BaseResource.
- **Liskov Substitution Principle (LSP) violation**: If `SearchResource` cannot fully behave like `BaseResource`, the hierarchy is broken.

## **Refactoring The Code:**
### **1) Remove Unnecessary Inheritance (Fix Unutilized Abstraction):**
If SearchResource does not need the functionality of BaseResource, remove the inheritance:
```
public class SearchResource {
    // Remove BaseResource extension
}

```
If `BaseResource` contains necessary authentication or common utilities, use composition instead of inheritance:
```
public class SearchResource {
    private final BaseResource baseResource;

    public SearchResource() {
        this.baseResource = new BaseResource();
    }

    private boolean authenticate() {
        return baseResource.authenticate(); // Use delegation
    }
}
```
This follows the **Composition Over Inheritance** principle.

### **2) Redesign the Class Hierarchy (Fix Broken Hierarchy):**
- If `BaseResource` enforces behaviors that don’t fit SearchResource, we need to separate concerns.
- If authentication is the only reason for inheritance, move it to a utility class or interface.

Instead of forcing SearchResource to inherit from BaseResource, create an Authenticatable interface:
```
public interface Authenticatable {
    boolean authenticate();
}
```
Now, `SearchResource` can implement authentication separately:
```
public class SearchResource implements Authenticatable {
    private final AuthenticationService authService;

    public SearchResource() {
        this.authService = new AuthenticationService();
    }

    @Override
    public boolean authenticate() {
        return authService.authenticateUser();
    }
}
```
This ensures:
- **Loose coupling**: SearchResource is not tied to BaseResource.
- **High cohesion**: The class only deals with search operations.
- **Better testability**: We can mock authentication separately.

### **3) Improve Search Implementation:**
The existing search logic has some issues:
- It directly interacts with `IndexingService`, making it harder to test.
- The response-building logic is mixed within the method.

We can move search-related logic to a separate class:
```
public class SearchService {
    private final IndexingService indexingService;

    public SearchService() {
        this.indexingService = AppContext.getInstance().getIndexingService();
    }

    public PaginatedList<UserArticleDto> searchArticles(String userId, String query, int offset, int limit) {
        return indexingService.searchArticles(userId, query, offset, limit);
    }
}
```
Now, `SearchResource` is cleaner:
```
@Path("/search")
public class SearchResource implements Authenticatable {
    private final SearchService searchService;

    public SearchResource() {
        this.searchService = new SearchService();
    }

    @GET
    @Path("{query: .+}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get(
            @PathParam("query") String query,
            @QueryParam("limit") Integer limit,
            @QueryParam("offset") Integer offset) throws JSONException {
        
        if (!authenticate()) {
            throw new ForbiddenClientException();
        }

        ValidationUtil.validateRequired(query, "query");

        try {
            PaginatedList<UserArticleDto> paginatedList = searchService.searchArticles(principal.getId(), query, offset, limit);

            JSONObject response = new JSONObject();
            List<JSONObject> articles = new ArrayList<>();
            for (UserArticleDto userArticle : paginatedList.getResultList()) {
                articles.add(ArticleAssembler.asJson(userArticle));
            }
            response.put("total", paginatedList.getResultCount());
            response.put("articles", articles);

            return Response.ok().entity(response).build();
        } catch (Exception e) {
            throw new ServerException("SearchError", "Error searching articles", e);
        }
    }
}
```

For checking the final code, please check the code in the provided file_path.
