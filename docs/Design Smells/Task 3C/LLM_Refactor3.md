## UserArticleDao.java

### getQuaryParam() method

#### Clause ai generated

```java
@Override
protected QueryParam getQueryParam(UserArticleCriteria criteria, FilterCriteria filterCriteria) {
    Map<String, Object> parameterMap = new HashMap<>();
    List<String> criteriaList = new ArrayList<>();
    
    // Build base query
    StringBuilder queryBuilder = buildBaseSelect();
    appendJoinClauses(queryBuilder, criteria);
    
    // Add search criteria
    addBasicCriteria(criteriaList);
    addUserCriteria(criteriaList, parameterMap, criteria);
    addArticleCriteria(criteriaList, parameterMap, criteria);
    addSubscriptionCriteria(criteriaList, parameterMap, criteria);
    addPaginationCriteria(criteriaList, parameterMap, criteria);
    
    // Determine sort order
    SortCriteria sortCriteria = createSortCriteria(criteria);
    
    return new QueryParam(
        queryBuilder.toString(),
        criteriaList,
        parameterMap,
        sortCriteria,
        filterCriteria,
        new UserArticleMapper()
    );
}

private StringBuilder buildBaseSelect() {
    return new StringBuilder(
        "select ua.USA_ID_C, ua.USA_READDATE_D, ua.USA_STARREDDATE_D, "
        + "f.FED_TITLE_C, fs.FES_ID_C, fs.FES_TITLE_C, "
        + "a.ART_ID_C, a.ART_URL_C, a.ART_GUID_C, a.ART_TITLE_C, "
        + "a.ART_CREATOR_C, a.ART_DESCRIPTION_C, a.ART_COMMENTURL_C, "
        + "a.ART_COMMENTCOUNT_N, a.ART_ENCLOSUREURL_C, a.ART_ENCLOSURELENGTH_N, "
        + "a.ART_ENCLOSURETYPE_C, a.ART_PUBLICATIONDATE_D"
    );
}

private void appendJoinClauses(StringBuilder sb, UserArticleCriteria criteria) {
    if (criteria.isVisible()) {
        if (criteria.isUnread() || criteria.isStarred()) {
            sb.append("  from T_USER_ARTICLE ua ")
              .append("  join T_ARTICLE a on(a.ART_ID_C = ua.USA_IDARTICLE_C) ");
        } else {
            sb.append("  from T_ARTICLE a ")
              .append("  join T_USER_ARTICLE ua on(a.ART_ID_C = ua.USA_IDARTICLE_C) ");
        }
        
    } else if (criteria.getUserId() != null) {
        sb.append("  from T_ARTICLE a ")
          .append("  left join T_USER_ARTICLE ua on(a.ART_ID_C = ua.USA_IDARTICLE_C ")
          .append("      and ua.USA_IDUSER_C = :userId and ua.USA_DELETEDATE_D is null) ");
    } else {
        sb.append("  from T_ARTICLE a ")
          .append("  left join T_USER_ARTICLE ua on(a.ART_ID_C = ua.USA_IDARTICLE_C ")
          .append("      and ua.USA_DELETEDATE_D is null) ");
    }
    
    // Add feed join
    sb.append("  join T_FEED f on(f.FED_ID_C = a.ART_IDFEED_C and f.FED_DELETEDATE_D is null) ");
    
    // Add feed subscription join
    if (criteria.isFetchAllFeedSubscription()) {
        sb.append("  left join T_FEED_SUBSCRIPTION fs on(fs.FES_IDFEED_C = f.FED_ID_C ")
          .append("      and fs.FES_DELETEDATE_D is null) ");
    } else {
        sb.append("  left join T_FEED_SUBSCRIPTION fs on(fs.FES_IDFEED_C = f.FED_ID_C ")
          .append("      and fs.FES_IDUSER_C = :userId and fs.FES_DELETEDATE_D is null) ");
    }
}

private void addBasicCriteria(List<String> criteriaList) {
    criteriaList.add("a.ART_DELETEDATE_D is null");
}

private void addUserCriteria(List<String> criteriaList, Map<String, Object> parameterMap, 
        UserArticleCriteria criteria) {
    if (criteria.isVisible()) {
        criteriaList.add("ua.USA_IDUSER_C = :userId and ua.USA_DELETEDATE_D is null");
    }
    if (criteria.getUserId() != null) {
        parameterMap.put("userId", criteria.getUserId());
    }
}

private void addArticleCriteria(List<String> criteriaList, Map<String, Object> parameterMap, 
        UserArticleCriteria criteria) {
    if (criteria.getFeedId() != null) {
        criteriaList.add("a.ART_IDFEED_C = :feedId");
        parameterMap.put("feedId", criteria.getFeedId());
    }
    if (criteria.getArticleId() != null) {
        criteriaList.add("a.ART_ID_C = :articleId");
        parameterMap.put("articleId", criteria.getArticleId());
    }
    if (criteria.getArticleIdIn() != null) {
        criteriaList.add("a.ART_ID_C IN (:articleIdIn)");
        parameterMap.put("articleIdIn", criteria.getArticleIdIn());
    }
    if (criteria.getUserArticleId() != null) {
        criteriaList.add("ua.USA_ID_C = :userArticleId");
        parameterMap.put("userArticleId", criteria.getUserArticleId());
    }
}

private void addSubscriptionCriteria(List<String> criteriaList, Map<String, Object> parameterMap, 
        UserArticleCriteria criteria) {
    if (criteria.isSubscribed()) {
        criteriaList.add("fs.FES_ID_C is not null");
    }
    if (criteria.getCategoryId() != null) {
        criteriaList.add("fs.FES_IDCATEGORY_C = :categoryId");
        parameterMap.put("categoryId", criteria.getCategoryId());
    }
    if (criteria.isUnread()) {
        criteriaList.add("(ua.USA_READDATE_D is null and ua.USA_ID_C is not null)");
    }
    if (criteria.isStarred()) {
        criteriaList.add("ua.USA_STARREDDATE_D is not null");
    }
}

private void addPaginationCriteria(List<String> criteriaList, Map<String, Object> parameterMap, 
        UserArticleCriteria criteria) {
    if (criteria.getArticlePublicationDateMax() != null && criteria.getArticleIdMax() != null) {
        criteriaList.add("(a.ART_PUBLICATIONDATE_D < :articlePublicationDateMax or " +
                "  a.ART_PUBLICATIONDATE_D = :articlePublicationDateMax and a.ART_ID_C < :articleIdMax)");
        parameterMap.put("articlePublicationDateMax", criteria.getArticlePublicationDateMax());
        parameterMap.put("articleIdMax", criteria.getArticleIdMax());
    }
    
    if (criteria.getUserArticleStarredDateMax() != null && criteria.getUserArticleIdMax() != null) {
        criteriaList.add("(ua.USA_STARREDDATE_D < :userArticleStarredDateMax or " +
                "  ua.USA_STARREDDATE_D = :userArticleStarredDateMax and ua.USA_ID_C < :userArticleIdMax)");
        parameterMap.put("userArticleStarredDateMax", criteria.getUserArticleStarredDateMax());
        parameterMap.put("userArticleIdMax", criteria.getUserArticleIdMax());
    }
}

private SortCriteria createSortCriteria(UserArticleCriteria criteria) {
    if (criteria.isStarred()) {
        return new SortCriteria(" order by ua.USA_STARREDDATE_D desc, ua.USA_ID_C desc");
    }
    return new SortCriteria(" order by a.ART_PUBLICATIONDATE_D desc, ua.USA_ID_C desc");
}
```

#### Manual refactoring

```java
    @Override
protected QueryParam getQueryParam(UserArticleCriteria criteria, FilterCriteria filterCriteria) {
    List<String> criteriaList = new ArrayList<>();
    Map<String, Object> parameterMap = new HashMap<>();
    StringBuilder sb = new StringBuilder(buildSelectClause());
    
    appendFromClause(sb, criteria);
    appendJoins(sb, criteria);
    appendFilters(criteriaList, parameterMap, criteria);
    
    SortCriteria sortCriteria = determineSortCriteria(criteria);
    return new QueryParam(sb.toString(), criteriaList, parameterMap, sortCriteria, filterCriteria, new UserArticleMapper());
}

private String buildSelectClause() {
    return "select ua.USA_ID_C, ua.USA_READDATE_D, ua.USA_STARREDDATE_D, " +
            "f.FED_TITLE_C, fs.FES_ID_C, fs.FES_TITLE_C, " +
            "a.ART_ID_C, a.ART_URL_C, a.ART_GUID_C, a.ART_TITLE_C, " +
            "a.ART_CREATOR_C, a.ART_DESCRIPTION_C, a.ART_COMMENTURL_C, " +
            "a.ART_COMMENTCOUNT_N, a.ART_ENCLOSUREURL_C, a.ART_ENCLOSURELENGTH_N, " +
            "a.ART_ENCLOSURETYPE_C, a.ART_PUBLICATIONDATE_D";
}

private SortCriteria determineSortCriteria(UserArticleCriteria criteria) {
    return criteria.isStarred()
            ? new SortCriteria(" order by ua.USA_STARREDDATE_D desc, ua.USA_ID_C desc")
            : new SortCriteria(" order by a.ART_PUBLICATIONDATE_D desc, ua.USA_ID_C desc");
}

private void appendFromClause(StringBuilder sb, UserArticleCriteria criteria) {
    if (criteria.isVisible()) {
        sb.append(criteria.isUnread() || criteria.isStarred() 
                ? "  from T_USER_ARTICLE ua join" + FROM_ARTICLE + " on(a.ART_ID_C = ua.USA_IDARTICLE_C) "
                : FROM_ARTICLE + " join T_USER_ARTICLE ua on(a.ART_ID_C = ua.USA_IDARTICLE_C) ");
    } else {
        sb.append(FROM_ARTICLE+ " left join T_USER_ARTICLE ua on(a.ART_ID_C = ua.USA_IDARTICLE_C ");
        sb.append(criteria.getUserId() != null ? " and ua.USA_IDUSER_C = :userId " : " ");
        sb.append(" and ua.USA_DELETEDATE_D is null) ");
    }
}

private void appendJoins(StringBuilder sb, UserArticleCriteria criteria) {
    sb.append("  join T_FEED f on(f.FED_ID_C = a.ART_IDFEED_C and f.FED_DELETEDATE_D is null) ");
    sb.append(criteria.isFetchAllFeedSubscription() 
            ? "  left join T_FEED_SUBSCRIPTION fs on(fs.FES_IDFEED_C = f.FED_ID_C and fs.FES_DELETEDATE_D is null) "
            : "  left join T_FEED_SUBSCRIPTION fs on(fs.FES_IDFEED_C = f.FED_ID_C and fs.FES_IDUSER_C = :userId and fs.FES_DELETEDATE_D is null) ");
}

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

private void appendDateFilters(List<String> criteriaList, Map<String, Object> parameterMap, UserArticleCriteria criteria) {
    if (criteria.getArticlePublicationDateMax() != null && criteria.getArticleIdMax() != null) {
        criteriaList.add("(a.ART_PUBLICATIONDATE_D < :articlePublicationDateMax or " +
                         " a.ART_PUBLICATIONDATE_D = :articlePublicationDateMax and a.ART_ID_C < :articleIdMax)");
        parameterMap.put("articlePublicationDateMax", criteria.getArticlePublicationDateMax());
        parameterMap.put("articleIdMax", criteria.getArticleIdMax());
    }
    if (criteria.getUserArticleStarredDateMax() != null && criteria.getUserArticleIdMax() != null) {
        criteriaList.add("(ua.USA_STARREDDATE_D < :userArticleStarredDateMax or " +
                         " ua.USA_STARREDDATE_D = :userArticleStarredDateMax and ua.USA_ID_C < :userArticleIdMax)");
        parameterMap.put("userArticleStarredDateMax", criteria.getUserArticleStarredDateMax());
        parameterMap.put("userArticleIdMax", criteria.getUserArticleIdMax());
    }
}

private void addFilter(List<String> criteriaList, Map<String, Object> parameterMap, String column, String paramName, Object value) {
    criteriaList.add(column + " = :" + paramName);
    parameterMap.put(paramName, value);
}

    /**
     * Creates a new user article.
     * 
     * @param userArticle User article to create
     * @return New ID
     */
    public String create(UserArticle userArticle) {
        // Create the UUID
        userArticle.setId(UUID.randomUUID().toString());
        
        // Create the user article
        EntityManager em = ThreadLocalContext.get().getEntityManager();
        userArticle.setCreateDate(new Date());
        em.persist(userArticle);
        
        return userArticle.getId();
    }
```

Manual Refactoring:

Manual refactoring was performed to improve the code's readability, maintainability, and modularity. The following changes were implemented:
- Separation of Concerns: The code was split into smaller, more focused methods to handle specific tasks, such as appending FROM clauses, adding filters, sorting criteria, and joining tables.
- Cognitive Complexity Reduction: By decomposing the method into several smaller methods (buildSelectClause, appendFromClause, appendJoins, appendFilters, etc.), the cognitive complexity of the getQueryParam method was significantly reduced.
- Encapsulation: The logic related to constructing the query was broken down into helper methods, each responsible for a specific aspect of the query construction (like filtering and joining). This encapsulation reduces the code's dependence on specific internal states.
- Improved Readability: By using meaningful method names and breaking down the code into smaller chunks, the readability of the code was improved. It was easier for future developers to understand the responsibility of each method, and they could potentially modify or extend the functionality without touching the core logic.

Strengths:
- Code readability and modularity are improved.
- Cognitive complexity and method size are reduced.

Weaknesses:
- Some parts of the code might still be somewhat tangled due to manual method division.
- Could still benefit from further encapsulation in places like filtering logic.

LLM Refactoring:

In the LLM-generated version, the following changes were introduced:
- Method Naming & Decomposition: The refactored code uses more descriptive method names like buildBaseSelect, appendJoinClauses, addBasicCriteria, addUserCriteria, etc., which are easier to understand.
- Reduced Duplication: In the LLM refactored code, the filter and join clauses are broken down into individual methods that handle specific logic. The code is now more modular, which makes it easier to add, modify, or remove features.
- Encapsulation: By introducing additional helper methods like addBasicCriteria, the LLM refactored code encapsulates the logic of adding specific criteria to the query in dedicated methods.

Strengths:
- The code is highly modular with clearly named methods, making it more maintainable.
- The logic is encapsulated in specific methods, which reduces the chance of errors and simplifies the addition of new features.
- Better at handling changes and extensions without modifying the core logic.

Weaknesses:
- While the modularization is effective, there could be a risk of excessive abstraction, where too many small methods might make the code harder to track.

Comparison Between Manual Refactoring and LLM Refactoring:
- Both refactored versions improve the clarity of the code by breaking down large methods into smaller methods with clear responsibilities.
- The manual refactored code is already concise, but the LLM refactored version goes a step further by encapsulating filtering logic into smaller methods, which enhances modularity and readability. The refactored methods are smaller and focus on specific tasks, reducing the complexity of the original method.
- Both versions follow best practices by reducing complexity, improving readability, and making the code more maintainable. However, the LLM version introduces further modularization and clearer separation of concerns, making it more aligned with best practices.

Where LLMs Excel:
- Breaking down large methods into smaller, more manageable pieces.
- Enhancing modularity and code reuse.

Where Manual Intervention is Preferable:
- There is a need for deep domain knowledge and understanding of the code's business logic.
- Refactoring must focus on specific areas that may not be apparent to an LLM.
- The codebase requires tailoring to meet particular design or architectural standards that LLMs may not fully adhere to.
