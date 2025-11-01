# Class Diagram Report

## Overview
This document provides a detailed analysis of the class diagram. Each identified class is documented with its functionality, behavior, and relevant observations.

## Identified Classes and Their Documentation

## A) Core Class

### 1. **User (model.jpa.User)**
**Description:**
This is the primary entity representing a system user. It contains all attributes necessary to define a user and their preferences.

**Attributes:**
- Identification - `id`, `username`, `email`.
- Authentication - `password`.
- Role and Locale - `roleId`, `localeId`
- Preferences:
    - `theme`: User’s preferred UI theme.
    - `displayTitleWeb`, `displayTitleMobile`: Whether to display titles in web/mobile views.
    - `displayUnreadWeb`, `displayUnreadMobile`: 
    - `narrowArticle`: Whether the user prefers narrow article views.
- System Properties:
    - `firstConnection`: Flag for first-time login.
    - `createDate`, `deleteDate`: Track creation and deletion timestamps.

**Methods:**
- Standard getters and setters for all attributes.
- A `toString()` method for representing the object as a string.


### 2. **AuthenticationToken (model.jpa.AuthenticationToken)**
**Description:**
Represents tokens used for authenticating user sessions, often tied to sessions for security.

**Attributes:**
- `id` - Token ID.
- `userId` - Reference to the associated user.
- `longLasted` - Indicates if the session is long-lived.
- `creationDate`, `lastConnectionDate` - Track when the token was created and last used.

**Methods:**
- Standard getters and setters for token properties.
- A `toString()` method for debugging/logging.


## B) Event Classes
### 1. **PasswordChangedEvent (event.PasswordChangedEvent)**
**Description:**
Represents an event triggered when a user changes their password. Enables event-driven programming for reacting to this action.

**Attributes:**
- `user` - Reference to the `User` whose password was changed.

**Methods:**
- `getUser()`, `setUser(User user)`: Manage the associated user.


### 2. **UserCreatedEvent (event.UserCreatedEvent)**
**Description:**
Triggered when a new user is created in the system.

**Attributes:**
- `user`: Reference to the `User` that was created.

**Methods:**
- `getUser()`, `setUser(User user)`: Manage the associated user.
- `toString()`: Log or debug event details.


## C) Criteria Classes (Filtering Mechanisms)
### 1. **UserArticleCriteria (dao.jpa.criteria.UserArticleCriteria)**
**Description:**
A query object used for filtering user articles in the database.

**Attributes:**
- Filters include:
    - `userId`, `feedId`, `feedSubscriptionId`
    - Boolean flags: `visible`, `subscribed`, `unread`, `starred`
    - Timestamps: `articlePublicationDateMax`, `userArticleStarredDateMax`
    - Other: `articleId`, `articleIdIn` (list), `userArticleId`

**Methods:**
- Chainable setters (e.g., `setVisible(boolean)` returns the `UserArticleCriteria` object).
- Enables fluent API for constructing complex queries.


### 2. **UserCriteria (dao.jpa.criteria.UserCriteria)**
**Description:**
A query object used to filter users. Specific filters are not detailed in the diagram but are expected to include user-related properties like `roleId`, `localeId`, etc.


## D) Data Transfer Object (DTO) Classes
### 1. **UserArticleDto (dao.jpa.dto.UserArticleDto)**
**Description:**
Represents a lightweight object containing article details for a user.

**Attributes:**
- Metadata: `id`, `readTimestamp`, `starTimestamp`, `feedTitle`, `feedSubscriptionTitle`
- Article details: `articleId`, `articleUrl`, `articleTitle`, `articleCreator`
- Engagement metrics: `articleCommentCount`, `articleEnclosureLength`

**Methods:**
- Standard getters and setters for transferring data.

### 2. **UserDto (dao.jpa.dto.UserDto)**
**Description:**
Simplifies user data for transport layers.

**Attributes:**
- Basic user details: `id`, `localeId`, `username`, `email`
- Timestamps: `createTimestamp`

**Methods:**
- Standard getters and setters.


## E) Data Access Objects (DAOs)
### 1. **UserArticleDao (dao.jpa.jpa.UserArticleDao)**
**Description:**
Handles database interactions for user-article relationships.

**Methods:**
- CRUD Operations:
    - `create(UserArticle userArticle)`: Add a new user article.
    - `update(UserArticle userArticle)`: Modify user article data.
    - `delete(String id)`: Delete user article by ID.
- Custom Actions:
    - `markAsRead(UserArticleCriteria criteria)`: Marks filtered articles as read.
    - `getUserArticle(String id, String userId)`: Fetches a specific user-article relationship.

### 2. **UserDao (dao.jpa.jpa.UserDao)**
**Description:**
anages database operations related to `User` entities.

**Methods:**

- Authentication: `authenticate(username, password)`.
- CRUD Operations:
    - `create(User user)`: Insert a new user.
    - `update(User user)`: Modify existing user data.
    - `delete(String username)`: Delete a user.
- Query Operations:
    - `getById(String id)`: Retrieve a user by ID.
    - `getActiveByUsername(String username)`: Fetch active user details.
    - `getActiveByPasswordResetKey(String key)`: Lookup user by reset key.
- Password Management:
    - `updatePassword(User user)`: Update user passwords.
    - `hashPassword(String password)`: Internal method to hash passwords.


## F) Mappers
### 1. **UserMapper (dao.jpa.mapper.UserMapper)**
**Description:**
Converts raw query results into `UserDto` objects.

**Inheritance:**
- Extends `ResultMapper`.

### 2. **UserMapper (dao.jpa.mapper.UserMapper)**
**Description:**
Converts raw query results into `UserArticleDto` objects.

**Inheritance:**
- Extends `ResultMapper`.


## General System Observations
### Separation of Concerns
- Entities (e.g., `User`): Represent core domain data.
- DAOs (e.g., `UserDao`): Handle persistence logic.
- DTOs (e.g., `UserDto`): Decouple data for transport across layers.
- Mappers: Ensure clean transformation between raw data and DTOs.

### Extensibility
- Use of `Criteria` classes allows for flexible and reusable query logic.
- DAO design enables straightforward extension for additional operations.

### Event-Driven Architecture
- Events (`UserCreatedEvent`, `PasswordChangedEvent`) suggest support for asynchronous processes or notifications, enabling better scalability.

## Best Practices
- Chainable setters in criteria classes make it easier to construct complex queries.
- Clear separation between DTOs and entities ensures that only necessary data is exposed to external layers.
