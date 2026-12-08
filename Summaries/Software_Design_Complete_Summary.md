# Software Design — Complete Lecture Summary, Worksheet & Self-Evaluation Quiz

**Chapter 4 · Software Engineering — Exam preparation**  
**Materials used:** `software_design1.pdf` (20 slides), `software_design2.pdf` (11 slides), from `04 Software Design-20261019(4).zip`; `SW design worksheet(1).pdf` (9 pages); your screenshots of the self-evaluation quiz (Questions 1–5) and worksheet submissions (Questions 1–33).  
**Purpose:** A comprehensive English-language study guide, organized like the Chapter 1–3 summaries: **Part I: lecture → Part II: complete worksheet → Part III: self-evaluation quiz → Part IV: exam revision**.  
**Notation:** **True / False** indicates the course question's expected answer; **Good / Not Good** refers to the design assessment. **[CORRECTION]** highlights the revised answers to worksheet Questions **27, 32, 33**. **Course vs. practical nuance:** Some metrics and broad principle statements are simplified in quiz questions; caveats are identified explicitly rather than silently changing the course's framing.

---

# Part I — Lecture Summary

## 1. What Is Software Design? (Lecture 1, slides 2–4)

**Design** means developing a plan or representation for something before making it. **Software design** is the process of **problem-solving and planning a software solution**, taking requirements into account and guiding implementation.

- A very small program may need little formal design, but a **real-world software system** needs a systematic structure.
- Design makes a complicated solution **understandable** and helps avoid **expensive conceptual mistakes**.
- It allows **teams with different responsibilities** to collaborate on one system.
- Thoughtful design supports **maintainability**, evolution, communication, and implementation planning.
- Design is not synonymous with **writing code** or **drawing a UML diagram**: those may express or realize design decisions.

**Exam sentence:** *Software design is an iterative planning and problem-solving process that transforms requirements into an understandable, maintainable solution and guides implementation.*

## 2. Design Is a Wicked, Sloppy, Heuristic Process (Lecture 1, slide 5)

The lecture quotes Steve McConnell (*Code Complete*, 2nd edition): design should be treated as a **wicked, sloppy, heuristic** process; developers should **not settle for the first design**, should **collaborate**, **strive for simplicity**, **prototype when necessary**, and **iterate repeatedly**.

| Concept | Meaning | Exam implication |
|---|---|---|
| **Wicked problem** | The problem and a satisfactory solution may become clearer only while exploring solutions. | Different teams can legitimately produce different designs. |
| **Sloppy process** | Design involves uncertainty, exploratory attempts, and dead ends rather than a guaranteed linear path. | It is cheaper to discover and correct design mistakes before implementing a large amount of code. |
| **Heuristic process** | Uses experience-based rules of thumb, not an algorithm guaranteed to produce one unique optimum. | Design guidelines are useful but do not guarantee deterministic results. |
| **Iterative** | Repeatedly evaluate, revise, and improve alternatives. | Requirements, architecture, detailed design, and code can influence one another. |
| **Collaborative** | Stakeholders and developers compare assumptions and trade-offs. | Review designs with others; avoid relying only on an individual's first idea. |
| **Simplicity** | Prefer the simplest adequate design that satisfies real requirements. | Unnecessary sophistication is not automatically future-proof. |

**Exam trap:** Software design is **not deterministic**; a technique need not yield the same output in the hands of different competent teams. “Good enough” often involves contextual trade-offs rather than a precise universal stopping rule.

## 3. Software Design from Low-Level to High-Level (Lecture 1, slides 6–7; Worksheet Task 2)

The lecture spans a range of abstraction levels, not one rigid sequence.

| Design level | Main question | Typical activities | Web search engine example |
|---|---|---|---|
| **Algorithm engineering** | *Which algorithm/data structure solves this particular problem efficiently?* | Design, analysis, optimization, profiling, experiments. | Crawling/scheduling algorithms, inverted index creation, relevance ranking, fast query processing. |
| **Detailed software design** | *How are the individual modules/classes structured and interconnected?* | Classes, interfaces, methods, data structures, local interactions. | `Crawler`, `IndexManager`, `RankingService`, `QueryProcessor`, their APIs and data exchange. |
| **Software architecture design** | *How is the entire system organized?* | High-level components, responsibilities, deployment structure, connections, major design decisions. | Architecture with crawling, indexing, query-processing, ranking, and storage subsystems; distributed services or nodes. |

**Lecture examples:** algorithm engineering includes a custom path-finding algorithm for a game AI; detailed design includes class structures of a task-management tool or an e-commerce database schema; architecture includes microservices for e-commerce or event-driven smart-home software.

**Memory aid:** **Algorithm = how to compute; detailed design = how components are built; architecture = how the overall system is organized.** These levels can be revisited and refined iteratively.

## 4. Models: the Primary Means of Design (Lecture 1, slides 8–9)

A **model** is a purposeful **abstract representation** of a system. It keeps what is important for the current question and leaves out other details. Different models can present different views of the *same system*.

- **Class model:** classes, attributes, methods, associations, and multiplicities.
- **Instance/object model:** actual objects and their links **at a particular moment**.
- **Behavioral model:** activities or messages explaining how a system behaves.
- **Architecture model:** high-level components and their connections.

For example, a class model may show that `Project` contains `Table` instances, and each `Table` contains `Cell` instances. An instance diagram could show the concrete object `project1`, the particular table `tableA`, and several actual cells.

**Exam sentence:** *A model is an abstract representation of a system used to communicate design decisions at an appropriate level of detail.*

## 5. Meta-Models, Modeling Languages, and the UML (Lecture 1, slides 10–15)

### Model vs. meta-model

A **meta-model** is a **model describing the structure of other models**. Models are instances of the rules specified by their meta-model.

- **Model:** a UML class diagram for a shopping application.
- **Meta-model:** the UML rules defining what a `Class`, `Property`, `Association`, or `Generalization` is and how they are connected.
- **Meta-meta-model:** the level defining the concepts used to create meta-models; the lecture mentions the **Meta-Object Facility (MOF)**.

**Simple analogy:** an individual Java object relates to its class roughly as a UML diagram relates to its meta-model: the higher level defines what the lower level is allowed to contain.

### A modeling language needs three things

| Concept | Meaning | Example |
|---|---|---|
| **Abstract syntax** | Which model elements and relationships exist; typically specified by a meta-model. | A class may own attributes and operations. |
| **Concrete syntax** | How those elements are written or drawn. | A UML class box, arrow, or PlantUML text. |
| **Semantics** | What these elements **mean**. | An association indicates a relationship; generalization represents an `is-a` relation. |

A language with informally defined semantics is often called **semi-formal**. The lecture gives UML graphical and **PlantUML textual syntax** for the same shopping-system class model.

```plantuml
@startuml
class Customer
class Order {
  - id: String
  - total: Double
}
class Item {
  - quantity: Integer
  - price: Double
}
Customer "1" -- "*" Order
Order "1" *-- "1..*" Item
@enduml
```

*The PlantUML code is a teaching illustration consistent with the lecture's class-model examples, not an exact reproduction of the slide.*

## 6. How to Create Useful Design Diagrams (Lecture 1, slide 16)

- Use **commonly understood notation**, such as UML, to support communication.
- Start **lightweight** (a sketch or whiteboard is often sufficient for early exploration).
- Improve **readability, completeness, and precision** as the design matures.
- Go from **high-level ideas** toward detailed models; do not prematurely overload a diagram.
- **Iterate**: revise the diagram when design decisions change.

**Important:** The purpose of a diagram is **communication**, not visual complexity. Mixing high-level architecture and implementation in one view can violate **abstraction** and **separation of concerns**, even if it seems convenient for traceability.

## 7. Software Design in the Age of Generative AI (Lecture 1, slide 17)

The lecture contrasts claims about AI replacing design with these realities:

- **Intent and trade-offs are still human decisions.** An LLM cannot independently establish the business purpose and all stakeholder priorities.
- **Boundaries and contracts still govern.** Define interfaces and validation rules for external or probabilistic components.
- **AI can draft abstractions; humans define and review them.** Generated class diagrams and code still require engineering judgment.
- **Probabilistic components require designed safeguards**: validation, retries, fallbacks, failure handling, and observability.
- **Design preserves ownership and traceability** even when large parts of the code are AI-generated.

**Example:** A cloud-LLM rewrite feature should not be called directly from the editor's UI. Route it through an `LLMGateway` with a stable interface, private vendor details, strict output schema validation, and a safe fallback.

## 8. Abstraction — Focus on Essential Features (Lecture 2, slide 2)

**Abstraction** means describing the **essential** properties of something for a particular task or context and omitting irrelevant details.

- In an **architecture diagram**, a component's internal algorithms are usually unimportant.
- In the **detailed design** of `Order`, `orderId`, `addOrderItem()` or `calculateTotal()` may be important.
- The particular database server that stores an order is normally **not essential** to the `Order` class model.

```java
class Order {
    private String orderId;
    private List<OrderItem> items;

    public void addOrderItem(OrderItem item) { /* ... */ }
    public double calculateTotal() { /* ... */ return 0; }
}
```

The code expresses a useful **business abstraction** without exposing SQL queries or server configuration. What is considered essential changes with the model's purpose.

**Exam sentence:** *Abstraction focuses on the essential features of a design element at a particular level of detail and hides irrelevant complexity.*

## 9. Hierarchy — Organize and Refine Abstractions (Lecture 2, slide 3)

**Hierarchy** means a ranking or ordering of abstractions. It organizes complex structures so each level can be understood in manageable terms.

| Hierarchy type | Example | Key meaning |
|---|---|---|
| **Generalization (`is-a`)** | `Car` is a `Vehicle`. | A subclass specializes a more general concept. |
| **Part-of (`has-a`)** | `Order` consists of `OrderItem`s. | Whole/part decomposition. |
| **Model refinement** | A high-level activity is detailed in another activity diagram or pseudocode. | Move systematically from coarse to fine detail. |

```java
class Vehicle { /* general concept */ }
class Car extends Vehicle { /* specific concept */ }
```

**Exam warning:** A design does **not** demonstrate an inheritance hierarchy simply because it has three classes. There must be an actual generalization/specialization relationship.

## 10. Modularity — Cohesive, Loosely Coupled Modules (Lecture 2, slides 4 and 7)

**Modularization** is decomposing a system into **modules** to reduce overall complexity. The intended property is a system of **highly cohesive and loosely coupled modules**.

- **High cohesion (inside a module):** related data and responsibilities belong together.
- **Low coupling (between modules):** other components depend on as little internal knowledge as possible.
- **Well-defined interfaces:** modules interact through explicit contracts.
- **Hidden internals:** changes inside one module should not unnecessarily affect the others.

Example decomposition for a library system:

```text
LibraryManagementSystem
  ├── Book       → book state and book-related operations
  └── User       → user state and borrowing-related operations
```

As a project grows, `LibraryManagementSystem` might be decomposed further, e.g. into `BookCatalog`, `UserManagement` and `LoanService`, but avoid splitting merely to increase the number of classes.

**Exam sentence:** *Modularity reduces system complexity by dividing functionality into cohesive, loosely coupled units with well-defined interfaces.*

## 11. Parnas: Hide Difficult or Change-Prone Design Decisions (Lecture 2, slide 5)

The lecture cites **David Parnas**: it is often mistaken to divide a system into modules merely according to **steps in a flowchart**. Instead:

1. Identify **difficult design decisions** and decisions likely to **change**.
2. Make modules responsible for **hiding** those decisions.
3. Expose only stable, minimal interfaces to other modules.

**Example:** If you may change an LLM provider or a search-ranking algorithm, hide the vendor-specific or ranking implementation behind an interface. The rest of the editor/search engine should not need to change.

**Trap:** A module is not automatically a good module simply because it corresponds to one step in the runtime sequence.

## 12. Information Hiding and Encapsulation (Lecture 2, slide 6)

**Information hiding** means modules reveal as little as possible about their inner design decisions. **Encapsulation** separates the **external contract/interface** from the **hidden implementation**.

```java
class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

The client can use public methods but cannot directly change the private balance. The implementation can evolve as long as the public contract is respected.

**Important nuance:** `private` alone does **not guarantee strong information hiding**. For example, `public List<Book> getBorrowedBooks() { return borrowedBooks; }` exposes a *mutable internal list*, allowing clients to change it without `borrowBook()`. A defensive copy or unmodifiable view may be preferable.

```java
public List<Book> getBorrowedBooks() {
    return List.copyOf(borrowedBooks);
}
```

In some simplified worksheet questions, private fields with public methods count as support for information hiding; in a **real code review**, also inspect what those methods expose.

## 13. Separation of Concerns (Lecture 2, slide 8)

**Separation of Concerns (SoC)** means treating **different aspects of the problem separately** rather than mixing unrelated responsibilities.

Examples in the lecture include separate modules, hierarchies, model views, organizational responsibilities, and subprocesses.

| Mixed concerns (weak) | Separate concerns (stronger) |
|---|---|
| UI directly calls vendor-specific LLM API | UI → service → `LLMGateway` → provider |
| Business object manages SQL persistence and user-interface rendering | Domain model, repository, UI separated |
| One diagram combines every architecture and implementation detail | Architecture diagram and separate detailed class diagrams |
| `User` directly modifies `Book` internal state everywhere | Stable, purpose-specific public operations and contracts |

**Difference from Modularization:** *Modularity* focuses on dividing the system into modules; *SoC* focuses on keeping different issues/responsibilities separate. They frequently reinforce each other, but are not synonyms.

## 14. Four Core Design Principles — Comparison (Lecture 2, slides 2–9)

| Principle | Core question | Typical support | Typical violation |
|---|---|---|---|
| **Abstraction** | What is essential here? | Architecture hides implementation details; `Employee` models employee concepts. | Architecture and low-level code mixed in one over-detailed diagram. |
| **Modularization** | How should we divide the system? | Separate cohesive services or classes. | One giant module with unrelated responsibilities. |
| **Information Hiding & Encapsulation** | What must be kept private behind an interface? | Private state, stable API, `LLMGateway`. | Direct access to public mutable fields or vendor-specific internals. |
| **Separation of Concerns** | Which aspects should be treated independently? | UI, persistence, business logic in distinct parts. | Directly embedding API details in UI; mixing design abstraction levels. |

**Hierarchy** complements these principles by organizing general/specific or whole/part relationships and model refinements.

## 15. Cohesion and Coupling: The Two Important Structural Qualities

**Cohesion = relatedness within a class/module.** A highly cohesive component does one clearly related kind of work. **Coupling = dependency between different classes/modules.** Loose coupling reduces change propagation.

- Aim for **high cohesion and low coupling**.
- Cohesion is about **inside one class**; coupling is about **connections to other classes**.
- A method that touches several class-level fields can connect otherwise separate groups for cohesion purposes.
- Two classes depending on one another are counted **once per distinct class** for CBO, not once per call or per direction.

**Exam trap:** Higher cohesion is desirable, but a **higher numerical LCOM4** means **less** cohesion. A **higher numerical CBO** means **more** classes are coupled to the class.

## 16. LCOM4 — Lack of Cohesion of Methods (Worksheet Task 4)

The worksheet defines **LCOM4** as the number of **connected components of methods within a class**. Two methods are connected if **they access the same class-level field** or **one calls the other**; connections can also be *transitive*.

**Procedure:**

1. List the relevant methods (in this worksheet, **do not count constructors**, since they generally initialize all fields and would artificially join unrelated groups).
2. For each method, record the **instance fields accessed** and **other methods it calls**.
3. Connect methods when they share a field or call each other.
4. Count the remaining separate groups. The count is **LCOM4**.

| LCOM4 | Interpretation in worksheet | Design action |
|---|---|---|
| **0** | No relevant methods; also considered a weak class by this metric. | Examine purpose. |
| **1** | One connected component → high cohesion. | Usually desirable. |
| **2** | Two disconnected method groups. | Consider a split **if it makes domain sense**. |
| **3+** | Three or more disconnected groups. | Inspect possible mixed responsibilities. |

**Source caveat:** The worksheet cites Aivosto's LCOM4 definition; that source explicitly **ignores constructors and destructors** and warns that a data class may still be well-designed despite a high LCOM4. Getters/setters *are* considered methods in that definition. See: https://www.aivosto.com/project/help/pm-oo-cohesion.html

### Tiny example: how shared attributes make a group

```java
class PersonRecord {
    String name;
    int age;
    String getName() { return name; }
    void setName(String value) { name = value; }
    int getAge() { return age; }
}
```

`getName` and `setName` are connected by `name`; `getAge` accesses only `age`. **LCOM4 = 2**. Splitting such a simple *data class* into two classes is not automatically good design; interpret the metric in context.

## 17. CBO — Coupling Between Objects (Worksheet Task 5)

**CBO** counts how many **other distinct classes** are coupled to a given class. Count both **outgoing** and **incoming** dependencies as a **set**; **do not count a class twice** if two-way or if there are multiple calls.

**Procedure:**

1. Draw a graph of classes with links for associations, aggregations and relevant method/field dependencies.
2. For each class, identify its **distinct neighbors**.
3. Count unique neighbors: this is the class's **CBO** (according to the worksheet's framing).

Example:

```text
A ── B ── C ── D
│         ▲
└─────────┘
```

Edges are `A–B`, `B–C`, `A–C`, `C–D`. Therefore **A=2, B=2, C=3, D=1**.

**Exam trap:** CBO measures **number of other classes coupled**, not the number of arrows, objects, method calls, UML multiplicities, or the size of a class.

---
# Part II — Complete Worksheet (Tasks 1–6; Moodle Questions 1–33)

## Worksheet Task 1 — LLM-Based Document Editor Design (Moodle Questions 1–6)

**Scenario:** The document editor adds cloud-LLM features for **rewrite** and **summarize**. The design must remain **maintainable, testable, and safe** with probabilistic model behavior. For each option, assess **Good / Not Good** and, when not good, identify at least one of: Abstraction, Information Hiding & Encapsulation, Modularization, Separation of Concerns.

| Moodle | Design option | Assessment | Most relevant reasoning |
|---|---|---|---|
| **1 / A** | UI calls the LLM vendor API directly to reduce latency. | **Not Good** | **Violates Separation of Concerns**: UI presentation is mixed with provider-specific network/API integration. |
| **2 / B** | Store raw prompts, completions and user IDs indefinitely, with no retention policy. | **Not Good** | **Violates Information Hiding & Encapsulation**: user-sensitive and internal data are unnecessarily exposed/persisted; data governance is missing. |
| **3 / C** | Use free-form JSON from the LLM, then use another LLM to parse it into the internal data model. | **Not Good** | **Violates Information Hiding & Encapsulation** in the submitted course answer: unpredictable vendor/model output leaks into core logic instead of being hidden behind a validated contract. |
| **4 / D** | Strict JSON schema, validate, retry with self-repair prompt, then safe heuristic fallback. | **Good** | Clear contract, validation and controlled recovery for probabilistic outputs. |
| **5 / E** | `LLMGateway` with stable interface hiding prompts, tokens and retries. | **Good** | Direct application of **Information Hiding & Encapsulation**, **Abstraction** and modular design. |
| **6 / F** | Gateway validates inputs, rate-limits, provides fallbacks, and emits accuracy/latency telemetry. | **Good** | Protection at boundaries, operational monitoring and clear component responsibilities. |

### Concise model answers (one sentence each)

**A — Not Good; Separation of Concerns:** *The UI mixes presentation logic with vendor-specific LLM integration, making it harder to test, maintain, and replace the provider independently.*

**B — Not Good; Information Hiding & Encapsulation:** *Persisting raw prompts and completions with user IDs and no retention policy exposes sensitive implementation and user data instead of controlling access to it.*

**C — Not Good; Information Hiding & Encapsulation:** *Free-form LLM output is allowed to influence internal data structures without a stable, validated boundary, exposing the core editor to unpredictable provider-specific behavior.*

**D — Good:** *A validated JSON schema defines an explicit contract, while bounded repair attempts and a safe fallback improve reliability and keep bad output away from the editor.*

**E — Good:** *The LLMGateway exposes a stable interface while hiding vendor-specific prompts, authentication tokens, retry logic, and integration details.*

**F — Good:** *Validation, rate limits, safe fallbacks, and accuracy/latency telemetry put defensive and operational responsibilities in the gateway rather than scattering them through the UI.*

**Example of a better design:**

```text
Document Editor UI
       |
       v
Rewrite / Summarize Service
       |
       v
LLMGateway ───> Cloud LLM Provider
   |               (untrusted output)
   +--> JSON schema validation
   +--> bounded retry / self-repair
   +--> safe fallback
   +--> rate limiting + telemetry
       |
       v
Validated application result
```

**Course link:** Lecture 1 slide 17 (AI design realities) and Lecture 2 slides 2, 4, 6–8 (abstraction, modularity, information hiding, SoC).

## Worksheet Task 2 — Three Levels of Design in a Web Search Engine (Moodle Questions 7–9)

### Moodle Frage 7 — Algorithm Engineering (1–3 sentences, ≤80 words)

**Exam-ready answer:**

> At the algorithm engineering level, a Web search engine focuses on designing efficient algorithms and data structures for specific computational tasks, such as web crawling, building an inverted index, ranking pages by relevance, and processing queries quickly. Alternative algorithms are evaluated using runtime, memory consumption, scalability, and result quality.

**Why:** This level focuses on **algorithms and their measurable performance**, not system-wide deployment architecture.

### Moodle Frage 8 — Detailed Software Design (1–3 sentences, ≤80 words)

**Exam-ready answer:**

> At the detailed software design level, developers define the internal structure and interactions of search-engine components. They design classes, interfaces, methods, and data structures for the crawler, index manager, ranking module, and query processor, including how the modules exchange information and how individual operations can be tested.

**Why:** This level focuses on **concrete modules, classes, interfaces and their collaboration**, not an individual ranking formula or the entire infrastructure.

### Moodle Frage 9 — Software Architecture (1–3 sentences, ≤80 words)

**Exam-ready answer:**

> At the software architecture level, designers define the search engine's overall structure: major components for crawling, indexing, storage, query processing, and ranking, together with their responsibilities and communication. They choose high-level arrangements such as distributed services, deployment boundaries, and interfaces to achieve scalability, maintainability, and reliability.

**Why:** The concern is the **whole system's structure and strategic decisions**.

### Common confusion

| Statement | Correct level |
|---|---|
| Select a fast data structure to map terms to postings lists. | Algorithm engineering |
| Specify the interface between `QueryProcessor` and `IndexManager`. | Detailed software design |
| Determine whether indexing and querying run in separate services and servers. | Software architecture |

## Worksheet Task 3 — Reviewing Software Design Principles (Moodle Questions 10–20)

The worksheet examines five situations **a–e** and asks for a brief general explanation (**f**). For each statement, choose only the principles genuinely supported or violated.

### 3a — `Employee` with private state and getters/setters (Moodle 10–11)

**Scenario:** `Employee` stores employee name, email, ID and address in private fields and exposes controlled methods for those fields and for accessing/changing department and manager.

**Correct selections:**

- **Supports Abstraction.** The `Employee` class represents the essential concept of an employee through relevant properties and operations, hiding irrelevant implementation details.
- **Supports Information Hiding & Encapsulation.** Private fields restrict direct manipulation of employee state; clients use public methods instead.

**Ready-to-submit concise wording:**

> *Supports abstraction because Employee models relevant employee information and operations as a dedicated class.*
>
> *Supports information hiding and encapsulation because employee data is private and is accessed or modified through the class's methods.*

**Caveat:** Having a setter for every field is not *always* the best design; the worksheet merely asks which principles this modeling approach supports.

### 3b — Refining UML Activity Diagrams into Lower-Level Diagrams and Pseudocode (Moodle 12–13)

**Scenario:** An architecture-level UML activity diagram is refined into detailed activity diagrams; some activities are further refined with pseudocode.

**Correct selections:**

- **Supports Abstraction:** each diagram keeps details appropriate for its design level.
- **Supports Modularization:** complex behavior is decomposed into smaller understandable activities.
- **Supports Separation of Concerns:** different design levels and aspects are represented separately rather than combined in one view.

**Ready-to-submit explanation (about 40 words):**

> *Abstraction: each refinement presents the details relevant to its level. Modularization: complex behavior is decomposed into smaller activities that can be refined separately. Separation of Concerns: architectural, detailed and implementation-level decisions are presented in distinct views.*

### 3c — UML Components and Implementing Classes in a Single Diagram (Moodle 14–15)

**Scenario:** The design combines a component model with the classes implementing each component **in one diagram**, while components communicate via well-defined interfaces.

**Selections that received full marks in your screenshots:**

| Principle | Judgment | Reason |
|---|---|---|
| **Abstraction** | **Violates** | High-level architecture and low-level implementation are mixed in one diagram. |
| **Information Hiding & Encapsulation** | **Supports** | Component communication occurs via defined interfaces, concealing internals. |
| **Modularization** | **Supports** | The system is decomposed into components with explicit boundaries and responsibilities. |
| **Separation of Concerns** | **Violates** | Architectural structure and implementation detail are presented together instead of separately. |

**Ready-to-submit explanation:**

> *The combined diagram violates abstraction and separation of concerns by mixing architecture and implementation levels. It supports modularization through distinct components and information hiding through well-defined interfaces that conceal implementation details.*

**Exam lesson:** A design option may **support some principles and violate others at the same time**.

### 3d — `is-a` Hierarchies with UML Generalization (Moodle 16–17)

**Correct selections:**

- **Supports Abstraction:** a general superclass represents shared concepts, and more specific subclasses refine them.
- **Supports Separation of Concerns:** shared/general responsibilities can be expressed separately from specialized responsibilities.

**Ready-to-submit explanation:**

> *Generalization supports abstraction by placing common features in a general class and specific details in specialized subclasses. It can support separation of concerns by distinguishing common responsibilities from specialized behavior.*

**Nuance:** Deep inheritance is not automatically desirable. Use this principle when an authentic `is-a` relationship exists.

### 3e — Two Classes with Direct Access to Each Other's Public Internals (Moodle 18–19)

**Scenario:** Classes `A` and `B` are tightly linked and use each other's public state and almost all public methods; the author claims a performance gain.

**Correct selections:**

- **Violates Information Hiding & Encapsulation:** public mutable implementation details are exposed, allowing clients to depend on internals.
- **Violates Separation of Concerns:** each class relies on the other's implementation, making independent responsibilities and changes difficult.

**Ready-to-submit explanation:**

> *Information hiding and encapsulation are violated because both classes directly expose and manipulate internal state rather than using stable interfaces. Separation of concerns is violated because the classes depend heavily on one another's implementation and are difficult to modify independently.*

**Exam trap:** **Better performance does not automatically justify poor design**; real performance requirements and measured trade-offs must be evaluated explicitly.

### 3f — How Design Principles Guide Decisions (Moodle Frage 20; 1–3 sentences, ≤70 words)

**Exam-ready answer:**

> *Software design principles help developers evaluate designs and identify problems such as high coupling, weak encapsulation, or mixed responsibilities. However, they are guidelines rather than absolute rules, and their application depends on context, so simplicity, performance, implementation effort, and maintainability must sometimes be balanced against one another.*

## Worksheet Task 4 — Measuring Class Cohesion: LCOM4 (Moodle Questions 21–22)

**Definition repeated from the worksheet:** Methods are linked when they access the same class-level variable or one method calls another. **LCOM4 is the number of connected method groups.** For this particular measurement, ignore class constructors, as the worksheet's cited metric source recommends.

### 4a — Versions `V1` and `V2` (Moodle Frage 21)

```java
public class V1 {
    int x, y;
    void a() { b(); }
    int b() { return this.x; }
    int c() { return this.x + this.y; }
    int d() { return e(this.y); }
    int e(int number) { return number * 2; }
}

public class V2 {
    int x, y;
    void a() { b(); }
    int b() { return this.x; }
    int c() { return this.y; }
    int d() { return e(this.y); }
    int e(int number) { return number * 2; }
}
```

**`V1`:**

- `a` calls `b` → `a–b` connection.
- `b` accesses `x` and `c` accesses `x` → `b–c` connection.
- `c` also accesses `y`; `d` accesses `y` → `c–d` connection.
- `d` calls `e` → `d–e` connection.
- All five methods therefore belong to **one connected component**.

**Result: `LCOM4(V1) = 1` — more cohesive.**

```text
V1: a ─ b ─ c ─ d ─ e
    One connected group
```

**`V2`:**

- `a` calls `b`, and `b` accesses `x` → group `{a,b}`.
- `c` accesses `y` and `d` accesses `y`, while `d` calls `e` → group `{c,d,e}`.
- There is **no method accessing both x and y**, so the two groups remain disconnected.

**Result: `LCOM4(V2) = 2` — less cohesive.**

```text
V2: a ─ b       c ─ d ─ e
      Group 1       Group 2
```

**Short answer:** *V1 has LCOM4 = 1 because all methods form one connected group through method calls and shared attributes. V2 has LCOM4 = 2 because it consists of two disconnected groups, `{a,b}` and `{c,d,e}`; therefore V1 is more cohesive.*

### 4b — Driver with `car` and `brain` (Moodle Frage 22)

**Methods:** `stop()`, `drive()` and `goTo()` access only `car`; `getAngry()` accesses only `brain`; `drinkCoffee()` accesses **no field** and does not call another listed method.

```text
Group 1: stop ─ drive ─ goTo    (field: car)
Group 2: getAngry              (field: brain)
Group 3: drinkCoffee           (isolated method)
```

**Answer: `LCOM4(Driver) = 3`.** The three disconnected groups indicate weak cohesion under the worksheet's definition.

## Worksheet Task 5 — Measuring Class Coupling: CBO (Moodle Questions 23–26)

**Task:** Class `A` aggregates `B`; `B` aggregates `C`; `C` associates `D`; and `A` also uses `C`.

```text
A ──── B
 \    /
  \  /
    C ─── D
```

*Edges: `A–B`, `A–C`, `B–C`, `C–D`.*

| Moodle | Class | Distinct connected other classes | **CBO** |
|---|---|---|---|
| 23 | **A** | B, C | **2** |
| 24 | **B** | A, C | **2** |
| 25 | **C** | A, B, D | **3** |
| 26 | **D** | C | **1** |

All four numbers match the full-credit answers shown in your worksheet screenshots.

**Remember:** Aggregations and associations count as dependencies in the task's CBO calculation; one class is counted **at most once** per class being evaluated.

## Worksheet Task 6 — Library Management System (Moodle Questions 27–33)

The worksheet provides three Java classes: `LibraryManagementSystem`, `Book`, and `User`.

### The essential code (simplified, preserving the relevant dependencies)

```java
class LibraryManagementSystem {
    private List<Book> books;
    private List<User> users;

    void addBook(Book book) { books.add(book); }
    void removeBook(Book book) { books.remove(book); }
    void addUser(User user) { users.add(user); }
    void removeUser(User user) { users.remove(user); }

    void borrowBook(User user, Book book) {
        if (users.contains(user) && books.contains(book)) {
            if (!book.isBorrowed()) {
                user.borrowBook(book);
                book.setBorrowed(true);
            }
        }
    }

    void returnBook(User user, Book book) {
        if (users.contains(user) && books.contains(book)) {
            if (user.hasBorrowedBook(book)) {
                user.returnBook(book);
                book.setBorrowed(false);
            }
        }
    }

    List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books)
            if (!book.isBorrowed()) available.add(book);
        return available;
    }
}

class Book {
    private String title, author;
    private boolean isBorrowed;

    String getTitle() { return title; }
    String getAuthor() { return author; }
    boolean isBorrowed() { return isBorrowed; }
    void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }
}

class User {
    private String name;
    private List<Book> borrowedBooks;

    String getName() { return name; }
    List<Book> getBorrowedBooks() { return borrowedBooks; }
    void borrowBook(Book book) { borrowedBooks.add(book); }
    void returnBook(Book book) { borrowedBooks.remove(book); }
    boolean hasBorrowedBook(Book book) { return borrowedBooks.contains(book); }
}
```

**Note:** The original worksheet also contains constructors and package/import declarations. They are omitted here to make the coupling and method-group analysis easier to inspect; use the full worksheet for the original code.

### 6a — Principles: Corrected Choices (Moodle Frage 27) [CORRECTION]

Your submitted screenshot shows **0.01333 / 0.04000**, after selecting statements **1, 3, 4, 5, 6, 7, 8**. Statement **2** was unchecked. The **most defensible correction** is to **uncheck 6 and 7**.

| № | Exact claim (abbreviated) | Recommended answer | Explanation |
|---|---|---|---|
| **1** | *The program demonstrates abstraction by focusing on essential features.* | **True** | `Book`, `User` and the management class represent domain concepts rather than hardware or database-server details. |
| **2** | *The program incorporates hierarchy through inheritance relationships.* | **False** | There are **no `extends` / `implements` hierarchies** in the code. |
| **3** | *The program exhibits modularity by decomposing the system into classes.* | **True** | Responsibilities are distributed among book, user and library management modules. |
| **4** | *There is scope for improving module decomposition as the system grows.* | **True** | The management class could later be split into catalog, user and loan components; Java packages can organize larger modules. |
| **5** | *The program follows information hiding and encapsulation by using private fields and public methods.* | **True (course-level interpretation)** | State is not directly declared public; access primarily goes through methods. See caveat below. |
| **6** | *The classes demonstrate high cohesion.* | **False as a blanket claim** | `Book` and `User` consist of multiple disconnected method groups under LCOM4. A domain data class may still be acceptable. |
| **7** | *Adding interfaces for `Book` and `User` would significantly improve information hiding and coupling because interactions would occur through interfaces instead of methods.* | **False** | A Java interface still exposes **methods**, and adding interfaces does not *automatically* reduce coupling or improve hiding. |
| **8** | *The program separates concerns across classes.* | **True** | The model distinguishes user, book and management responsibilities. |

**Recommended checkboxes for Frage 27: `1, 3, 4, 5, 8`.**

**Important grading qualification:** The course materials do not provide the hidden Moodle answer key for this particular question. The recommended answers follow the definitions and the code; they are **not a verified 100%-scoring Moodle combination**. A strict review can also criticize statement 5: `User.getBorrowedBooks()` exposes a mutable internal `List` to callers even though the field is private.

#### Why checkboxes 6 and 7 are weak

**6 — High cohesion?** The worksheet explicitly defines LCOM4; `Book` has **three** method groups and `User` has **two** (details below). Calling *every class* highly cohesive cannot be justified by the metric.

**7 — Interfaces always improve coupling?** Imagine `interface BookView { String getTitle(); }`. Using that interface can sometimes separate a client from `Book`, but creating interfaces only for the sake of it adds abstraction and does not by itself improve a particular system. The claim also misleadingly contrasts **interfaces** with **methods** — interface contracts consist of methods.

### 6b — CBO for the Three Classes (Moodle Fragen 28–30)

```text
         LibraryManagementSystem
                   /  \
                  /    \
                Book   User
                  \    /
                   \  /
                (Book–User link)
```

Connections:

- `LibraryManagementSystem ↔ Book` via `books`, `addBook`, `removeBook`, `borrowBook`, `returnBook`, `getAvailableBooks`.
- `LibraryManagementSystem ↔ User` via `users`, `addUser`, `removeUser`, `borrowBook`, `returnBook`.
- `User ↔ Book` via `List<Book> borrowedBooks` and `borrowBook(Book)` / `returnBook(Book)`.

| Moodle | Class | Neighbors | **CBO** |
|---|---|---|---|
| **28** | `LibraryManagementSystem` | `Book`, `User` | **2** |
| **29** | `User` | `Book`, `LibraryManagementSystem` | **2** |
| **30** | `Book` | `User`, `LibraryManagementSystem` | **2** |

**These three answers already received full marks** in the uploaded screenshot.

### 6c — LCOM4 for the Three Classes (Moodle Fragen 31–33) [CORRECTION]

**Rule:** Only count connections caused by **shared instance fields** or **inter-method calls**; the constructors are omitted as in the cited LCOM4 calculation convention.

#### Frage 31 — `LibraryManagementSystem`: **LCOM4 = 1** (already correct)

Methods include `addBook`, `removeBook`, `addUser`, `removeUser`, `borrowBook`, `returnBook`, `getAvailableBooks`.

- Book operations share `books`.
- User operations share `users`.
- `borrowBook` and `returnBook` access **both** `books` and `users`, bridging the two groups.

**Result: one connected group → LCOM4 = 1.** This is the full-credit value in your screenshot.

#### Frage 32 — `User`: **LCOM4 = 2**, not 3

| Method | Instance field accessed | Group |
|---|---|---|
| `getName()` | `name` | **1** |
| `getBorrowedBooks()` | `borrowedBooks` | **2** |
| `borrowBook(Book)` | `borrowedBooks` | **2** |
| `returnBook(Book)` | `borrowedBooks` | **2** |
| `hasBorrowedBook(Book)` | `borrowedBooks` | **2** |

```text
Group 1: getName()
Group 2: getBorrowedBooks() ─ borrowBook() ─ returnBook() ─ hasBorrowedBook()
```

**Answer: `2`.** The other four methods are connected through the same list, so they do **not** create four independent groups. Your submitted **3** received zero marks.

#### Frage 33 — `Book`: **LCOM4 = 3**, not 2

| Method | Instance field accessed | Group |
|---|---|---|
| `getTitle()` | `title` | **1** |
| `getAuthor()` | `author` | **2** |
| `isBorrowed()` | `isBorrowed` | **3** |
| `setBorrowed(boolean)` | `isBorrowed` | **3** |

```text
Group 1: getTitle()
Group 2: getAuthor()
Group 3: isBorrowed() ─ setBorrowed()
```

**Answer: `3`.** `getTitle()` and `getAuthor()` do not access the same field and do not call one another. Your submitted **2** received zero marks.

**Why not count the constructor?** The original `Book` constructor initializes `title`, `author`, and `isBorrowed`; counting it as a regular method would join all three groups artificially. The worksheet cites a metric reference that excludes constructors from LCOM4 for exactly this reason.

**Important domain caveat:** The lecture's **high cohesion** principle and the **LCOM4 numeric test** are related but not identical. A simple data-holding class may legitimately contain separately accessed fields, and a refactoring that splits `Book` into a `TitleClass`, `AuthorClass` and `BorrowStatusClass` may be absurd. A high LCOM4 is a **review prompt**, not an unconditional command.

### All Worksheet Answers at a Glance

| Worksheet task | Moodle questions | Answer summary |
|---|---|---|
| Task 1: LLM editor | **1–6** | A/B/C: Not Good; D/E/F: Good. |
| Task 2: Three design levels | **7–9** | Algorithms and data structures; class/module details; system architecture. |
| Task 3a: Employee | **10–11** | Supports Abstraction; supports Information Hiding & Encapsulation. |
| Task 3b: Activity refinement | **12–13** | Supports Abstraction, Modularization, Separation of Concerns. |
| Task 3c: Mixed architecture+classes | **14–15** | Violates Abstraction; supports Information Hiding and Modularization; violates Separation of Concerns. |
| Task 3d: `is-a` hierarchy | **16–17** | Supports Abstraction and Separation of Concerns. |
| Task 3e: Tightly linked classes | **18–19** | Violates Information Hiding and Separation of Concerns. |
| Task 3f: General principles | **20** | Guidelines plus context-dependent trade-offs. |
| Task 4a: LCOM V1/V2 | **21** | **1 / 2**; V1 more cohesive. |
| Task 4b: Driver | **22** | **LCOM4 = 3**. |
| Task 5: Class CBO | **23–26** | A=2, B=2, C=3, D=1. |
| Task 6a: Library design principles | **27** | **Recommended: 1, 3, 4, 5, 8**; grading caveat above. |
| Task 6b: Library CBO | **28–30** | Library=2, User=2, Book=2. |
| Task 6c: Library LCOM4 | **31–33** | Library=1, User=**2**, Book=**3**. |

---
# Part III — Complete Self-Evaluation Quiz (Questions 1–5)

**Source:** The five uploaded self-evaluation quiz screenshots. They show **1.00/1.00** for each question, so these selections are confirmed against the course's grading for this attempt.

## Self-Evaluation Frage 1 — The Nature of Software Design

**Correct selections: b, c, d, e. False: a, f.**

| Option | True / False | Why? |
|---|---|---|
| **a.** Design techniques should produce **deterministic** results; teams must not make vastly different designs. | **False** | Design is a contextual, creative and heuristic activity with valid alternatives; unique output is not guaranteed. |
| **b.** Designers must **weigh competing design characteristics and strike a balance**. | **True** | Real design involves trade-offs among maintainability, simplicity, performance, safety, and other requirements. |
| **c.** Design is **sloppy** because exploration involves wrong turns; finding mistakes before implementation is cheaper. | **True** | Design allows learning and correction before costly implementation rework. |
| **d.** Rittel and Webber's **wicked problem** is difficult to define fully before attempting solutions; software design has this character. | **True** | Requirements and solutions may clarify each other through iterative exploration. |
| **e.** Design is **sloppy** because it is difficult to know when the design is **good enough**. | **True** | There may be no universal objective criterion for optimal stopping. |
| **f.** Design must not use heuristics and must rely only on repeatable processes guaranteed to yield predictable results. | **False** | Heuristics and experience are central to software design; no guaranteed universal recipe is promised. |

**Exam answer:** *Design is a wicked, sloppy, heuristic process, so different good solutions are possible. Designers should iterate, evaluate alternatives, and balance competing quality goals rather than expect one deterministic outcome.*

## Self-Evaluation Frage 2 — Design Levels, Agile, Complexity, Simplicity

**Correct selection: d only. False: a, b, c, e, f.**

| Option | True / False | Why? |
|---|---|---|
| **a.** A five-developer, three-year project has too many design levels; only class design is enough except for huge projects. | **False** | A team developing a medium-size system still needs appropriately scoped architecture, subsystems, classes and detailed design. The number of levels is not dictated solely by project size. |
| **b.** Requirements engineering ends, then a discrete design step occurs, then implementation/testing/deployment; every release repeats this strict order. | **False** | The lecture emphasizes **iteration** and feedback between activities, not a mandatory one-way waterfall. |
| **c.** Agile has no explicit design; all design emerges during coding, and design activities imply heavy-weight methods. | **False** | Agile still needs design; the work may be lightweight, evolutionary and continuous. |
| **d.** **Managing complexity is among the most important technical topics** in software development. | **True** | Architecture, abstraction, modularity, and models exist largely to manage complexity. |
| **e.** Because designs have trade-offs, it usually makes sense to take the **first** solution. | **False** | The lecture specifically says **do not settle for the first design**; evaluate alternatives. |
| **f.** A more complex solution is usually better because it can handle future requirements. | **False** | Prefer simple adequate designs; speculative complexity creates maintenance and understanding costs. |

**Exam sentence:** *Managing complexity is central to software design, and design should remain iterative, context-dependent, and as simple as practical.*

## Self-Evaluation Frage 3 — `Customer`, Abstraction and Information Hiding

**Scenario:** A `Customer` class models ID, first/last name, email and address as private fields, with getters and setters, plus methods for accessing/changing orders and bank accounts.

**Correct selections: a, c. False: b, d, e, f.**

| Option | True / False | Explanation |
|---|---|---|
| **a.** Supports **Abstraction** because an abstraction is captured in a dedicated class. | **True** | A customer is represented using the essential information/behaviors relevant to its business purpose. |
| **b.** Supports Abstraction merely **because a dependency** on `Order` and `BankAccount` is established. | **False** | Simply having dependencies does not establish a good abstraction; that is not the reason given by the principle. |
| **c.** Supports **Information Hiding & Encapsulation** because private information/algorithms are behind fields and methods. | **True** | Encapsulated state is accessed through the class's public operations rather than directly. |
| **d.** Violates Modularization because `Customer` is inherently the wrong module. | **False** | `Customer` is a reasonable domain concept and class boundary in this context. |
| **e.** Violates Information Hiding merely because customer methods expose operations involving orders/accounts. | **False** | Public methods can legitimately expose **well-defined behavior** without disclosing implementation details. |
| **f.** Violates Abstraction merely because customer methods provide access to orders/accounts. | **False** | Relationships to orders and accounts can be essential to the domain abstraction. |

**Exam sentence:** *A Customer class with private state and meaningful public operations supports abstraction and encapsulation; merely relating Customer to Order and BankAccount does not by itself violate these principles.*

## Self-Evaluation Frage 4 — `AccountData` and LCOM4

**Code:**

```java
public class AccountData {
    String name;
    String accountID;

    String getAccountID() { return accountID; }
    void setAccountID(String accountID) { this.accountID = accountID; }
    String getName() { return name; }
    void setName(String name) { this.name = name; }
}
```

**LCOM4 calculation:**

```text
Group 1: getAccountID() ─ setAccountID()     [field: accountID]
Group 2: getName()      ─ setName()          [field: name]
```

**Therefore `LCOM4 = 2`.** The class contains two disconnected accessor groups.

**Correct quiz selections: a, b, d. False: c, e, f, g.**

| Option | True / False | Why? |
|---|---|---|
| **a.** There is a lack of cohesion, but the class is a **data class**, so the lack may be acceptable and no change is necessarily needed. | **True** | The metric identifies disconnected accessors, not an automatic domain-design defect. |
| **b.** LCOM4 = 2. | **True** | One component for name; one for account ID. |
| **c.** LCOM4 = 4. | **False** | Getters/setters for the same field are related, so not four isolated methods. |
| **d.** A class with disconnected method components **could** be broken apart. | **True** | Splitting is a possible refactoring when it improves the domain design. |
| **e.** LCOM4 = 1. | **False** | No method links the `name` group to the `accountID` group. |
| **f.** There is no possible action to resolve low cohesion. | **False** | A design can sometimes be decomposed or reorganized. |
| **g.** There is no lack of cohesion. | **False** | Two distinct connected components remain. |

**Key lesson:** The quiz intentionally marks both **(a) no change is necessary for a simple data class** and **(d) splitting the class is possible** as true: **possible** does not mean **always advisable**.

## Self-Evaluation Frage 5 — CBO in a UML Component/Class Diagram

**Diagram classes:** `Process Engine`, `Process Engine Connector`, `Process Integration Adapter`, `Target System Connector`, `Target System`, `Transformation Rule`.

**Graph of distinct class connections (based on the diagram):**

```text
Process Engine
     |
Process Engine Connector
     |
Process Integration Adapter ─── Transformation Rule
     |
Target System Connector
     |
Target System
```

**Correct values, confirmed by the quiz's 1.00/1.00 score:**

| Class | Neighbor classes | **CBO** |
|---|---|---|
| **Process Integration Adapter** | Process Engine Connector, Target System Connector, Transformation Rule | **3** |
| **Target System** | Target System Connector | **1** |
| **Transformation Rule** | Process Integration Adapter | **1** |
| **Process Engine Connector** | Process Engine, Process Integration Adapter | **2** |
| **Process Engine** | Process Engine Connector | **1** |
| **Target System Connector** | Target System, Process Integration Adapter | **2** |

**Calculation example:** The `Process Integration Adapter` is coupled to **three distinct classes**, so CBO=3 even if there are many transformation rules (`1..*`). UML multiplicities represent **number of objects**, not **number of class types**, so they do not increase CBO.

### Self-Evaluation Summary — 5/5

| Quiz Frage | Correct answer(s) |
|---|---|
| **1 — Wicked/sloppy/heuristic design** | **b, c, d, e** |
| **2 — Design levels/complexity** | **d** |
| **3 — Customer principles** | **a, c** |
| **4 — AccountData LCOM4** | **a, b, d**; LCOM4=**2** |
| **5 — Diagram CBO** | Adapter=**3**, Target=**1**, Rules=**1**, Engine Connector=**2**, Engine=**1**, Target Connector=**2** |

---

# Part IV — What to Memorize Before the Exam

## 1. Essential Vocabulary

| Term | Short definition | Memory example |
|---|---|---|
| **Software design** | Planning and problem-solving to structure a software solution. | Plan classes/services before extensive implementation. |
| **Wicked problem** | Problem cannot be completely characterized independently of solution exploration. | Requirements clarify during prototyping. |
| **Sloppy process** | Exploratory activity with trial-and-error. | Multiple candidate designs tried. |
| **Heuristic** | Rule of thumb; useful but not guaranteed. | “Prefer simplicity.” |
| **Trade-off** | Improving one quality may cost another. | Low latency vs. maintainability of direct vendor calls. |
| **Algorithm engineering** | Design/analyze/optimize algorithms and data structures. | Search ranking and inverted index. |
| **Detailed design** | Internal class/module structure and interactions. | `QueryProcessor` interface. |
| **Software architecture** | High-level structure and fundamental system decisions. | Distributed index/search components. |
| **Model** | Abstract representation of a system. | UML class diagram. |
| **Meta-model** | Model describing the form of other models. | UML concepts of Class and Association. |
| **Abstract syntax** | Allowed structures/elements of a modeling language. | What a UML Association can connect. |
| **Concrete syntax** | Graphical or textual form used to represent a model. | UML boxes vs. PlantUML notation. |
| **Semantics** | Meaning of modeled structures. | `is-a` generalization. |
| **Abstraction** | Focus on context-relevant essentials. | Model `Order` without database-server details. |
| **Hierarchy** | Ordered/generalized/refined organization of abstractions. | `Vehicle` → `Car`. |
| **Modularization** | Partition into cohesive, loosely coupled units. | Separate domain/service components. |
| **Information hiding** | Hide change-prone/internal implementation decisions. | Vendor-specific LLM details hidden by gateway. |
| **Encapsulation** | Separate public contract from implementation. | `private` fields, controlled API. |
| **Separation of Concerns** | Keep separate aspects/responsibilities independent. | UI separated from cloud API integration. |
| **Cohesion** | How closely a class's internal elements relate. | High cohesion = one responsibility. |
| **Coupling** | How strongly different classes depend on each other. | Low coupling = fewer change ripple effects. |
| **LCOM4** | Number of connected groups of methods inside a class. | 1 cohesive; 2+ potential concern. |
| **CBO** | Number of distinct other classes coupled to a class. | Count different neighbor classes once. |

## 2. Distinguish the Four Major Principles Quickly

**Abstraction:** What details are relevant at this level?  
**Modularization:** Which components/classes should the software be divided into?  
**Information Hiding & Encapsulation:** Which implementation details must be hidden behind a stable contract?  
**Separation of Concerns:** Which different responsibilities should be handled independently?

**Hierarchy** is the organization of abstractions through `is-a`, part-of and model refinement relations.

### Quick decision guide

- “Architecture diagram also shows every implementation class” → suspect **Abstraction and SoC**.
- “UI calls external vendor's API directly” → suspect **SoC** and weak **encapsulation**.
- “Other modules depend on internal mutable fields” → suspect **Information Hiding & Encapsulation**.
- “One large class implements unrelated concerns” → suspect **Modularization / Cohesion**.
- “`Vehicle` has subclasses `Car` and `Truck`” → **Hierarchy** plus useful **Abstraction**.
- “`Order` owns many `OrderItem`s” → **part-of hierarchy / composition**.
- “Architecture activity is refined into detailed diagram and pseudocode” → **Abstraction, Modularity, SoC** supported when views remain separate.

## 3. LCOM4: Three Rules You Must Not Confuse

1. **Methods in the same class** are connected when they share an **instance field** or **one calls another** (transitively connected groups count as one).
2. **LCOM4 = number of disconnected connected-components**, **NOT** the number of fields or number of methods.
3. In the **cited worksheet metric**, **constructors/destructors are excluded**, while ordinary getters/setters are included.

**Memorize the exact exercise results:**

| Exercise | LCOM4 | Why? |
|---|---|---|
| `V1` | **1** | Method `c` bridges x-related and y-related methods. |
| `V2` | **2** | `a/b` separate from `c/d/e`. |
| `Driver` | **3** | Car-related, brain-related, isolated coffee method. |
| `AccountData` (quiz) | **2** | Account ID pair and name pair. |
| `LibraryManagementSystem` | **1** | Borrow/return methods bridge book and user fields. |
| `User` | **2** | `getName()` separate from borrowed-books operations. |
| `Book` | **3** | Title, author, borrowed-status groups. |

**Question:** Does `LCOM4 = 3` mean `Book` must be split into three classes?  
**Answer:** *No. LCOM4 signals possible weak cohesion, but a simple data class can be a sensible single abstraction even with disconnected getters.*

## 4. CBO: Three Rules You Must Not Confuse

1. Count **distinct other classes**, not occurrences of dependencies or number of objects.
2. Include both directions of coupling when identifying class neighbors.
3. For the worksheet exercises, associations and aggregations contribute to the coupling graph.

**Memorize the exact results:**

| Exercise | Values |
|---|---|
| A–B, B–C, A–C, C–D | **A=2; B=2; C=3; D=1** |
| Library/Book/User | **2; 2; 2** |
| Process/Adapter diagram | **Adapter=3; Process connector=2; Target connector=2; Process=1; Target=1; Transformation Rule=1** |

**Question:** If one `LibraryManagementSystem` method calls **five different methods** of `Book`, does that count as five CBO?  
**Answer:** *No. That is one other class, `Book`, counted once in the class's CBO set.*

## 5. Frequent Multiple-Choice Traps

| Trap | Why it is wrong / how to reason |
|---|---|
| “Design is deterministic.” | Design is heuristic/iterative, often with multiple valid solutions. |
| “Agile means no design.” | Agile still needs design, often continuous and lightweight. |
| “The first design is usually sufficient.” | Compare alternatives; prototype and iterate. |
| “A more complex design is safer for future requirements.” | Unnecessary complexity can make evolution harder. |
| “Any three classes form a class hierarchy.” | Hierarchy requires an actual generalization, part-of or refinement relation. |
| “Private fields guarantee perfect information hiding.” | Public methods can still expose mutable internals. |
| “Using an interface guarantees lower coupling.” | It may help, but does not automatically make a poor design good. |
| “High LCOM4 means high cohesion.” | **Opposite**: LCOM4=1 is one cohesive component; larger means more disconnected groups. |
| “LCOM4 equals the number of fields.” | Shared field access and method calls determine connected components, not raw field count. |
| “Count a constructor for LCOM4.” | The specific worksheet's source excludes constructors to avoid fake cohesion. |
| “An LCOM4 of 2 always forces refactoring.” | Context and type of class (e.g., pure data holder) matter. |
| “CBO equals the number of calls/arrows.” | CBO is number of **distinct classes** coupled. |
| “Improved performance means principles cannot be violated.” | Performance is one trade-off; hiding and separation may still be weak. |
| “One diagram should show every level of detail for traceability.” | Mixing architecture and implementation can harm abstraction and SoC. |
| “AI eliminates the need for architecture.” | Boundary contracts, design intent, validation, ownership, and trade-offs remain. |

## 6. Practice Checks (Try Before Reading the Answer)

**1.** `class A { int x,y; void foo(){print(x);} void bar(){print(y);} }` → What is LCOM4?  
**Answer:** **2**, because the two methods access different fields and do not call each other.

**2.** `class A { int x,y; void foo(){print(x+y);} void bar(){print(y);} }` → What is LCOM4?  
**Answer:** **1**, because both methods access `y`.

**3.** A class calls 20 methods of `B` and references one field of `C`. How many distinct outgoing CBO neighbors does it have?  
**Answer:** **2** (`B`, `C`).

**4.** A developer wants to avoid changing the UI when switching from one cloud LLM to another. Which principles help?  
**Answer:** **Information Hiding & Encapsulation** (hide provider details), **Modularization** (gateway component), and **Separation of Concerns** (UI separate from integration).

**5.** A design shows an architectural component and every private implementation class in the same huge diagram. What's wrong?  
**Answer:** It may violate **Abstraction** and **Separation of Concerns** by mixing different levels/views of detail.

**6.** Is `Car extends Vehicle` a whole/part hierarchy?  
**Answer:** **No.** It is an **`is-a`/generalization** hierarchy.

**7.** Does defining a `JSON` schema for AI output remove all AI-related risks?  
**Answer:** **No.** It provides a structural contract, but semantic correctness, safety and reliability still need validation, monitoring and fallbacks.

## 7. Concise Exam-Ready Answer Bank

**What is software design?**  
*Software design is an iterative, problem-solving and planning process that structures a solution according to its requirements and guides its implementation and evolution.*

**Why is design wicked/sloppy/heuristic?**  
*Design problems may only become clear while exploring solutions, and many valid alternatives are possible; therefore, trial and error, heuristics, reviews and iterations are necessary.*

**What is abstraction?**  
*Abstraction focuses on the essential features of a system element for a particular purpose while omitting details irrelevant at that level.*

**What is modularization?**  
*Modularization decomposes a system into cohesive, loosely coupled modules with clear interfaces in order to reduce overall complexity.*

**What is encapsulation?**  
*Encapsulation separates an abstraction's public contract from its implementation so that other modules can interact without depending on internal details.*

**What is information hiding?**  
*Information hiding means concealing internal or change-prone design decisions behind a module's stable interface.*

**What is separation of concerns?**  
*Separation of concerns means treating different aspects and responsibilities of a software system independently rather than mixing them.*

**What is hierarchy?**  
*Hierarchy arranges abstractions by generalization, whole–part organization or systematic refinement across levels of detail.*

**Explain high cohesion and low coupling.**  
*High cohesion means a module's internal operations are closely related; low coupling means modules have few dependencies on one another's internal structure.*

**What is LCOM4?**  
*LCOM4 counts the connected groups of methods in a class, where methods are connected by shared class-level attributes or direct calls; a value of one indicates one cohesive component.*

**What is CBO?**  
*CBO counts the distinct other classes connected to a class through relevant incoming or outgoing dependencies, with each other class counted only once.*

## 8. Final 60-Second Revision

**Software design** = plan and solve problems, consider requirements, iterate, collaborate, prefer simplicity.  
**Nature of design** = wicked + sloppy + heuristic, not deterministic.  
**Levels** = algorithms → detailed classes/components → overall architecture.  
**Model** = abstract representation; **meta-model** = structure/rules of a model; **UML** = abstract/concrete syntax plus semantics.  
**Abstraction** = essentials at the correct level.  
**Hierarchy** = `is-a`, part-of, and refinement.  
**Modularity** = cohesive, loosely coupled parts.  
**Information hiding & encapsulation** = hide internals behind explicit interfaces.  
**SoC** = separate different concerns/views/responsibilities.  
**Cohesion:** higher is better, but **LCOM4 higher is worse**.  
**Coupling:** lower is generally better, and **CBO counts distinct class neighbors**.  
**Worksheet corrections:** **Frage 27 → recommend 1,3,4,5,8; Frage 32 → 2; Frage 33 → 3**.  
**AI design:** use a stable gateway, strict contracts, validation, safe fallbacks, and engineering review.

---

## Sources, Accuracy, and Scope Notes

1. **Primary course slides:** `software_design1.pdf` (20 slides) and `software_design2.pdf` (11 slides), both extracted from your `04 Software Design-20261019(4).zip` upload. The headings in Part I identify relevant slide numbers.
2. **Primary worksheet:** `SW design worksheet(1).pdf`, pages **1–9**, containing all **six tasks**, including the LCOM4 and CBO definitions and the complete library code.
3. **Self-evaluation evidence:** Your five self-evaluation screenshots show full marks and support Part III's selection keys. **Your worksheet screenshots** support correct answers for Moodle Fragen 1–26 and 28–31, while Fragen 27, 32 and 33 are explicitly corrected and discussed.
4. **LCOM4 constructor rule:** https://www.aivosto.com/project/help/pm-oo-cohesion.html — cited in the worksheet; says constructors and destructors are omitted from LCOM4, and warns about interpreting high LCOM4 in data-only classes.
5. **Worksheet Frage 27 grading caveat:** Your screenshot shows partial credit but does **not** show Moodle's hidden correct answer key. The proposed corrected checkbox set is a code-based, course-principle interpretation; it cannot be guaranteed as the teacher's exact grading key without another graded attempt or official solution.
6. **Illustrative snippets:** Simplified Java code, ASCII relationship drawings and the example PlantUML are pedagogical rewrites intended to explain the actual source material. They are not literal replacements for the source's original code and diagrams.

**End of Chapter 4 — Software Design complete summary.**
