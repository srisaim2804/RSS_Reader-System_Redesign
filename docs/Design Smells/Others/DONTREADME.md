## Design Smells in AnonymousPrincipal.java 
### File_Path: reader-web-common/src/main/java/com/sismics/security/AnonymousPrincipal.java

## **1) Unutilized Abstraction** 
### **Definition:**
 Unutilized abstraction occurs when a class implements an interface but does not add meaningful behavior or is rarely used in a polymorphic way. Essentially, the abstraction does not contribute to the design, leading to unnecessary complexity.

### **How It Applies to `AnonymousPrincipal`:**
- The class implements the `IPrincipal` interface but does not provide any additional behavior or meaningful specialization.
- `AnonymousPrincipal` has methods that return either `null` (like `getId()`, `getEmail()`) or constant values (like `getName()` always returning `"anonymous"`).
- If `IPrincipal` defines important contract behavior, an anonymous user should have meaningful defaults instead of just returning `null`.

### **Refactoring Solution:**
- **Introduce Default Values:** Instead of returning `null`, return reasonable defaults.
- **Reassess the Need for AnonymousPrincipal:** If `AnonymousPrincipal` is only used in a few places and does not provide unique functionality, consider removing it and handling anonymous users differently (e.g., with a special case in `IPrincipal` implementations).
- **Use a Singleton Pattern:** Since anonymous users do not have unique data, a singleton instance can be used to avoid redundant instantiations.

### **Refactoring The Code:**
**Before:**
```
public class AnonymousPrincipal implements IPrincipal {
    public static final String ANONYMOUS = "anonymous";

    private Locale locale;
    private DateTimeZone dateTimeZone;
    
    @Override
    public String getId() {
        return null;
    }

    @Override
    public Locale getLocale() {
        return locale;
    }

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

    public void setDateTimeZone(DateTimeZone dateTimeZone) {
        this.dateTimeZone = dateTimeZone;
    }
}
```
**After:**
```
/**
 * Anonymous principal with meaningful defaults.
 */
public class AnonymousPrincipal implements IPrincipal {
    public static final String ANONYMOUS = "anonymous";

    private static final Locale DEFAULT_LOCALE = Locale.ENGLISH;
    private static final DateTimeZone DEFAULT_TIMEZONE = DateTimeZone.UTC;

    @Override
    public String getId() {
        return "ANON-USER"; // Meaningful default
    }

    @Override
    public Locale getLocale() {
        return DEFAULT_LOCALE;
    }

    @Override
    public DateTimeZone getDateTimeZone() {
        return DEFAULT_TIMEZONE;
    }

    @Override
    public String getEmail() {
        return "anonymous@domain.com"; // Meaningful default
    }
}
```

## **2) Deficient Encapsulation** 
### **Definition:**
Encapsulation ensures that class internals are not exposed unnecessarily, maintaining control over how data is accessed or modified. A class has deficient encapsulation if:
- Fields are exposed directly or through public setters.
- There is a lack of immutability when it makes sense.

### **How It Applies to `AnonymousPrincipal`:**
- The class has **public setter methods** (`setLocale()` and `setDateTimeZone()`), allowing external modifications to the locale and timezone.
- Since an anonymous user is **expected to have fixed values**, modifying these values externally breaks the design.

### **Refactoring Solution:**
- **Remove the public setter methods** (`setLocale()` and `setDateTimeZone()`) to ensure immutability.
- **Use a Singleton Pattern** (as done in the previous refactor), which naturally prevents modifications.
- **Initialize values inside the constructor or as constants.**

### **Refactoring The Code:**
**Before:**
```
public class AnonymousPrincipal implements IPrincipal {
    public static final String ANONYMOUS = "anonymous";

    /**
     * Constructor of AnonymousPrincipal.
     */
    public AnonymousPrincipal() {
        // NOP
    }
}

```
**After:**
```
public class AnonymousPrincipal implements IPrincipal {
    public static final String ANONYMOUS = "anonymous";

    /**
     * Singleton instance for anonymous principal.
     */
    private static final AnonymousPrincipal INSTANCE = new AnonymousPrincipal();

    /**
     * Private constructor to prevent instantiation.
     */
    private AnonymousPrincipal() {
        // Prevent modification
    }

    /**
     * Get the singleton instance.
     * @return The AnonymousPrincipal instance.
     */
    public static AnonymousPrincipal getInstance() {
        return INSTANCE;
    }
}

```

## Conclusion: 
The refactored `AnonymousPrincipal` class now provides meaningful behavior with default values (fixing **Unutilized Abstraction**) and ensures immutability using a Singleton pattern (fixing **Deficient Encapsulation**). These improvements make the class more robust, maintainable, and aligned with best design practices.

For checking the final code, please check the code in the provided file_path.