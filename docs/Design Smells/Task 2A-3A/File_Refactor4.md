
## 2)source : reader-core/src/main/java/com/sismics/reader/core/dao/jpa/UserArticleDao.java
### line:- 27
### Major design smells:- Too many responcibility and High complexity
### Associated design smells:-
 
| Smell             | Problem                                      |    Solution                              |
|-------------------|----------------------------------------------|------------------------------------------|
| High Complexity   | Too many nested conditions                   | Extract methods                          |
| Duplicated Code   | Same SQL fragments repeated                  | Use constants/methods                    |
| God Method        | Does too much (query, filters, sorting)      | Split into smaller methods               |
| String Obsession  | Query built via raw string concatenation     | Use query builders                       |
| High Coupling     | Tight dependency on criteria                 | Use Strategy or Specification Pattern    |



## 3) Source  
**File:** `reader-core/src/main/java/com/sismics/reader/core/dao/file/rss/RssReader.java`  
**Line:** 247  

### Associated Design Smells  : Too much responcibility, Violation of Single Responsibility Principle,  

| **Design Smell**                               | **Problem**                                                                                  | **Solution**                                                                                     |
|-----------------------------------------------|--------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------|
|  **God Method (Brain Method)**              | The `startElement` method is too large (Cognitive Complexity = 113), making it hard to maintain. | Break the method into multiple smaller, focused methods for handling different element types.   |
|  **Deeply Nested Conditionals**             | Too many nested `if-else` statements make the code unreadable.                              | Use lookup maps (HashMap/Enum) instead of multiple `if-else` conditions.                        |
|  **Code Duplication**                        | Repetitive logic for handling similar elements (e.g., "title", "link", "updated", etc.).    | Extract common logic into helper methods to reduce redundancy.                                  |
|  **String Obsession (Primitive Obsession)** | Excessive use of string comparisons like `"rss".equalsIgnoreCase(localName)`.              | Use Enums instead of raw strings for better readability and type safety.                        |
|  **Violation of Single Responsibility Principle** | The method is responsible for parsing, validation, and object creation, leading to tight coupling. | Separate concerns by creating dedicated parser classes for RSS, Atom, and RDF feeds.           |
|  **Poor Encapsulation**                      | The method directly modifies `article` and `feed`, causing tight coupling.                 | Use dedicated handler classes or Factory Pattern to manage object creation.                    |
|  **Lack of a Factory Pattern**               | Articles and feeds are manually initialized at multiple places.                            | Implement a Factory Pattern to encapsulate feed and article creation logic.                    |
 
