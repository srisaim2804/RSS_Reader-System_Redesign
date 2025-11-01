package com.sismics.security;

import java.util.Locale;

import org.joda.time.DateTimeZone;

/**
 * Anonymous principal.
 * 
 * @author jtremeaux
 */
public class AnonymousPrincipal implements IPrincipal {
    public static final String ANONYMOUS = "anonymous";
    
    /**
     * User locale.
     */
    private Locale locale;
    
    /**
     * User timezone.
     */
    private DateTimeZone dateTimeZone;
    
    /**
     * Constructor of AnonymousPrincipal.
     */
    public AnonymousPrincipal() {
        // NOP
    }
    
    @Override
    public String getId() {
        return null;
    }

    @Override
    public String getName() {
        return ANONYMOUS;
    }

    @Override
    public boolean isAnonymous() {
        return true;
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

    @Override
    public String getEmail() {
        return null;
    }
    
    /**
     * Setter of dateTimeZone.
     *
     * @param dateTimeZone dateTimeZone
     */
    public void setDateTimeZone(DateTimeZone dateTimeZone) {
        this.dateTimeZone = dateTimeZone;
    }
}

// package com.sismics.security;

// import java.util.Locale;


// import org.joda.time.DateTimeZone;

// /**
//  * Anonymous principal.
//  * Singleton implementation to represent an unauthenticated user with predefined defaults.
//  */
// public class AnonymousPrincipal implements IPrincipal {
//     public static final String ANONYMOUS = "anonymous";

//     /**
//      * Singleton instance for anonymous principal.
//      */
//     private static final AnonymousPrincipal INSTANCE = new AnonymousPrincipal();

//     /**
//      * Default locale and timezone.
//      */
//     private static final Locale DEFAULT_LOCALE = Locale.ENGLISH;
//     private static final DateTimeZone DEFAULT_TIMEZONE = DateTimeZone.UTC;

//     /**
//      * Private constructor to prevent instantiation.
//      */
//     private AnonymousPrincipal() {
//         // Prevent external instantiation
//     }

//     /**
//      * Get the singleton instance.
//      * @return The AnonymousPrincipal instance.
//      */
//     public static AnonymousPrincipal getInstance() {
//         return INSTANCE;
//     }

//     @Override
//     public String getId() {
//         return "ANON-USER"; // Provide a meaningful default
//     }

//     @Override
//     public String getName() {
//         return ANONYMOUS;
//     }

//     @Override
//     public boolean isAnonymous() {
//         return true;
//     }

//     @Override
//     public Locale getLocale() {
//         return DEFAULT_LOCALE;
//     }

//     @Override
//     public DateTimeZone getDateTimeZone() {
//         return dateTimeZone;
//     }

//     @Override
//     public String getEmail() {
//         return "anonymous@domain.com"; // Provide a reasonable default instead of null
//     }
// }

