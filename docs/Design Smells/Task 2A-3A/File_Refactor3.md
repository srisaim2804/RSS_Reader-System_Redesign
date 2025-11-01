## Design Smells in Constants.java
### File Path: reader-core/src/main/java/com/sismics/reader/core/constant/Constants.java

## **Deficient encapsulation**
Deficient encapsulation occurs when a class exposes unnecessary details, 
such as allowing instantiation of a utility class, violating encapsulation principles and leading to potential misuse.

Sonarqube results for this file is as follows:
![images/img_1.png](images/img_1.png)
Problem: Implicit Public Constructor

In Java, if no constructor is explicitly defined in a class, the compiler automatically provides a
default public constructor. Since Constants.java is a utility class (a class that only contains static
constants and methods), it should not be instantiated.
Allowing instantiation of a utility class violates encapsulation and leads to several issues:
- Unnecessary Instantiation: Utility classes are meant to be used statically, meaning there is no need to create an instance.
  If instantiated accidentally, it results in unneeded memory allocation, making the code inefficient.
- Violation of Encapsulation: Encapsulation ensures that only necessary details are exposed while keeping the internal structure protected.
  A public constructor in a utility class contradicts this principle, as it allows object creation when none is required.
- Reduced Maintainability: Future developers might misunderstand the class's purpose and attempt to instantiate or extend it, causing unexpected behavior.
  If instantiation is used in different parts of the codebase, removing or restricting it later becomes difficult.

Refactoring plan:
To enforce proper encapsulation and prevent misuse, a private constructor should be explicitly
defined.
Refactored(added) code for Constants.java
```
public class Constants {
    // Private constructor to prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    /**
     * Default locale.
     */
    public static final String DEFAULT_LOCALE_ID = "en";
    // other static constants
}
```