## 1) Refactor Task

## Design Smells: Too much responcibility and Lack of encapsulation

### File: `reader-core/src/main/java/com/sismics/reader/core/dao/file/rss/RssReader.java`
#### Line: 416

### Objective:
Refactor the method to reduce its Cognitive Complexity from 57 to the 15 allowed.

### Issue:
A "Brain Method" was detected. Refactor it to reduce at least one of the following metrics:
- **LOC** from 68 to 64
- **Complexity** from 57 to 14
- **Nesting Level** from 3 to 2
- **Number of Variables** from 9 to 6

### Associated Smells:

| Smell                 | Problem                                                          | Solution                                 |
|-----------------------|------------------------------------------------------------------|------------------------------------------|
| **High Complexity**    | Excessive nested if-else conditions (Complexity: 57)             | Extract methods for different elements   |
| **God Method**         | Handles multiple responsibilities (Parsing, Validation, Logging) | Split logic into separate methods        |
| **Duplicated Code**    | Repeated `getContent()` calls and string comparisons             | Use constants and a mapping structure    |
| **String Obsession**   | Uses raw string comparisons for XML elements                     | Use Enums or a Lookup Table              |
| **Lack of Encapsulation** | Directly accesses `article` and `feed` objects                   | Use dedicated handler classes            |

Upon fixing the above smells, we got a new smell called Feature Envy smell.
## Feature Envy 
### File path: reader-core/src/main/java/com/sismics/reader/core/dao/jpa/UserArticleDao.java
Sonarqube results are:
![images/img_2.png](images/img_2.png)
Description: A method in one class excessively accesses the data or behavior of another class rather than its own.

- The appendFilters() method in UserArticleDao directly interacts with UserArticleCriteria, checking each field individually
rather than delegating the responsibility to UserArticleCriteria. 
- This reduces encapsulation because UserArticleDao knows too much about UserArticleCriteria’s internal fields. 
- As a result, any changes in UserArticleCriteria require modifications in appendFilters(), increasing maintenance effort.

Refactoring:

The filtering logic has been moved inside UserArticleCriteria by introducing the getFilters() method. Now:
- UserArticleCriteria encapsulates the filtering logic.
- appendFilters() no longer directly accesses multiple fields but simply iterates over getFilters().
- The code is more maintainable and modular—new filters can be added in UserArticleCriteria without modifying UserArticleDao.

This refactoring ensures separation of concerns, making the UserArticleDao responsible only for database operations
while UserArticleCriteria handles filtering logic.

Also, the code smells like duplicating literals, cognitive complexity present in this file are refactored.

Code before refactoring

UserArticleDao.java
```
private void appendFilters(List<String> criteriaList, Map<String, Object> parameterMap, UserArticleCriteria criteria) {

    criteriaList.add("a.ART_DELETEDATE_D is null");

    if (criteria.getUserId() != null) parameterMap.put(PARAM_USER_ID, criteria.getUserId());
    if (criteria.getFeedId() != null) addFilter(criteriaList, parameterMap, "a.ART_IDFEED_C", "feedId", criteria.getFeedId());
    if (criteria.getArticleId() != null) addFilter(criteriaList, parameterMap, "a.ART_ID_C", "articleId", criteria.getArticleId());
    if (criteria.getArticleIdIn() != null) addFilter(criteriaList, parameterMap, "a.ART_ID_C IN", "articleIdIn", criteria.getArticleIdIn());
    if (criteria.getUserArticleId() != null) addFilter(criteriaList, parameterMap, "ua.USA_ID_C", "userArticleId", criteria.getUserArticleId());
    if (criteria.isSubscribed()) criteriaList.add("fs.FES_ID_C is not null");
    if (criteria.getCategoryId() != null) addFilter(criteriaList, parameterMap, "fs.FES_IDCATEGORY_C", "categoryId", criteria.getCategoryId());
    if (criteria.isUnread()) criteriaList.add("(ua.USA_READDATE_D is null and ua.USA_ID_C is not null)");
    if (criteria.isStarred()) criteriaList.add("ua.USA_STARREDDATE_D is not null");

    appendDateFilters(criteriaList, parameterMap, criteria);
}
```
Refactored code

UserArticleDao.java
```
private void appendFilters(List<String> criteriaList, Map<String, Object> parameterMap, UserArticleCriteria criteria) {
    criteriaList.add("a.ART_DELETEDATE_D is null");

    Map<String, Object> filters = criteria.getFilters();

    for (Map.Entry<String, Object> entry : filters.entrySet()) {
        if (entry.getValue() instanceof Boolean && (Boolean) entry.getValue()) {
            criteriaList.add(entry.getKey());
        } else {
            addFilter(criteriaList, parameterMap, entry.getKey(), entry.getKey(), entry.getValue());
        }
    }

    appendDateFilters(criteriaList, parameterMap, criteria);
}
```

UserArticleCriteria.java
```
public Map<String, Object> getFilters() {
        Map<String, Object> filters = new HashMap<>();

        if (userId != null) filters.put("a.ART_IDUSER_C", userId);
        if (feedId != null) filters.put("a.ART_IDFEED_C", feedId);
        if (articleId != null) filters.put("a.ART_ID_C", articleId);
        if (articleIdIn != null) filters.put("a.ART_ID_C IN", articleIdIn);
        if (userArticleId != null) filters.put("ua.USA_ID_C", userArticleId);
        if (subscribed) filters.put("fs.FES_ID_C is not null", true);
        if (categoryId != null) filters.put("fs.FES_IDCATEGORY_C", categoryId);
        if (unread) filters.put("(ua.USA_READDATE_D is null and ua.USA_ID_C is not null)", true);
        if (starred) filters.put("ua.USA_STARREDDATE_D is not null", true);

        return filters;
    }
```