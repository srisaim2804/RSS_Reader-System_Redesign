- use 6 code metrics which also includes OOPS.
    - `Cyclomatic Complexity`, `Code Duplication`, `NPathComplexity`, `Lines of Code`, `Coupling Between Objects`, `Response for a Class`, `Number of Methods`.
    - provide their implications in terms of :
        - software quality
        - maintainability
        - potential performance issues
    - how they guide in refactoring
    - Provide insights into how each metric reflects on the project’s current state.


---

Report of CodeMR :
The provided project has the following things : 
- 5 classes with high complexity and high coupling
- 1 class with high coupling
- 2 classes with high complexity
- 0 classes with low cohesion, high complexity and high coupling.

High coupling and high complexity classes include :
- Subscription resource
- User Resource
- Subscription import Async listener
- feed service
- indexing service

Other Problematic classes include : 
- ArticleDAO [high coupling]
- RSS Reader [high complexity]
- Categorie resource [high complexity]

## Classes with High Coupling, High Complexity (#5)

| ID  | Class                  | Coupling | Complexity | Lack of Cohesion | Size | LOC | CBO | WMC | RFC | NOM |
|---- |------------------------|----------|------------|-------------------|------|-----|----|----|----|----|
| 1   | SubscriptionResource   | 🔴       | 🔴         | 🟢                | 🟡   | 365 | 39 | 55 | 393 | 10 |
| 2   | UserResource           | 🔴       | 🔴         | 🟢                | 🟡   | 357 | 37 | 70 | 212 | 11 |
| 3   | SubscriptionImport...  | 🔴       | 🔴         | 🟢                | 🟢   | 277 | 45 | 58 | 370 | 6  |
| 4   | FeedService            | 🔴       | 🔴         | 🟡                | 🟢   | 268 | 44 | 70 | 277 | 14 |
| 5   | IndexingService        | 🟠       | 🟠         | 🟢                | 🟢   |  92 | 22 | 27 | 152 | 9  |


## Classes with High Coupling (#1)

| ID  | Class       | Coupling | Complexity | Lack of Cohesion | Size | LOC | CBO | CBO APP | CBO LIB | RFC |
|---- |------------|----------|------------|-------------------|------|-----|----|--------|--------|----|
| 1   | ArticleDao | 🔴       | 🟢         | 🟢                | 🟢   | 88  | 31 | 6      | 25     | 52 |

---

## Classes with High Complexity (#2)

| ID  | Class            | Coupling | Complexity | Lack of Cohesion | Size | LOC | WMC  | RFC | NOM | NOF | DIT |
|---- |-----------------|----------|------------|-------------------|------|-----|----|----|----|----|----|
| 1   | RssReader       | 🟡       | 🔴         | 🟠                | 🟡   | 362 | 217 | 93 | 14 | 10 | 2  |
| 2   | CategoryResource | 🟡       | 🟠         | 🟢                | 🟢   | 160 | 26  | 159 | 6  | 0  | 2  |

**Legend:**
- 🔴 = High
- 🟠 = Medium
- 🟢 = Low
- 🟡 = Moderate

### **Summary Table**
| Metric  | Measures | High Value Means | Low Value Means | Improvement Strategies |
|---------|---------|-----------------|-----------------|--------------------|
| **LOC** | Code size | Hard to maintain | Possibly underutilized | Modularize large functions |
| **CBO** | Class dependencies | High coupling, hard to test | Good modularity | Use Dependency Injection |
| **WMC** | Class complexity | Hard to understand | Simple and maintainable | Split into smaller classes |
| **RFC** | Class interaction | Hard to debug | Good isolation | Reduce unnecessary method calls |
| **NOM** | Number of methods | May violate SRP | Possibly underutilized | Follow SRP and modularization |


### **Summary Table**
| Metric  | Measures | High Value Means | Low Value Means | Improvement Strategies |
|---------|---------|-----------------|-----------------|--------------------|
| **CBO App** | Class dependencies **within the project** | High coupling, hard to modify | Loose coupling, better modularity | Use Dependency Injection (DI) |
| **CBO Lib** | Dependencies **on external libraries** | Too much reliance on libraries | More independent code | Reduce deep external dependencies |
| **RFC** | Method interaction count | Hard to debug, tightly connected | Good isolation, easier testing | Reduce unnecessary method calls |
| **NOF** | Number of fields/variables | Possibly data-heavy class | Possibly well-structured | Follow Encapsulation, break into smaller classes |
| **DIT** | Depth of inheritance hierarchy | Too deep, hard to debug | Flat hierarchy, simple structure | Use **composition over inheritance** |

These columns represent key **code metrics** used in software quality analysis, particularly from **Chidamber & Kemerer (CK) Object-Oriented Metrics**.

### **1️⃣ LOC (Lines of Code)**
- **Definition**: The total number of lines in a class/method.
- **Implications**:  
  - Higher LOC may indicate **poor maintainability** and **complexity**.
  - Very low LOC might indicate **overly fragmented code** (too many small methods).
- **Refactoring Suggestion**: Reduce LOC by **modularizing large methods** and following **Single Responsibility Principle (SRP)**.

---

### **2️⃣ CBO (Coupling Between Objects)**
- **Definition**: Measures how many classes a given class is coupled with.
- **Implications**:  
  - **High CBO (>10)**: Tight coupling, making the code **harder to modify and test**.
  - **Low CBO (<4)**: Good modularity, **easier to maintain**.
- **Refactoring Suggestion**: Reduce dependencies using **Dependency Injection (DI)** and **design patterns like Factory or Observer**.

---

### **3️⃣ WMC (Weighted Methods per Class)**
- **Definition**: The total number of methods in a class, weighted by complexity.
- **Implications**:  
  - **High WMC (>50)**: A class is too **complex and difficult to maintain**.
  - **Low WMC**: Class is likely well-structured.
- **Refactoring Suggestion**:  
  - Break down large classes into **smaller, more focused classes**.
  - Use **inheritance or interfaces** to separate concerns.

---

### **4️⃣ RFC (Response for a Class)**
- **Definition**: The number of methods that can be invoked in response to a message (including inherited methods).
- **Implications**:  
  - **High RFC (>100)**: The class is **too interconnected**, making debugging harder.
  - **Low RFC**: The class has **limited interactions**, which is **good for maintainability**.
- **Refactoring Suggestion**: Reduce excessive method calls by **following encapsulation** and **avoiding deep method chains**.

---

### **5️⃣ NOM (Number of Methods)**
- **Definition**: Total number of methods in a class.
- **Implications**:  
  - **High NOM**: Might indicate **violations of SRP**, leading to **low cohesion**.
  - **Low NOM**: Could indicate **underutilization** of the class.
- **Refactoring Suggestion**:  
  - **Large classes**? Split them into **multiple smaller classes**.
  - **Too few methods**? Ensure classes have a **clear purpose** and are not just placeholders.

Sure! These additional metrics provide deeper insights into **code complexity, coupling, and object-oriented design quality**. Here's what they mean:

---

### **1️⃣ CBO App (Coupling Between Objects - Application Level)**
- **Definition**: Measures **coupling** between classes **within your application**.
- **Implications**:  
  - **High CBO App** → Classes are **tightly coupled**, making modifications risky.  
  - **Low CBO App** → Good modularity, **easier to maintain and test**.  
- **Refactoring Suggestion**: Reduce excessive dependencies by **applying Dependency Injection (DI)** and **interface-based programming**.

---

### **2️⃣ CBO Lib (Coupling Between Objects - Library Level)**
- **Definition**: Measures **how much your code depends on external libraries**.
- **Implications**:  
  - **High CBO Lib** → Your code is **highly dependent** on external libraries, which can cause **compatibility issues** when updating dependencies.  
  - **Low CBO Lib** → More independent code, easier to **migrate or refactor**.  
- **Refactoring Suggestion**:  
  - Minimize **hard dependencies** on libraries by **using abstraction layers**.  
  - Avoid **deeply nested external library calls** inside your business logic.

---

### **3️⃣ RFC (Response for a Class)**
- **Definition**: The number of methods that can be **executed in response to a message** (including inherited methods).  
- **Implications**:  
  - **High RFC (>100)** → The class is **too interconnected**, making debugging harder.  
  - **Low RFC** → The class has **limited interactions**, which improves maintainability.  
- **Refactoring Suggestion**:  
  - Reduce method calls by **removing unnecessary dependencies**.  
  - Follow the **Law of Demeter (LoD)** to minimize excessive interactions.

---

### **4️⃣ NOF (Number of Fields)**
- **Definition**: The **total number of attributes/fields** (variables) in a class.  
- **Implications**:  
  - **High NOF (>15-20)** → Indicates **data-heavy classes** that might violate **Single Responsibility Principle (SRP)**.  
  - **Low NOF** → The class is **lightweight** and possibly **well-structured**.  
- **Refactoring Suggestion**:  
  - If NOF is **too high**, consider **breaking the class into multiple smaller classes**.  
  - Use **Encapsulation** to keep fields **private and accessed via methods**.

---

### **5️⃣ DIT (Depth of Inheritance Tree)**
- **Definition**: The number of levels **from the root class to the current class** in the inheritance hierarchy.  
- **Implications**:  
  - **High DIT (>5-6)** → Deep inheritance can make code **harder to understand and debug**.  
  - **Low DIT (0-1)** → Indicates **a flat hierarchy**, which is usually **easier to maintain**.  
- **Refactoring Suggestion**:  
  - If DIT is too **high**, **reduce deep inheritance** by using **composition over inheritance**.  
  - If DIT is **too low**, check if some code can **reuse behavior via inheritance**.

---
---

# SonarQube Analysis : 
Sonarqube is able to analyse the cyclomatic complexity and the cognitive complexity. the following are the cyclomatic complexity values for each folder : 
- reader-core : 1283
- constant : 0
- dao :736
- event : 26
- listener : 68
- model : 243
- service : 95
- util : 115

The following are cognitive complexities : 
- reader-core : 850
- constant : 0
- dao : 479
- event : 3
- listener : 124
- model : 8
- service : 126
- util : 110

## **1️⃣ Cyclomatic Complexity (CC)**
**Definition**: Measures the **number of independent execution paths** in a program.  
- It is based on **decision points** like `if`, `while`, `for`, `switch-case`, etc.  
- Higher CC = **More complex code**, harder to test and maintain.  

### **How It's Calculated**
Cyclomatic Complexity **(M)** is calculated as:  
\[
M = E - N + 2P
\]
Where:  
- **E** = Number of edges in the control flow graph  
- **N** = Number of nodes (statements, conditions)  
- **P** = Number of connected components (typically 1 for a single function)  

### **Typical Complexity Ranges**
| Cyclomatic Complexity | Meaning |
|----------------|--------------------------------------|
| 1-10 | Simple, easy to maintain |
| 11-20 | Moderate complexity, might need refactoring |
| 21-50 | High complexity, difficult to test |
| >50 | Extremely complex, should be rewritten |

✅ **Refactoring Tip**: Reduce CC by **simplifying conditions** and **breaking down large functions**.

---

## **2️⃣ Cognitive Complexity**
**Definition**: Measures how difficult a piece of code is to **understand** and reason about.  
- Unlike Cyclomatic Complexity, it **does not just count decision points**.  
- It penalizes **nested loops, recursion, deeply nested conditions, and confusing logic**.  

### **How It's Different from Cyclomatic Complexity**
| Feature | Cyclomatic Complexity | Cognitive Complexity |
|---------|----------------|----------------|
| Measures | **Number of execution paths** | **Human mental effort to understand** |
| Penalizes | `if`, `for`, `while`, `switch` | **Deep nesting, recursion, non-linear jumps** |
| What it ignores | Readability, nesting, indentation | Simple `if` statements, short methods |
| Refactoring Focus | **Splitting large methods** | **Making logic easier to read** |

### **When to Worry?**
| Cognitive Complexity | Meaning |
|----------------|--------------------------------------|
| 1-5 | Easy to read and understand |
| 6-10 | Somewhat complex, may need simplification |
| 11-20 | Hard to follow, refactoring needed |
| >20 | Very difficult to maintain, should be rewritten |

✅ **Refactoring Tip**: Reduce Cognitive Complexity by **avoiding deep nesting** and **splitting logic into helper functions**.
