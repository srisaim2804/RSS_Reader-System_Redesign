
## Design Smells in Constants.java
### File Path: reader-core/src/main/java/com/sismics/reader/core/constant/Constants.java

## **Deficient encapsulation**
The manual refactoring of this smell is just adding a private constructor to the class.

Manual refactoring:
To prevent instantiation and enforce proper encapsulation, the following modifications were made:
- Added a private constructor to prevent object creation.
- Used final modifier to prevent inheritance.

```
public final class Constants {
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

LLM refactoring:
The LLM-generated refactoring followed a similar approach but had minor differences:
![claude.png](claude.png)


Manual refactoring:

Approach Taken:
The manually refactored version focuses on enforcing encapsulation by:
- Making the Constants class final to prevent inheritance.
- Adding a private constructor that throws UnsupportedOperationException to prevent instantiation.
- Keeping all constants within a single class without further categorization.

Strengths:
- Clearly prevents instantiation and inheritance, following best practices.
- Maintains a familiar structure without drastically changing the original class.
- Easy to understand and use since all constants remain in one place.

Weaknesses:
- Constants related to different functionalities (application settings, job events, etc.) are still mixed together, reducing modularity.
- If more constants are added, the class may become harder to manage.

LLM refactoring:

Approach Taken:
The LLM-generated refactoring further improves encapsulation and organization by:
- Keeping Constants as a final class with a private constructor.
- Introducing nested static classes (Defaults, Lucene, Jobs) to group related constants.
- Using AssertionError instead of UnsupportedOperationException to prevent instantiation.
- Keeping the nested classes private to ensure they are not instantiated.

Strengths:
- Improved modularity by categorizing constants, making the class easier to navigate.
- Reduces clutter in the main Constants class by logically grouping related constants.
- Better maintainability—new constants can be added in relevant nested classes.

Weaknesses:
- Slightly more verbose than manual refactored code.
- Some developers may find the additional structure unnecessary for small projects.

Main differences:
- LLM refactored code is more structured and categorized, making it easier to understand where each constant belongs.
  However, manual refactored code might be easier to scan for simple reference since all constants are in one place.
- Manual  refactored code is more concise as it avoids additional class definitions.
  However, LLM refactored code is more structured, which can be beneficial in larger projects.
- LLM refactored code better follows best practices by grouping related constants into nested static classes, enforcing encapsulation, and using AssertionError.
- Manual refactored code is simpler and more compact, making it easier for quick lookups.
  LLM refactored code is better structured and adheres to best practices, making it more maintainable in larger codebases. is better structured and adheres to best practices, making it more maintainable in larger codebases.

Where Manual Refactoring Excels:
- Suitable for small-scale projects with fewer constants.
- Retains a familiar structure, making it easier for developers accustomed to the original code.
- No added complexity—straightforward and efficient.

Where LLM Refactoring Excels:
- Provides a structured, modular approach, making it scalable for larger applications.
- Helps enforce stricter encapsulation by keeping constants within relevant categories.
- Reduces cognitive load when working with a large number of constants.
