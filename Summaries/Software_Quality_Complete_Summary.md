# Software Quality — Complete Lecture Summary, Worksheet & Self-Evaluation Quiz

**Materials used:** `01_software_quality.pdf` and `02_software_quality_techniques.pdf` (from the supplied ZIP), `SW Quality worksheet.pdf`, your completed worksheet screenshots, and your **01 Software Quality — Self Evaluation Quiz** (5/5 = 100%).  
**Purpose:** One study document for the exam. The core text is in **English**, matching the lecture terminology.  
**Notation:** **True** means valid according to the course quiz; **False** means not valid according to the course quiz.

---

# Part I — Lecture Summary

## 1. What is Software Quality?

The lecture divides software quality into **external** and **internal quality characteristics**.

- **External quality:** Characteristics experienced or noticed by **users** of the software product.
- **Internal quality:** Characteristics concerning the internal structure and development of the product, which users usually cannot inspect directly.
- **Users** mainly care about **external** quality; **programmers** care about **both** external and internal quality.
- **Internal and external quality are interconnected:** poor maintainability can make defects hard to fix, weakening correctness and reliability; poor flexibility can make it difficult to satisfy new user needs, affecting usability.

**Remember:** External = user perspective; Internal = programmer perspective. This is a distinction of *primary visibility*, not a claim that internal quality cannot influence users.

## 2. External Software Quality Characteristics (8)

| Characteristic | Definition from lecture (paraphrased) | Example |
|---|---|---|
| **Correctness** | Degree to which the specification, design, and implementation are free from faults. | Program follows its intended specification. |
| **Usability** | Ease with which users learn and use the system. | Easy-to-understand interface. |
| **Efficiency** | Minimal use of system resources, especially memory and execution time. | Low memory usage and fast execution. |
| **Reliability** | Ability to perform required functions under stated conditions whenever needed; long mean time between failures. | Service consistently works in its expected environment. |
| **Integrity** | Prevention of unauthorized or improper access to programs and data. | Access permissions restrict unauthorized changes. |
| **Adaptability** | Ability to use a system in other applications/environments **without modifying it**. | One application runs with an existing alternative data provider. |
| **Accuracy** | Degree to which quantitative outputs are free from error; how well the system performs its intended job. | Numerical result has very small error. |
| **Robustness** | Ability to continue functioning under invalid inputs or stressful/unanticipated conditions. | Missing input file produces a controlled error message. |

**Important comparisons:**

- **Correctness ≠ Accuracy.** Correctness concerns faults and whether the intended specification has been implemented; accuracy especially concerns the quantitative precision of results.
- **Reliability ≠ Robustness.** Reliability concerns dependable operation under *stated* conditions; robustness concerns unexpected inputs and difficult conditions.
- **Adaptability ≠ Flexibility.** Adaptability = **without modification**; flexibility = **can be modified** for other uses.

## 3. Internal Software Quality Characteristics (7)

| Characteristic | Definition from lecture (paraphrased) | Example |
|---|---|---|
| **Maintainability** | Ease of modifying software to correct defects, add/change capabilities, or improve performance. | Simple bug fix. |
| **Flexibility** | Extent to which a system **can be modified** for other uses or environments. | Add an alternative data-source implementation. |
| **Portability** | Ease of modifying software so it operates in a different environment. | Adapt code to another operating system. |
| **Reusability** | Extent/ease of using parts of one system in other systems. | Reuse a library or class. |
| **Readability** | Ease of reading and understanding source code, particularly individual statements. | Clear variable names and code layout. |
| **Testability** | Ease of unit-testing/system-testing a system and checking its requirements. | Component has isolated, testable behavior. |
| **Understandability** | Ease of understanding the system's overall organization and detailed behavior. | Clear module relationships and architecture. |

**Readability vs. Understandability:** Readability focuses on how easily you can read source-code statements; understandability also includes the coherence and organization of the complete system.

## 4. Relationships and Trade-offs Between Quality Characteristics

Quality characteristics can help or hinder one another. The self-evaluation quiz emphasizes **trade-offs** when attempting to maximize different characteristics.

| Relation | Course/worksheet conclusion |
|---|---|
| **Reliability → Correctness** | **Helps achieve:** fewer failures support correct outputs and expected behavior. |
| **Reliability → Robustness** | **Helps achieve:** a reliability-focused system tends to cope better with unexpected situations. |
| **Efficiency → Reliability** | **Can hinder:** aggressive caching, compression, and concurrency can increase complexity and defects. |
| **Efficiency → Usability** | **Does not directly affect** in the worksheet's simplified classification: efficiency emphasizes resource utilization, usability emphasizes ease of use and learning. |
| **Accuracy ↔ Correctness** | The quiz treats improving one as potentially helping the other, while still keeping them as separate characteristics. |
| **Adaptability → Robustness** | **Can help:** working in different environments can make the software better prepared for unfamiliar circumstances. |
| **Maintainability → Correctness/Reliability** | Better internal maintainability makes it easier to remove defects, improving external quality. |
| **Flexibility → Usability** | Flexible systems are easier to adapt to new user requirements. |
| **Least-privilege access → Integrity** | **Helps achieve:** prevents unauthorized or improper actions, including tool misuse and prompt injection. |

**Exam caution:** “Efficiency does not affect usability” and “correctness and robustness conflict” are part of the **course questions' simplified framing**. They should not be generalized into absolute claims about all real-world systems.

## 5. When Should Quality Assurance Be Done?

**Defects can enter software at every stage.** Therefore, quality assurance (QA) should:

1. Be **planned from the beginning** of the project.
2. Remain part of normal technical activities **throughout development**.
3. **Verify product quality** at the end of development.

QA must not be treated as something done only after implementation. Early quality work can identify mistakes in requirements and architecture before they lead to large amounts of rework.

## 6. The General Principle of Software Quality

> **Improving software quality reduces development costs.**

**Reason:** Higher quality reduces time wasted on **rework**, including debugging, rewriting code, and correcting requirements/design mistakes.

- Improving requirements and architecture can prevent many expensive later corrections.
- Quality work may require more effort **initially** but may reduce **total** project effort.
- The worksheet gives an industry-average traditional productivity of **10–50 lines of delivered code per person per day**, including requirements, design, testing, coordination, administration, debugging, and other non-coding work.
- This figure does **not** mean programmers physically type only 10–50 lines per day. It measures the amount of *delivered* code relative to all development effort.

**Exam formula:** Better quality → fewer defects and misunderstandings → less debugging/rework → lower total development cost and often a shorter schedule.

## 7. Techniques for Improving Software Quality (Second Lecture)

| Technique | Main idea |
|---|---|
| **Explicit quality objectives** | Set explicit goals for external and internal characteristics; otherwise developers may optimize the wrong qualities. |
| **Explicit quality-assurance activity** | Plan and visibly prioritize QA instead of treating quality as a secondary goal or rewarding quick-and-dirty code. |
| **Testing strategy** | Plan execution tests together with product requirements, architecture, and design; testing assesses reliability but **testing alone is insufficient**. |
| **Software engineering guidelines** | Establish technical rules for problem definition, requirements, architecture, construction, and system testing. |
| **Informal technical reviews** | Developers review designs/code themselves, do desk-checking, or walk through code with a few colleagues. |
| **Formal technical reviews / quality gates** | Use inspections, peer/customer reviews, or audits to decide if deliverables are **good enough for the next stage**. |
| **External audit** | An independent team from outside the organization assesses product or project quality and reports to the commissioning party (typically management). |

**Quality gate examples:** requirements → architecture; architecture → construction; construction → system testing. A quality gate **does not mean** the earlier phase must be 100% complete or permanently frozen.

**Why combine techniques?** Different techniques detect different types of defects; testing alone carries too much of the QA burden.

## 8. Software Quality and AI (Both Lectures)

### AI systems used at runtime

- AI components are often **probabilistic/nondeterministic**; their behavior can vary between runs.
- Evaluate performance **statistically** (accuracy/error/safety rates) and **monitor continuously**, rather than relying on one successful run.
- Test typical and edge cases, validate inputs and outputs, test safe behavior, and check misuse such as **prompt injection** and **data leakage**.
- Record and version **model, data, prompt, and configuration**; re-test after changes because model upgrades may silently alter behavior (**drift**).
- **Pinning model configurations** is an internal practice that protects external **reliability and usability** by improving consistency between runs.
- Apply **least-privilege** access to tools to help protect **integrity**.

### Generative AI used during software development

- Developers can generate much more **code, configurations, and tests** quickly.
- Human **review bandwidth becomes the bottleneck**: an **inspection gap** appears if output increases faster than careful human review.
- Treat AI code as a **draft** requiring justification and review, not automatically correct code.
- Require human review for critical changes; unit/integration tests with acceptance criteria; static, security, and license scans; and small, verifiable changes.
- Track **provenance** (model, tool, versions, optionally prompts) for traceability and audits.
- Treat **prompts, datasets, retrieval configurations, tool contracts, and agent policies** as versioned artifacts.
- Risks include prompt injection, data leakage through tools, license/IP contamination, and software supply-chain issues.

**Central AI exam point:** Generating more code is not enough. QA should minimize **review gaps and rework** while maintaining effective human control over important decisions.

## 9. Defect Detection Rates (Worksheet Table)

| Defect-detection method | Lowest | **Modal** | Highest |
|---|---:|---:|---:|
| Informal design reviews | 25% | **35%** | 40% |
| Formal design inspections | 45% | **55%** | 65% |
| Informal code reviews | 20% | **25%** | 35% |
| Formal code inspections | 45% | **60%** | 70% |
| Modeling or prototyping | 35% | **65%** | 80% |
| Personal desk-checking of code | 20% | **40%** | 60% |
| Unit test | 15% | **30%** | 50% |
| New function (component) test | 20% | **30%** | 35% |
| Integration test | 25% | **35%** | 40% |
| Regression test | 15% | **25%** | 30% |
| System test | 25% | **40%** | 55% |
| Low-volume beta test (<10 sites) | 25% | **35%** | 40% |
| High-volume beta test (≥1,000 sites) | 60% | **75%** | 85% |

These are the worksheet's **illustrative empirical rates**, not universal guarantees.

**Key figures and their meanings:**

- **75%**: highest **modal** rate of any individual technique listed (high-volume beta testing).
- **~40%**: approximate average modal rate across the listed techniques.
- **30% / 35%**: modal rates for unit testing / integration testing.
- **~85%**: typical overall defect-removal efficiency for organizations relying heavily on testing, as presented in the worksheet.
- **≥95%**: overall efficiency achieved by some leading organizations using a broader mix of techniques.

**Conclusion:** A combination of **testing, reviews, inspections, and modeling/prototyping** finds more defects than relying on only one type of testing. Human reviews can find errors that execution-based tests miss and vice versa.

---

# Part II — Complete Worksheet (All 7 Tasks)

## Worksheet Task 1 — File Reading and Exception Handling

**Question:** Does the Java code using `Scanner(new File("input.txt"))` and `catch (FileNotFoundException)` plus `catch (Exception)` support **Robustness**, **Correctness**, both, or neither?

**Answer: Robustness YES; Correctness NO (not established by the exception handling).**

**Exam-ready explanation (3 sentences):** The exception handling improves robustness because a missing file and other exceptions are handled in a controlled way instead of causing an uncaught failure. It gives error messages and can print diagnostic information. It does not establish correctness because handling exceptions does not prove that the program fulfills its specification or produces the intended result.

## Worksheet Task 2 — `DataProvider` Interface

**Question:** Does an interface `DataProvider` with `FileDataProvider` and `APIDataProvider`, used through `Application.setDataProvider(...)`, support **Adaptability**, **Flexibility**, both, or neither?

**Answer: Both Adaptability and Flexibility.**

**Exam-ready explanation (3 sentences):** Adaptability is supported because the application can use different existing data providers, such as a file or an API, without changing its own implementation. Flexibility is supported because new providers can be introduced by implementing the same interface. The application depends on the `DataProvider` abstraction rather than directly on one concrete data-source class.

**Key terms:** `interface`, implementation, abstraction, reduced coupling, substitution.

## Worksheet Task 3 — Introducing the `Shape` Interface

**Question:** What is the effect of adding `interface Shape { double calculateArea(); }` and having `Rectangle` and `Circle` implement it?

| Characteristic | Your answer | Explanation |
|---|---|---|
| Maintainability | **Positive** | Common abstraction helps organize changes. |
| Flexibility | **Positive** | More shape types can be added through the same contract. |
| Reusability | **Positive** | Code working with `Shape` can use any implementing shape. |
| Integrity | **No impact** | No new access-control or data-protection mechanism. |
| Robustness | **No impact** | Does not introduce handling for invalid inputs or exceptional conditions. |
| Understandability | **Positive** | The common interface makes the relationship between shapes clearer. |

**Exam rule:** An interface may improve design qualities but does not automatically make code secure, robust, or correct.

## Worksheet Task 4 — External vs. Internal Quality (Complete Fill-in)

**Correct choices, in their original order:** **external; internal; use; modification; code readability and structure; programmers; defects; correctness and reliability; flexibility; is**.

**Completed summary of the text:**

Users primarily value the **external** characteristics because they cannot directly perceive **internal** aspects. They care about ease of **use**, not ease of **modification**; correctness matters more to them than **code readability and structure**. **Programmers** care about both internal and external quality. Poor maintainability makes it harder to correct **defects**, reducing external **correctness and reliability**. Poor **flexibility** makes implementing new user requests difficult, which can affect usability. For runtime AI systems, pinning model configurations **is** an internal practice protecting reliability and usability.

## Worksheet Task 5 — Defect Detection Rates (Complete Fill-in)

**Correct choices, in their original order:**

1. **varying**
2. **75%**
3. **40%**
4. **of only 30–35%**
5. **Combining multiple defect-detection techniques**
6. **Human processes like inspections and walk-throughs**
7. **testing**
8. **95% or even higher**
9. **superior**

**Completed concept:** Techniques differ in defect-detection effectiveness. The highest modal rate for an individual technique is **75%**, and the average is roughly **40%**. Unit and integration testing are around **30–35%** in modal effectiveness; consequently, combining different techniques is advisable. Human inspections and computer-based tests find different kinds of errors. A test-heavy organization may achieve around **85%** overall removal efficiency, while leading organizations using diverse techniques can reach **95% or higher**.

## Worksheet Task 6 — Relations of Quality Characteristics (All 5 Statements)

| Relationship | Selected answer | Reason selected |
|---|---|---|
| Reliability → Correctness | **Helps achieve** | Minimizing failures and malfunctions supports correct outputs and expected behavior. |
| Reliability → Robustness | **Helps achieve** | Reliability-focused systems tend to be more tolerant of unanticipated conditions. |
| Efficiency → Reliability | **Hinders achieving** | Optimizations like aggressive caching/concurrency/compression can introduce complexity and increase error risk. |
| Efficiency → Usability | **Does not affect** | Worksheet: efficiency concerns resources/performance; usability concerns ease of use, learnability and user satisfaction. |
| Least-privilege access in AI tool systems → Integrity | **Helps achieve** | Restricts unauthorized/improper tool access, including prompt injection and tool misuse. |

**Important:** These are the choices expected in the specific worksheet. In practical engineering, performance may affect how usable a system feels; the worksheet's option is a simplified classification.

## Worksheet Task 7a — The General Principle of Software Quality

**Question:** How does the figure of 10–50 delivered lines of code per person/day help explain why improving quality reduces development costs? (Up to 80 words, three sentences.)

**Exam-ready answer:** The productivity figure shows that writing code is only one part of software development, while much time is spent on requirements, design, testing, debugging, and rework. Improving quality early prevents defects and misunderstandings, so less time is spent correcting mistakes and rewriting code later. Therefore, investing in quality assurance can reduce overall development costs by reducing rework.

## Worksheet Task 7b — What Changes with Generative AI?

**Question:** What changes when using generative AI? (Up to 80 words, three sentences.)

**Exam-ready answer:** Generative AI makes the production of code, configurations, and tests much faster, so typing code is no longer the main bottleneck. However, human review capacity is limited, creating an inspection gap and increasing the risk of accepting low-quality artifacts. Quality assurance should therefore emphasize reviewing, testing, verifying, traceability, and reducing rework rather than simply producing more code.

---

# Part III — Complete Self-Evaluation Quiz (All 5 Questions)

**Your displayed quiz result: 5.00 / 5.00 (100%).** The table below records **every answer option**, not only the checked ones.

## Quiz Question 1 — External and Internal Quality

**Correct choices: b, d, e, f.**

| Option | Statement (shortened without changing meaning) | Correct | Explanation |
|---|---|---|---|
| a | Programmers care about internal but **not external** characteristics. | **False** | Developers care about both. |
| b | Users care about **external** quality; they cannot directly inspect internal characteristics. | **True** | User-oriented characteristics are primarily external. |
| c | Developers care about modifiability but **not usability**. | **False** | Developers must also care about the user experience. |
| d | Users care whether software works correctly, not whether its source code is readable or well structured. | **True** | This reflects the user-facing perspective. |
| e | Users care about ease of use, not ease of modification for developers. | **True** | Usability is external; maintainability is internal. |
| f | Developers care about both internal and external characteristics. | **True** | Explicitly stated in lecture 1. |

## Quiz Question 2 — Quality Trade-offs and Definitions

**Correct choices: a, b, c, d, f.**

| Option | Statement (shortened without changing meaning) | Correct | Explanation |
|---|---|---|---|
| a | The attempt to maximize certain characteristics **inevitably conflicts** with attempting to maximize others. | **True** | This is the strong trade-off wording used in the quiz; not every pair always conflicts in practice. |
| b | Correctness concerns specified behavior; robustness concerns unexpected conditions; focusing on correctness **hurts robustness and vice versa**. | **True** | This is the particular trade-off framing used by the quiz. |
| c | Efficiency is minimal resource use; usability is ease of learning/use; quiz treats these as having no major direct influence on each other. | **True** | Course-specific simplified classification. |
| d | Accuracy concerns output error; correctness concerns specification; improving one can help the other. | **True** | They are different but related qualities. |
| e | Most designs have a “sweet spot” where **all** characteristics can be maximized without trade-offs. | **False** | Competing objectives may conflict. |
| f | Adaptability means use without modification in other settings; it can support robustness. | **True** | Different environments can help prepare for unusual situations. |

## Quiz Question 3 — Defect Detection

**Correct choices: a, d, e, f.**

| Option | Statement (shortened without changing meaning) | Correct | Explanation |
|---|---|---|---|
| a | Highest modal rate is 75%, average about 40%; combine techniques. | **True** | Consistent with worksheet's numbers. |
| b | With **testing techniques alone**, 40% is the maximum total defect-detection rate. | **False** | The 40% figure is an approximate average, not a hard maximum. |
| c | Effective QA must focus on early architecting and requirements engineering, since major defects can **only** be resolved there. | **False** | Early QA is important, but QA and defect resolution must also continue later. |
| d | Unit and integration testing each have modal rates around 30–35%, so they are insufficient alone. | **True** | Supports combining approaches. |
| e | Leading organizations use varied techniques and may achieve removal efficiency ≥95%. | **True** | Stated in worksheet. |
| f | Typical organizations rely heavily on testing and may achieve about 85% removal efficiency. | **True** | Stated in worksheet. |

## Quiz Question 4 — General Principle of Software Quality (I)

**Correct choice: d only.**

| Option | Statement (shortened without changing meaning) | Correct | Explanation |
|---|---|---|---|
| a | 10–50 delivered LOC per person/day indicates developers are unproductive. | **False** | Measure includes all noncoding work. |
| b | More QA decreases error rates but substantially **increases** total development costs. | **False** | Principle says improved quality can reduce overall costs. |
| c | 100–500 delivered LOC per person/day is the realistic traditional industry average. | **False** | Worksheet gives **10–50**. |
| d | Improve quality and reduce debugging/rework to shorten the development schedule. | **True** | Core principle of the lecture. |

## Quiz Question 5 — General Principle of Software Quality (II)

**Correct choices: a, c.**

| Option | Statement (shortened without changing meaning) | Correct | Explanation |
|---|---|---|---|
| a | More QA is associated with fewer errors and lower overall development costs. | **True** | General Principle. |
| b | The 10–50 LOC/day average includes noncoding work, but this work is negligible. | **False** | Requirements, planning, testing and rework are substantial. |
| c | Improving architecture and requirements helps avoid costly rework later. | **True** | Early quality saves later correction effort. |
| d | The cheapest way to improve quality is to remove defects only during/after customer deployment. | **False** | Early and ongoing QA prevents expensive late fixes. |

---

# Part IV — What to Memorize Before the Exam

1. **External (8):** Correctness, Usability, Efficiency, Reliability, Integrity, Adaptability, Accuracy, Robustness.
2. **Internal (7):** Maintainability, Flexibility, Portability, Reusability, Readability, Testability, Understandability.
3. **User = external; programmer = internal + external.** Internal quality also influences external quality.
4. **Adaptability = without modification; flexibility = with modification.**
5. **Correctness vs. accuracy; reliability vs. robustness; readability vs. understandability.**
6. **QA at the beginning, during development, and at the end** — not only after coding.
7. **General Principle:** Improved quality → less debugging and rework → lower cost.
8. **10–50 delivered LOC/person/day** includes noncoding activities.
9. **QA techniques:** objectives, explicit QA, strategy, guidelines, informal/formal reviews, quality gates, external audits.
10. **Testing alone is insufficient:** combine techniques; **75%** maximum individual modal, **~40%** typical average; unit **30%**, integration **35%**; typical removal efficiency **~85%**, leading organizations **≥95%**.
11. **Java worksheet:** File `try/catch` → robustness; `DataProvider` → adaptability + flexibility; `Shape` → maintainability/flexibility/reusability/understandability positive, integrity/robustness no impact.
12. **AI:** runtime behavior needs statistical QA and versioning; generated code needs human review, tests, and traceability; **inspection gap** means output exceeds review capacity.

**Source note:** The attached worksheet labels itself “Software Engineering 2”; this document follows the provided **Software Quality** lectures and exercises exactly, regardless of the course label used in the request.
