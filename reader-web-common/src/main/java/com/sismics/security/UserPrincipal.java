package com.sismics.security;

import java.util.Locale;
import java.util.Set;

import org.joda.time.DateTimeZone;

/**
 * Authenticated users principal.
 * 
 * @author jtremeaux
 */
public class UserPrincipal implements IPrincipal {
    /**
     * ID of the user.
     */
    private String id;
    
    /**
     * Username of the user.
     */
    private String name;
    
    /**
     * Locale of the principal.
     */
    private Locale locale;
    
    /**
     * Timezone of the principal.
     */
    private DateTimeZone dateTimeZone;
    
    /**
     * Email of the principal.
     */
    private String email;
    
    /**
     * User base functions.
     */
    private Set<String> baseFunctionSet;
    
    /**
     * Constructor of UserPrincipal.
     * 
     * @param id ID of the user
     * @param name Usrename of the user
     */
    public UserPrincipal(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    @Override
    public boolean isAnonymous() {
        return false;
    }

    @Override
    public String getId() {
        return id;
    }

    /**
     * Setter of id.
     *
     * @param id id
     */
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Setter of name.
     *
     * @param name name
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Locale getLocale() {
        return locale;
    }

    /**
     * Setter of locale.
     *
     * @param locale locale
     */
    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    @Override
    public DateTimeZone getDateTimeZone() {
        return dateTimeZone;
    }

    /**
     * Setter of dateTimeZone.
     *
     * @param dateTimeZone dateTimeZone
     */
    public void setDateTimeZone(DateTimeZone dateTimeZone) {
        this.dateTimeZone = dateTimeZone;
    }

    @Override
    public String getEmail() {
        return email;
    }
    
    /**
     * Setter of email.
     *
     * @param email email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter of baseFunctionSet.
     *
     * @return baseFunctionSet
     */
    public Set<String> getBaseFunctionSet() {
        return baseFunctionSet;
    }

    /**
     * Setter of baseFunctionSet.
     *
     * @param baseFunctionSet baseFunctionSet
     */
    public void setBaseFunctionSet(Set<String> baseFunctionSet) {
        this.baseFunctionSet = baseFunctionSet;
    }

}



// package com.sismics.security;

// import java.util.Collections;
// import java.util.HashSet;
// import java.util.Locale;
// import java.util.Set;

// import org.joda.time.DateTimeZone;

// /**
//  * Authenticated user principal.
//  *
//  * Provides user identity details, including name, locale, timezone, and permissions.
//  */
// public class UserPrincipal {
//     /** Unique ID of the user. */
//     private final String id;
    
//     /** Username of the user. */
//     private String name;
    
//     /** Locale of the user. */
//     private Locale locale;
    
//     /** Timezone of the user. */
//     private DateTimeZone dateTimeZone;
    
//     /** Email of the user. */
//     private String email;
    
//     /** Set of functions/roles assigned to the user. */
//     private final Set<String> baseFunctionSet;

//     /**
//      * Constructs a UserPrincipal with all required attributes.
//      *
//      * @param id Unique identifier of the user (non-null)
//      * @param name Username of the user (non-null)
//      * @param locale User's locale; defaults to system locale if null
//      * @param dateTimeZone User's timezone; defaults to UTC if null
//      * @param email User's email (nullable)
//      * @param baseFunctionSet Set of user roles/functions; defaults to an empty set if null
//      */
//     public UserPrincipal(String id, String name, Locale locale, DateTimeZone dateTimeZone, String email, Set<String> baseFunctionSet) {
//         if (id == null || name == null) {
//             throw new IllegalArgumentException("User ID and name cannot be null.");
//         }
//         this.id = id;
//         this.name = name;
//         this.locale = (locale != null) ? locale : Locale.getDefault();
//         this.dateTimeZone = (dateTimeZone != null) ? dateTimeZone : DateTimeZone.UTC;
//         this.email = email;
//         this.baseFunctionSet = (baseFunctionSet != null) ? new HashSet<>(baseFunctionSet) : new HashSet<>();
//     }

//     /**
//      * Gets the unique ID of the user.
//      *
//      * @return User ID
//      */
//     public String getId() {
//         return id;
//     }

//     /**
//      * Gets the username of the user.
//      *
//      * @return Username
//      */
//     public String getName() {
//         return name;
//     }

//     /**
//      * Sets the username of the user.
//      *
//      * @param name New username
//      */
//     public void setName(String name) {
//         this.name = name;
//     }

//     /**
//      * Gets the user's locale.
//      *
//      * @return Locale
//      */
//     public Locale getLocale() {
//         return locale;
//     }

//     /**
//      * Sets the user's locale.
//      *
//      * @param locale New locale
//      */
//     public void setLocale(Locale locale) {
//         this.locale = locale;
//     }

//     /**
//      * Gets the user's timezone.
//      *
//      * @return Timezone
//      */
//     public DateTimeZone getDateTimeZone() {
//         return dateTimeZone;
//     }

//     /**
//      * Sets the user's timezone.
//      *
//      * @param dateTimeZone New timezone
//      */
//     public void setDateTimeZone(DateTimeZone dateTimeZone) {
//         this.dateTimeZone = dateTimeZone;
//     }

//     /**
//      * Gets the user's email.
//      *
//      * @return Email address
//      */
//     public String getEmail() {
//         return email;
//     }

//     /**
//      * Sets the user's email.
//      *
//      * @param email New email address
//      */
//     public void setEmail(String email) {
//         this.email = email;
//     }

//     /**
//      * Gets an unmodifiable view of the user's function/role set.
//      *
//      * @return Immutable set of user functions
//      */
//     public Set<String> getBaseFunctionSet() {
//         return Collections.unmodifiableSet(baseFunctionSet);
//     }

//     /**
//      * Adds a function/role to the user.
//      *
//      * @param function Function/role to add
//      */
//     public void addFunction(String function) {
//         baseFunctionSet.add(function);
//     }

//     /**
//      * Removes a function/role from the user.
//      *
//      * @param function Function/role to remove
//      */
//     public void removeFunction(String function) {
//         baseFunctionSet.remove(function);
//     }
// }
