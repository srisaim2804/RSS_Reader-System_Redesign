package com.sismics.reader.core.dao.file.json;

import com.sismics.reader.core.model.jpa.Article;
import com.sismics.reader.core.model.jpa.Feed;
import com.sismics.util.JsonValidationUtil;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.node.ArrayNode;
import org.codehaus.jackson.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.text.MessageFormat;
import java.util.Date;

/**
 * Reads a starred.json file from Google Takeout.
 *
 * @author jtremeaux 
 */
public class StarredReader {
    private static final Logger log = LoggerFactory.getLogger(StarredReader.class);

    // Constants for JSON field names
    private static final String FIELD_ID = "id";
    private static final String FIELD_TITLE = "title";
    private static final String FIELD_AUTHOR = "author";
    private static final String FIELD_ITEMS = "items";
    private static final String FIELD_ORIGIN = "origin";
    private static final String FIELD_STREAM_ID = "streamId";
    private static final String FIELD_HTML_URL = "htmlUrl";
    private static final String FIELD_PUBLISHED = "published";
    private static final String FIELD_ALTERNATE = "alternate";
    private static final String FIELD_HREF = "href";
    private static final String FIELD_SUMMARY = "summary";
    private static final String FIELD_CONTENT = "content";
    private static final String FEED_PREFIX = "feed/";

    private StarredArticleImportedListener starredArticleImportedListener;
    
    /**
     * Reads a starred file.
     * 
     * @param is JSON input stream
     */
    public void read(InputStream is) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(is);

        // Validate root node
        JsonValidationUtil.validateJsonString(rootNode, FIELD_ID, true);
        JsonValidationUtil.validateJsonString(rootNode, FIELD_TITLE, true);
        JsonValidationUtil.validateJsonString(rootNode, FIELD_AUTHOR, true);
        JsonValidationUtil.validateJsonArray(rootNode, FIELD_ITEMS, true);
        
        // Iterate over starred items
        ArrayNode items = (ArrayNode) rootNode.get(FIELD_ITEMS);
        for (JsonNode itemNode : items) {
            // Extract the feed data
            JsonValidationUtil.validateJsonObject(itemNode, FIELD_ORIGIN, true);
            JsonNode origin = itemNode.path(FIELD_ORIGIN);
            
            JsonValidationUtil.validateJsonString(origin, FIELD_STREAM_ID, true);
            String feedRssUrl = origin.path(FIELD_STREAM_ID).getTextValue();
            if (feedRssUrl.startsWith(FEED_PREFIX)) {
                feedRssUrl = feedRssUrl.substring(FEED_PREFIX.length());
            }
            
            JsonValidationUtil.validateJsonString(origin, FIELD_HTML_URL, true);
            String feedUrl = origin.path(FIELD_HTML_URL).getTextValue();
            
            JsonValidationUtil.validateJsonString(origin, FIELD_TITLE, false);
            String feedTitle = origin.path(FIELD_TITLE).getTextValue();

            // Extract the article data
            JsonValidationUtil.validateJsonString(itemNode, FIELD_ID, true);
            
            JsonValidationUtil.validateJsonString(itemNode, FIELD_TITLE, false);
            String title = itemNode.path(FIELD_TITLE).getTextValue();
            
            JsonValidationUtil.validateJsonNumber(itemNode, FIELD_PUBLISHED, true);
            long publicationDate = itemNode.path(FIELD_PUBLISHED).getLongValue() * 1000;

            JsonValidationUtil.validateJsonArray(itemNode, FIELD_ALTERNATE, false);
            String url = null;
            if (itemNode.has(FIELD_ALTERNATE)) {
                ArrayNode alternate = (ArrayNode) itemNode.path(FIELD_ALTERNATE);
                
                for (JsonNode alternateNode : alternate) {
                    JsonValidationUtil.validateJsonString(alternateNode, FIELD_HREF, true);
                    url = alternateNode.path(FIELD_HREF).getTextValue();
                }
            }

            String description = null;
            if (itemNode.has(FIELD_SUMMARY)) {
                ObjectNode summaryNode = (ObjectNode) itemNode.path(FIELD_SUMMARY);
                if (summaryNode.has(FIELD_CONTENT)) {
                    JsonValidationUtil.validateJsonString(summaryNode, FIELD_CONTENT, true);
                    description = summaryNode.path(FIELD_CONTENT).getTextValue();
                }
            }
            
            if (itemNode.has(FIELD_CONTENT)) {
                ObjectNode contentNode = (ObjectNode) itemNode.path(FIELD_CONTENT);
                if (contentNode.has(FIELD_CONTENT)) {
                    JsonValidationUtil.validateJsonString(contentNode, FIELD_CONTENT, true);
                    description = contentNode.path(FIELD_CONTENT).getTextValue();
                }
            }
            
            if (description == null) {
                if (log.isInfoEnabled()) {
                    log.info(MessageFormat.format("Content not found for starred article: {0}", title));
                }
                continue;
            }

            // Raise a starred article imported event
            if (starredArticleImportedListener != null) {
                Feed feed = new Feed();
                feed.setRssUrl(feedRssUrl);
                feed.setTitle(feedTitle);
                feed.setUrl(feedUrl);
    
                Article article = new Article();
                article.setTitle(title);
                article.setPublicationDate(new Date(publicationDate));
                article.setUrl(url);
                article.setDescription(description);
    
                StarredArticleImportedEvent event = new StarredArticleImportedEvent();
                event.setFeed(feed);
                event.setArticle(article);
                starredArticleImportedListener.onStarredArticleImported(event);
            }
        }
    }

    /**
     * Setter of starredArticleListener.
     *
     * @param starredArticleListener starredArticleListener
     */
    public void setStarredArticleListener(StarredArticleImportedListener starredArticleListener) {
        this.starredArticleImportedListener = starredArticleListener;
    }
}
