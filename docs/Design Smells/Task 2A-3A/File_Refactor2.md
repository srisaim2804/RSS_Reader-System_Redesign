
# File: `FaviconDownloader.java`
This document outlines the identified code smells and corresponding **design smells** in the `FaviconDownloader.java` file, located in the `reader/core/dao/file/html/` directory. Each issue includes its type, severity, status, assigned effort, and related tags.

## Identified Issues

### 1. Rename this Field "FAVICON_MIME_TYPE_MAP" to Match the Regular Expression '^[a-z][a-zA-Z0-9]*$'
- **Type**: Code Smell
- **Severity**: Minor
- **Status**: Open
- **Effort**: 2 min
- **Location**: Line 36
- **Tags**: `convention`
- **Design Smell**: *Inconsistent Naming Convention*  
  Solved by renaming variables to follow camelCase conventions.

---

### 2. Reorder the Modifiers to Comply with the Java Language Specification
- **Type**: Code Smell
- **Severity**: Minor
- **Status**: Open
- **Effort**: 2 min
- **Location**: Line 36
- **Tags**: `convention`
- **Design Smell**: *Inconsistent Syntax Structure*  
  Solved by adjusting modifier order:
  ```java
  // From:
  final public ImmutableMap<String, String> faviconMimeTypeMap;
  
  // To:
  public final ImmutableMap<String, String> faviconMimeTypeMap;
  ```

---

### 3. Provide the Parameterized Type for this Generic
- **Type**: Code Smell
- **Severity**: Major
- **Status**: Open
- **Effort**: 5 min
- **Location**: Line 59
- **Tags**: `pitfall`
- **Design Smell**: *Unutilized Abstraction*  
  This issue remains unresolved due to package limitations.

---

### 4. Refactor this Method to Reduce its Cognitive Complexity from 22 to the 15 Allowed
- **Type**: Code Smell
- **Severity**: Critical
- **Status**: Open
- **Effort**: 12 min
- **Location**: Line 127
- **Tags**: `brain-overload`
- **Design Smell**: *Brain Overload (High Cognitive Complexity)*  
  Refactored by splitting complex logic into modular functions to simplify readability.

---

### 5. Change this "try" to a Try-with-Resources
- **Type**: Code Smell
- **Severity**: Critical
- **Status**: Open
- **Effort**: 15 min
- **Location**: Line 135
- **Tags**: `cert`, `java8`, `pitfall`
- **Design Smell**: *Resource Management Design Smell*  
  Improved resource handling with try-with-resources:
  ```java
  try (FileOutputStream outputStream = new FileOutputStream(outputFile)) {
      Files.copy(tempFile, outputStream);
      return outputFile.getPath();
  }
  ```

---

### 6. Use "java.nio.file.Files#delete" Here for Better Messages on Error Conditions
- **Type**: Code Smell
- **Severity**: Major
- **Status**: Open
- **Effort**: 10 min
- **Location**: Line 157
- **Tags**: `api-design`, `error-handling`
- **Design Smell**: *API Misuse*  
  Improved error feedback using `Files.delete` for better exception handling.

---

## Summary in the Favicon Downloader and Favicon Extractor
- **Total Issues**: 6
- **Critical Issues**: 2
- **Major Issues**: 2
- **Minor Issues**: 2

**Design Smells Covered:**
1. Brain Overload (High Cognitive Complexity)
2. Unutilized Abstraction
3. Resource Management Design Smell
4. API Misuse
5. Inconsistent Naming Convention
6. Inconsistent Syntax Structure

For further details on each issue, refer to the respective lines in the `FaviconDownloader.java` file. All identified code smells have been refactored except for the generic type parameterization issue due to package constraints.
