
# Final Version

| **Qualified Name**                                         | **Name**                 | **Complexity** | **Coupling**  | **Size**       | **Lack of Cohesion** | **CBO** | **RFC** | **SRFC** | **DIT** | **NOC** | **WMC** | **LOC** | **CMLOC** | **NOF** | **NOSF** | **NOM** | **NOSM** | **NORM** | **LCOM** | **LCAM** | **LTCC** | **ATFD** | **SI**  | **MCC** | **NBD** | **LOC** | **#Pa** | **#MC** | **#AF** |
|------------------------------------------------------------|--------------------------|----------------|---------------|----------------|----------------------|---------|---------|----------|---------|---------|---------|--------|----------|--------|---------|--------|---------|---------|--------|--------|--------|---------|--------|--------|--------|--------|--------|--------|--------|
| com.sismics.reader.core.dao.file.html.FaviconDownloader     | FaviconDownloader        | low            | low           | low-medium     | low                  | 5       | 34      | 20       | 1       | 0       | 14      | 76     | 66       | 1      | 1       | 3      | 0       | 0       | 0.75   | 0.0    | 0.0    | 1       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.html.FaviconExtractor     | FaviconExtractor         | low-medium     | low           | low            | low                  | 4       | 22      | 18       | 2       | 0       | 14      | 39     | 35       | 2      | 1       | 9      | 0       | 1       | 0.778  | 0.5    | 1.0    | 0       | 0.222  |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.json.StarredReader        | StarredReader            | low            | low-medium    | low-medium     | low                  | 10      | 34      | 28       | 1       | 0       | 13      | 78     | 62       | 1      | 14      | 2      | 0       | 0       | 0.933  | 0.333  | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.jpa.UserArticleDao             | UserArticleDao           | low-medium     | low-medium    | low-medium     | medium-high          | 7       | 52      | 44       | 2       | 0       | 33      | 112    | 109      | 0      | 2       | 13     | 0       | 0       | 0.75   | 0.701  | 0.9    | 3       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.rss.RssReader             | RssReader                | very-high      | medium-high   | medium-high    | medium-high          | 18      | 113     | 65       | 2       | 0       | 123     | 351    | 255      | 11     | 12      | 33     | 0       | 4       | 0.932  | 0.735  | 0.75   | 2       | 0.242  |        |        |        |        |        |        |
| com.sismics.reader.constant.Constants                      | Constants                | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 3      | 0        | 0      | 2       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.rest.resource.SearchResource            | SearchResource           | medium-high    | low-medium    | low            | low                  | 9       | 141     | 16       | 1       | 0       | 8       | 33     | 30       | 1      | 0       | 5      | 0       | 0       | 0.0    | 0.55   | 1.0    | 2       | 0.0    |        |        |        |        |        |        |
| com.sismics.security.UserPrincipal                         | UserPrincipal            | low            | low           | low            | low-medium           | 1       | 14      | 0        | 1       | 0       | 14      | 42     | 35       | 6      | 0       | 14     | 0       | 0       | 0.889  | 0.7    | 0.89   | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.security.AnonymousPrincipal                    | AnonymousPrincipal       | low            | low           | low            | low                  | 1       | 9       | 0        | 1       | 0       | 9       | 27     | 23       | 2      | 1       | 9      | 0       | 0       | 0.833  | 0.593  | 0.944  | 0       | 0.0    |        |        |        |        |        |        |

---

# Initial Version

| **Qualified Name**                                         | **Name**                 | **Complexity** | **Coupling**  | **Size**       | **Lack of Cohesion** | **CBO** | **RFC** | **SRFC** | **DIT** | **NOC** | **WMC** | **LOC** | **CMLOC** | **NOF** | **NOSF** | **NOM** | **NOSM** | **NORM** | **LCOM** | **LCAM** | **LTCC** | **ATFD** | **SI**  | **MCC** | **NBD** | **LOC** | **#Pa** | **#MC** | **#AF** |
|------------------------------------------------------------|--------------------------|----------------|---------------|----------------|----------------------|---------|---------|----------|---------|---------|---------|--------|----------|--------|---------|--------|---------|---------|--------|--------|--------|---------|--------|--------|--------|--------|--------|--------|--------|
| com.sismics.reader.core.dao.file.html.FaviconDownloader     | FaviconDownloader        | low            | low           | low-medium     | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 80     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.html.FaviconExtractor     | FaviconExtractor         | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 29     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.json.StarredReader        | StarredReader            | low            | low           | low-medium     | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 65     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.jpa.UserArticleDao             | UserArticleDao           | low            | low           | low-medium     | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 118    | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.dao.file.rss.RssReader             | RssReader                | low            | low           | medium-high    | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 362    | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.core.constant.Constants                 | Constants                | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 15     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.reader.rest.resource.SearchResource            | SearchResource           | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 25     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.security.UserPrincipal                         | UserPrincipal            | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 42     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |
| com.sismics.security.AnonymousPrincipal                    | AnonymousPrincipal       | low            | low           | low            | low                  | 0       | 0       | 0        | 0       | 0       | 0       | 27     | 0        | 0      | 0       | 0      | 0       | 0       | 0.0    | 0.0    | 0.0    | 0       | 0.0    |        |        |        |        |        |        |

---

This should be much easier to read! Let me know if you'd like any additional formatting or details added.

---
---

### **Detailed Analysis of Code Metrics**

### **1. General Observations:**

- **Complexity, Coupling, and Size:**
  - **Complexity**: Most classes have shifted from "low" complexity in the initial version to **higher complexity levels** in the final version. For instance, `RssReader` moved from *low* to *very-high*, while `SearchResource` increased from *low* to *medium-high*.
  - **Coupling**: Initially, all classes exhibited **low coupling**. However, in the final version, classes like `RssReader` and `UserArticleDao` show **medium-high** and **low-medium coupling**, respectively.
  - **Size**: Although some classes retained a *low* size, others like `RssReader` and `UserArticleDao` reflect *medium-high* and *low-medium* size, indicating an increase in the codebase.

- **Lack of Cohesion:**
  - Most classes started with **low cohesion issues**, but `UserArticleDao` shows a shift to **medium-high lack of cohesion** in the final version, suggesting potential concerns in design or modularization.

---

### **2. Metrics Trends:**

#### **Increases in Metrics:**
- **Coupling Between Objects (CBO)**:
  - All classes initially had **0 CBO**, indicating no coupling. However, values have risen across the board in the final version. For example, `RssReader` now has a **CBO of 18**, suggesting tighter coupling between classes.

- **Response For a Class (RFC)**:
  - Initially, RFC was **0** for all classes, but in the final version, it increased significantly. `SearchResource` has an **RFC of 141**, and `RssReader` has **113**, indicating these classes now respond to many methods, affecting maintainability.

- **Weighted Methods per Class (WMC)**:
  - WMC increased from **0** to substantial values in most classes. For example, `RssReader`'s WMC is now **123**, signaling more complex methods or additional functionalities.

- **Lines of Code (LOC)**:
  - While LOC was already present in the initial version, slight changes are noticeable. For instance, `FaviconDownloader` had **80 LOC** initially, but this slightly reduced to **76 LOC**, hinting at potential optimizations.

#### **Stable Metrics:**
- **Depth of Inheritance Tree (DIT)** and **Number of Children (NOC)**:
  - These remained relatively **consistent**, with minimal or no changes. This suggests that the inheritance hierarchy remained stable.

#### **Improvements or Deterioration?**
- **Improvements**:
  - Minor reduction in **LOC** for some classes like `FaviconDownloader` could indicate code optimization.
  - **Cohesion metrics (LCOM)** remained relatively stable in some classes, e.g., `StarredReader` and `FaviconExtractor`, maintaining low values.

- **Deterioration**:
  - Increased **complexity**, **coupling**, and **size** generally indicate **deterioration** in code maintainability and modularity. Classes like `RssReader` and `SearchResource` reflect this trend significantly.

---

### **3. Is the Trend Consistent Across All Metrics?**

No, the trend is **not entirely consistent** across all metrics:
- Some classes like `Constants` and `AnonymousPrincipal` remain relatively **stable** in terms of complexity and coupling.
- Others, like `RssReader`, show **dramatic increases** in complexity, coupling, and size.
- **LOC** changes were minimal or even reduced in certain cases, suggesting some refactoring efforts despite the overall complexity increase.

---

### **4. Does This Align with Expectations?**

It **depends** on the context:
- If the project evolved with **new features** or **added functionality**, an increase in complexity, coupling, and size is **expected**.
- However, if the objective was to **optimize** or **refactor** the codebase, these increases indicate a **deterioration** in code quality, signaling potential design issues.

---

### **5. Factors Contributing to These Changes:**

- **Feature Additions**: New features naturally increase complexity and coupling, especially if they involve interactions across multiple classes.
- **Lack of Modularization**: Higher coupling and lower cohesion in classes like `UserArticleDao` and `RssReader` suggest potential problems with modular design.
- **Insufficient Refactoring**: Some classes show minimal effort in reducing complexity, possibly due to time constraints or lack of emphasis on refactoring.
- **Dependency Growth**: The rise in **CBO** and **RFC** indicates an increase in class dependencies and method interactions, contributing to higher maintenance efforts.

---

### **6. Have All Code Metrics Improved? Is That Even Possible? 🤨**

No, **not all code metrics have improved**. In fact, it’s **rare** for every metric to show improvement simultaneously. Here's why:

- **Trade-offs**: Improving one metric can negatively affect another. For example:
  - Reducing **LOC** through abstraction might increase **complexity** or **coupling**.
  - Enhancing **cohesion** could lead to more **classes** interacting, raising **CBO**.
  
- **Real-World Coding**: As projects grow, **complexity naturally increases** due to feature additions, bug fixes, and evolving requirements.

- **Balanced Metrics**: The goal is not to have *all* metrics improve but to strike a **balance** where code remains maintainable, efficient, and adaptable.

---

### **Conclusion**

The project has seen a **mixed bag of improvements and deteriorations**. While some code optimizations are evident (like LOC reductions), increased complexity, coupling, and cohesion issues in major classes like `RssReader` suggest areas that need attention. This trend aligns with typical software growth patterns but signals the need for **modularization** and **refactoring** efforts to ensure maintainability.