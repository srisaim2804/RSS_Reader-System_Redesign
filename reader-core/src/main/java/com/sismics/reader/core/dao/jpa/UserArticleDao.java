package com.sismics.reader.core.dao.jpa;

import com.sismics.reader.core.dao.jpa.criteria.UserArticleCriteria;
import com.sismics.reader.core.dao.jpa.dto.UserArticleDto;
import com.sismics.reader.core.dao.jpa.mapper.UserArticleMapper;
import com.sismics.reader.core.model.jpa.UserArticle;
import com.sismics.reader.core.util.jpa.SortCriteria;
import com.sismics.util.context.ThreadLocalContext;
import com.sismics.util.jpa.BaseDao;
import com.sismics.util.jpa.QueryParam;
import com.sismics.util.jpa.filter.FilterCriteria;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import java.util.*;

/**
 * User article DAO.
 * 
 * @author jtremeaux
 */
public class UserArticleDao extends BaseDao<UserArticleDto, UserArticleCriteria> {
    private static final String FROM_ARTICLE = " from T_ARTICLE a ";
    private static final String PARAM_USER_ID = "userId";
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

//private void appendFilters(List<String> criteriaList, Map<String, Object> parameterMap, UserArticleCriteria criteria) {
//    criteriaList.add("a.ART_DELETEDATE_D is null");
//
//    if (criteria.getUserId() != null) parameterMap.put(PARAM_USER_ID, criteria.getUserId());
//    if (criteria.getFeedId() != null) addFilter(criteriaList, parameterMap, "a.ART_IDFEED_C", "feedId", criteria.getFeedId());
//    if (criteria.getArticleId() != null) addFilter(criteriaList, parameterMap, "a.ART_ID_C", "articleId", criteria.getArticleId());
//    if (criteria.getArticleIdIn() != null) addFilter(criteriaList, parameterMap, "a.ART_ID_C IN", "articleIdIn", criteria.getArticleIdIn());
//    if (criteria.getUserArticleId() != null) addFilter(criteriaList, parameterMap, "ua.USA_ID_C", "userArticleId", criteria.getUserArticleId());
//    if (criteria.isSubscribed()) criteriaList.add("fs.FES_ID_C is not null");
//    if (criteria.getCategoryId() != null) addFilter(criteriaList, parameterMap, "fs.FES_IDCATEGORY_C", "categoryId", criteria.getCategoryId());
//    if (criteria.isUnread()) criteriaList.add("(ua.USA_READDATE_D is null and ua.USA_ID_C is not null)");
//    if (criteria.isStarred()) criteriaList.add("ua.USA_STARREDDATE_D is not null");
//
//    appendDateFilters(criteriaList, parameterMap, criteria);
//}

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
    
    /**
     * Updates a user subscription to an article.
     * 
     * @param userArticle UserArticle
     * @return Updated userArticle
     */
    public UserArticle update(UserArticle userArticle) {
        EntityManager em = ThreadLocalContext.get().getEntityManager();
        
        // Get the subscription
        Query q = em.createQuery("select ua from UserArticle ua where ua.id = :id and ua.deleteDate is null")
                .setParameter("id", userArticle.getId());
        UserArticle userArticleFromDb = (UserArticle) q.getSingleResult();

        // Update the subscription
        userArticleFromDb.setReadDate(userArticle.getReadDate());
        userArticleFromDb.setStarredDate(userArticle.getStarredDate());
        
        return userArticle;
    }
    
    /**
     * Marks all articles in a category as read.
     * 
     * @param criteria Deletion criteria
     */
    public void markAsRead(UserArticleCriteria criteria) {
        EntityManager em = ThreadLocalContext.get().getEntityManager();
        
        StringBuilder sb = new StringBuilder("update T_USER_ARTICLE as ua set USA_READDATE_D = :readDate where ua.USA_ID_C in (");
        sb.append("  select ua2.USA_ID_C from T_USER_ARTICLE ua2 ");
        sb.append("  join T_ARTICLE a on a.ART_ID_C = ua2.USA_IDARTICLE_C ");
        if (criteria.getFeedSubscriptionId() != null || criteria.getCategoryId() != null) {
            sb.append("  join T_FEED f on (f.FED_ID_C = a.ART_IDFEED_C and f.FED_DELETEDATE_D is null)");
            sb.append("  join T_FEED_SUBSCRIPTION fs on (fs.FES_IDFEED_C = f.FED_ID_C and fs.FES_DELETEDATE_D is null) ");
        }
        sb.append("  where a.ART_ID_C = ua2.USA_IDARTICLE_C and a.ART_DELETEDATE_D is null ");
        if (criteria.getFeedSubscriptionId() != null) {
            sb.append("    and fs.FES_ID_C = :feedSubscriptionId ");
        }
        if (criteria.getCategoryId() != null) {
            sb.append("    and fs.FES_IDCATEGORY_C = :categoryId ");
        }
        sb.append(" and ua2.USA_IDUSER_C = :userId and ua2.USA_DELETEDATE_D is null and ua2.USA_READDATE_D is null) ");
        Query q = em.createNativeQuery(sb.toString())
                .setParameter(PARAM_USER_ID, criteria.getUserId())
                .setParameter("readDate", new Date());
        if (criteria.getFeedSubscriptionId() != null) {
            q.setParameter("feedSubscriptionId", criteria.getFeedSubscriptionId());
        }
        if (criteria.getCategoryId() != null) {
            q.setParameter("categoryId", criteria.getCategoryId());
        }
        q.executeUpdate();
    }
    
    /**
     * Deletes a subscription.
     * 
     * @param id Subscription ID
     */
    public void delete(String id) {
        EntityManager em = ThreadLocalContext.get().getEntityManager();
        
        // Get the subscription
        Query q = em.createQuery("select ua from UserArticle ua where ua.id = :id and ua.deleteDate is null")
                .setParameter("id", id);
        UserArticle userArticleFromDb = (UserArticle) q.getSingleResult();

        // Delete the subscription
        userArticleFromDb.setDeleteDate(new Date());
    }
    
    /**
     * Returns an active subscription.
     * 
     * @param id Subscription ID
     * @param userId User ID
     * @return User article
     */
    public UserArticle getUserArticle(String id, String userId) {
        EntityManager em = ThreadLocalContext.get().getEntityManager();
        Query q = em.createQuery("select ua from UserArticle ua where ua.id = :id and ua.userId = :userId and ua.deleteDate is null")
                .setParameter("id", id)
                .setParameter(PARAM_USER_ID, userId);
        try {
            return (UserArticle) q.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
