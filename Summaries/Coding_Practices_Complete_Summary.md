# Coding Practices — Complete Lecture Summary, Worksheet & Self-Evaluation Quizzes

**Chapter 2 · Software Engineering — exam preparation**  
**Materials used:** `coding_practices1.pdf` (*Conventions and Naming*, 18 pages), `coding_practices2.pdf` (*Comments, Formatting, Operations*, 21 pages) from `02 Coding Practices-20261011(4).zip`; `coding practices worksheet(1).pdf` (7 pages); the uploaded completed worksheet/quiz screenshots.  
**Purpose:** One comprehensive study document following the same four-part structure as `Software_Quality_Complete_Summary.md`. The explanations and exam-ready answers are in **English**.  
**Notation:** **True/False** = answer in the self-evaluation context; **Good/Bad** = coding practice; **[Updated]** marks the two quiz answers you explicitly corrected. For code, examples described as *refactorings* preserve the calculation where indicated; they should still be tested.

---

# Part I — Lecture Summary

## 1. Why Do Coding Practices Matter? (Lecture 1, slides 2–4)

- Poor-quality software is costly to maintain and evolve.
- Software typically has **more readers than writers**; the person maintaining the program may not be its original author.
- **Readability**: how easily another developer (or an AI agent) can follow the code.
- **Maintainability**: how easily bugs can be fixed and features changed, extended, or improved.
- Good coding practices reduce misunderstanding, accidental defects, and maintenance effort.

**Generative AI changes the scale, not the principles:** it generates code quickly, but can also multiply inconsistency, duplication and bugs. Humans spend more time on **reviewing, refactoring, checking intent, and documenting why**. Predictable, idiomatic code helps both human readers and AI tools.

**Exam sentence:** *Coding conventions, intention-revealing names, meaningful comments, consistent formatting and cohesive operations improve readability and maintainability.*

## 2. Coding Conventions and Coding Standards (Lecture 1, slides 5–8)

| Term | Meaning | Example |
|---|---|---|
| **Coding convention** | Recommended style or practice for a language, project, or organization. | Indentation, names, brace placement, file layout. |
| **Coding standard** | A formally adopted set of coding conventions. | A team's mandatory Java style guide. |
| **Consistency** | Similar code follows the same rules everywhere. | Every source file uses the same naming and formatting rules. |
| **Formatter** | Automatically enforces surface formatting. | Auto-indent, line wrapping, whitespace. |
| **Linter / static check** | Identifies violations or suspicious patterns without running the code. | Unused variables, complexity warnings, style-rule violations. |
| **Quality gate** | An automated or manual check that must be met before continuing. | CI fails when formatting or tests fail. |

**Main principle:** The completed codebase should look as though **one developer wrote it in one consistent style**. The lecture uses **Google Java Style Guide** as an example: source-file structure, formatting, identifiers, programming practices and Javadoc.

For generative AI, provide the style guide in prompts, project instructions (e.g. `AGENTS.md`) and repository checks. Enforce it with **formatters, linters, type checks, structural checks and CI**, then review unusual cases manually. Where practical, automate recurring issues discovered in reviews.

## 3. Naming Rules (Lecture 1, slides 9–15)

**Names should be intention-revealing, accurate, meaningful, pronounceable and searchable.**

| Guideline | Weak example | Better example | Why |
|---|---|---|---|
| Reveal intent | `a`, `b`, `d` | `dna`, `lastCodonStart`, `protein` | Says what each value represents. |
| Avoid vague words | `data`, `object`, `doStuff()` | `registrationForm`, `validateEmail()` | Removes ambiguity. |
| Avoid type-only naming | `myString` | `customerName` | Names meaning, not storage type. |
| Avoid misleading names | `monthlyRevenue` for annual total | `annualRevenue` | Prevents false assumptions. |
| Avoid meaningless numbering | `word2`, `part3()` | `normalizedWord`, `saveReport()` | Differentiates by role. |
| Avoid nearly identical names | `mp3filename` / `mp3FileName` | Distinct domain names | Prevents mix-ups. |
| Be pronounceable | `genEFCxt` | `generateEntityFrameworkContext` | Helps discussion and search. |
| Be searchable | Global variable `x` | `maximumRetryCount` | Easier to locate in a codebase. |
| Respect domain language | `thing`, `stuff` | `codon`, `aminoAcid` | Connects implementation to requirements. |
| Don't copy example names blindly | `vowel` for a list of words | `searchToken` | Names must match actual meaning. |

**Exceptions:** Short loop variables such as `i`, `j`, `k`, `m`, `n` can be acceptable when their **scope is tiny and their purpose obvious**. This does not justify arbitrary single-letter variables for domain concepts.

**Naming by kind:** classes and objects generally use **nouns / noun phrases** (`Student`, `Account`); methods and functions generally use **verbs / verb phrases** (`registerUser`, `calculateFee`); Java-style property accessors conventionally use `get...`, `set...`, `is...` for Boolean properties. A contextually well-known mathematical operation such as `cos()` can be a good concise name. A class context (`printer.isReady()`, `pen.currentColor()`) can shorten a method name because the receiver provides meaning.

## 4. Comments: Explain WHY, Not the Obvious HOW (Lecture 2, slides 2–8)

**Useful comments** explain intent, assumptions, trade-offs, non-obvious constraints and reasons for an implementation choice.

- Good: `// This algorithm is used here because measurements showed it is faster for our data.`
- Bad: `i++; // increment i by one` — duplicates the code.
- Bad: a fixed target like "comments must cover 20% of lines" — optimizes a metric rather than clarity.
- Bad: a comment that tells an outdated story after the implementation has changed.
- Bad: using comments as a historical log of **who** changed a line — version control provides that history.

**When to comment:** Write useful comments at the time of implementation, update them when code changes, and remove temporary or obsolete comments before release. API-oriented **Javadoc** is appropriate when it documents contracts and public behavior.

**Prefer a good name or a refactoring to a compensating comment:**

```javascript
// Less clear: the comment is doing the naming work
// Reverse the string.
const result = text.split('').reverse().join('');

// Clearer: intent is expressed in the operation name
function reverseString(text) {
    return text.split('').reverse().join('');
}
const result = reverseString(text);
```

**Important difference:** comments are not forbidden. A meaningful, non-obvious **why** is worth documenting; a long narration of straightforward code usually is not.

**With AI:** instruct the model to comment only on intent/assumptions/trade-offs, not narrate every line; remove boilerplate, use documentation linters, turn real TODOs into issues, and enforce recurring conventions.

## 5. Formatting Is Communication (Lecture 2, slides 9–11)

Formatting makes the code's **logical organization** visible. Follow a consistent indentation size; align braces predictably; use whitespace, line breaks, and grouping to show scope and related operations; apply the same convention everywhere. **A formatting tool can automate consistency**, including AI-generated code.

```java
// Weak: hard to scan
if(valid){save(data);log();}else{reject(data);}

// Better: consistent visible structure
if (valid) {
    save(data);
    log();
} else {
    reject(data);
}
```

Formatting improves readability, but **does not repair incorrect behavior or poor abstraction**.

## 6. Operations / Methods: Reduce Complexity (Lecture 2, slides 12–15)

**The most important reason to create an operation is to reduce complexity**, not merely to shorten a file or eliminate duplication. Other reasons are introducing an understandable abstraction, encapsulating details, limiting duplicate code, improving maintainability/correctness and occasionally performance.

**Good operation design:**

1. **One thing, done completely** — high *cohesion*.
2. **Simple, clean interface** — callers need few details.
3. **Deep operation** — hides substantial implementation complexity behind a comparatively simple interface.
4. **No surprising side effects** — a check should not secretly initialize a session or write a file.
5. **Independent comprehensibility** — understanding one operation should not depend on understanding several tightly conjoined operations.
6. **Meaningful operation names** — convey purpose, not implementation steps or arbitrary numbering.

| Term | Meaning | Example |
|---|---|---|
| **Cohesion** | How closely the parts of one operation relate to a single purpose. | `calculateArea()` = focused; `calculateAreaAndSendEmail()` = mixed. |
| **Coupling** | How strongly components depend on one another. | A method depending on global state is more tightly coupled. |
| **Side effect** | An additional state change or external effect not obvious from the operation's main purpose. | `checkPassword()` secretly initializes a session. |
| **Abstraction** | Hiding details behind a meaningful concept. | `deviceUnitsToPoints(units)` hides a conversion formula. |
| **Deep operation** | Simple interface that hides substantial implementation work. | `saveReport(report)` hides encoding, formatting and I/O details. |
| **Refactoring** | Improving code structure without intentionally changing observable behavior. | Extracting a conversion into a named method. |

### A key lecture example: hidden side effect

A method called `checkPassword()` should answer whether the password is valid. If it also invokes `Session.initialize()`, the caller may not anticipate that **state-changing side effect**. Separate validation from session initialization (or explicitly change the API to represent an authentication operation).

### Why an extracted single-line operation may be useful

```text
Before:
points = deviceUnits * (POINTS_PER_INCH / DeviceUnitsPerInch())

After:
points = DeviceUnitsToPoints(deviceUnits)
```

**Even if the expression appears only once**, the method name can reduce cognitive load and hide a domain rule; there is no required duplicate-count threshold of 5, 10 or 30.

### Length is not a rigid number

There is **no universally correct fixed minimum/maximum LOC**. A long cohesive routine may be reasonable; a five-line routine with confusing behavior may not be. Optimize for meaningful purpose, comprehensible size, clear interfaces and limited complexity; **never split every 15 lines into `Part1()`, `Part2()`**, because the split ignores actual responsibilities.

## 7. Complexity Metrics and AI Quality Gates (Lecture 2, slides 13 and 18; Worksheet Task 8)

| Metric | What it tells you | Interpretation |
|---|---|---|
| **Cyclomatic complexity** | Number/complexity of independent control-flow paths. | Very high numbers suggest difficult testing/maintenance. |
| **Lines of code (LOC)** | Routine size. | High values are review signals, not an automatic failure. |
| **Parameter count** | Interface complexity. | Nine parameters may be difficult to understand or call correctly. |
| **Nesting depth** | Structural depth of conditionals/loops. | Deep nesting is harder to follow. |
| **Return count** | Exit points. | Numerous returns can complicate control-flow reasoning. |
| **Variable count** | Local state complexity. | Many variables can suggest several responsibilities. |
| **Duplication** | Repeated implementation. | Risks inconsistent future edits. |

**Interpret metrics together**; a single value is not proof of bad code. Identify real responsibilities, extract cohesive operations, choose intention-revealing names, run characterization/unit tests, and review before/after metrics. Useful checks mentioned in the lectures include ESLint complexity, Ruff C901, SonarQube, jscpd and human reviews.

## 8. AI-Assisted Coding and Refactoring (Both Lectures)

A good instruction to an LLM includes **purpose, constraints, style guide, behavior preservation, examples or acceptance tests**, and requests a reviewable explanation of the changes. Avoid accepting AI refactoring blindly: AI can change calculations, invent APIs, introduce side effects, overabstract the code, or add duplication. Verify it with **tests, formatting/lint checks, complexity/duplication checks, and human review**.

**Exam rule:** *AI can accelerate code generation, but it does not replace software-design principles, tests, or engineering judgment.*

---

# Part II — Complete Worksheet (All Tasks 1–8)

## Worksheet Task 1 — Compare Two Python Programs (Naming)

**Original idea:** Both snippets iterate over DNA codons and translate them into amino-acid symbols. One uses names such as `a`, `b`, `d`, `e`, `g`, `h`; the other uses `dna`, `last_codon_start`, `codon_start`, `codon`, `amino_acid`, `protein`.

**Answers in worksheet order:**

1. Functionality: **identical in intended functionality** (given the same genetic-code mapping).
2. **Program 2 uses intention-revealing names, whereas Program 1 does not.**
3. Program 1's single-letter variables **should be avoided**.
4. Indentation: **both programs are fine** (the problem is naming, not indentation).

**Why:** The second version makes domain meaning visible without an explanatory comment. Merely replacing short names with comments is inferior to using good names. Note that the worksheet's first program uses `i.get(...)` while the second uses `genetic_code.get(...)`; semantic equality assumes that `i` denotes the same mapping — the examples do not independently demonstrate its definition.

**Illustrative clearer Python implementation** (keeps the codon traversal concept):

```python
def translate_dna(dna: str, genetic_code: dict[str, str]) -> str:
    protein = ""
    last_codon_start = len(dna) - 2
    for codon_start in range(0, last_codon_start, 3):
        codon = dna[codon_start:codon_start + 3]
        amino_acid = genetic_code.get(codon.upper(), "X")
        protein += amino_acid
    return protein
```

## Worksheet Task 2a — Review the `Account` / `calculateFee` Code

**Original issues and one-sentence suggestions:**

1. Declare fields separately, use consistent whitespace and line breaks, and run the formatter.
2. Use meaningful constants or an enum for account types rather than unexplained numeric codes (while checking compatibility before changing the public API).
3. Replace the literal `.0125` with a named constant such as `BROKER_FEE_RATE`.
4. Prefer an enhanced `for` loop to manual array indexing when no index is needed.
5. Extract the premium-account check into an intention-revealing operation.
6. Extract the broker-fee calculation into a focused operation.
7. Format the formula as intermediate named steps that communicate the business calculation.
8. Replace comments repeating the arithmetic with names that explain the calculation.

**Original formula:** `0.0125 * (principal * Math.pow(rate, daysActive / 365.25) - principal)`, but only for `PREMIUM` and `PREMIUM_PLUS` accounts. **Do not silently change this formula** during a structural refactoring.

## Worksheet Task 2b — LLM Refactoring Prompt and Improved Java Code

**Suggested prompt (copy-ready):**

> Refactor this Java account-fee code for readability, naming, maintainability, and cohesion without changing its observable behavior. Preserve the original numeric formula, integer account-type constants, field accessibility and edge-case behavior; introduce small, intention-revealing helpers and named constants, format consistently, and avoid extra abstractions or validation rules. Return complete Java code, explain the changes and list unit tests that can compare the old and new implementations.

**Revised code for the submitted worksheet's refactoring task** (explicitly preserves the original formula and account type constants; unlike a version that replaces `int` types with an enum or makes fields private, this avoids an unnecessary API change):

```java
public class Account {
    double principal;
    double rate;
    int daysActive;
    int accountType;

    public static final int STANDARD = 0;
    public static final int BUDGET = 1;
    public static final int PREMIUM = 2;
    public static final int PREMIUM_PLUS = 3;

    private static final double BROKER_FEE_RATE = 0.0125;
    private static final double DAYS_PER_YEAR = 365.25;

    public static double calculateFee(Account[] accounts) {
        double totalFee = 0.0;

        for (Account account : accounts) {
            if (account.isPremiumAccount()) {
                totalFee += account.calculateBrokerFee();
            }
        }

        return totalFee;
    }

    private boolean isPremiumAccount() {
        return accountType == PREMIUM || accountType == PREMIUM_PLUS;
    }

    private double calculateBrokerFee() {
        double interest = principal * Math.pow(rate, daysActive / DAYS_PER_YEAR)
                - principal;
        return BROKER_FEE_RATE * interest;
    }
}
```

**Behavior-preservation checklist:** premium vs. non-premium accounts; zero `daysActive`; zero principal; all supported account types; positive/negative/edge inputs; exceptions for null arrays or entries if those mattered in the original. Tests should compare the result with the original implementation, ideally using a suitable floating-point tolerance. The original code does not provide constructors, so the refactoring does not invent them.

## Worksheet Task 2c — Two Risks of Blindly Accepting an LLM Refactor

1. **Changed behavior:** the model may alter formulas, arithmetic order, account-type logic, APIs or edge-case behavior.
2. **Worse structure or quality:** the model may introduce unnecessary abstractions, duplication, new dependencies or hidden side effects.

## Worksheet Task 2d — One Guardrail

**Answer:** *Run regression/unit tests on the original and refactored fee calculation, checking that the outputs remain equivalent for representative and edge-case accounts.* Also useful: an IDE formatter, a linter and a human diff review.

## Worksheet Task 3 — Test Case Naming (`RepositoryUserServiceTest`)

**Naming problems and improvements (one sentence each):**

1. Rename `passwordEncoderMock` to `passwordEncoder` because `@Mock` already makes the implementation detail evident and the variable should describe its role.
2. Rename `repositoryMock` to `userRepository` because the dependency's business role is more informative than its mock type.
3. Rename the vague `modelObject` to `registeredUser` because it holds the created user.
4. Rename `registerNewUserAccountByUsingSocialSignIn()` to a name describing the expected behavior, such as `registersUserUsingSocialSignIn()`.

**Clearer illustrative excerpt (not a replacement for all Mockito setup):**

```java
@Mock
private PasswordEncoder passwordEncoder;

@Mock
private UserRepository userRepository;

@Test
public void registersUserUsingSocialSignIn() throws DuplicateEmailException {
    // Prepare registration form and configure repository stub here.
    User registeredUser = service.registerNewUserAccount(form);
    assertEquals(SocialMediaService.TWITTER,
            registeredUser.getSignInProvider());
    assertNull(registeredUser.getPassword());
}
```

## Worksheet Task 4a — Extract `DeviceUnitsToPoints`?

**Correct:** **Yes, in all cases** — whether the expression appears 3, 5, 10 or 30 times.

## Worksheet Task 4b — Explanation (3 sentences, under 80 words)

**Exam-ready answer:** The primary purpose of extracting an operation is to reduce complexity, not merely to eliminate duplicate code. `DeviceUnitsToPoints()` gives the conversion a clear, intention-revealing name and hides the underlying formula from callers. This improves readability and maintainability even when the original expression appears only once.

## Worksheet Task 4c — How to Prompt an LLM / Agent (Under 150 Words)

**Exam-ready answer:** I would ask the LLM to identify complex or repeated expressions that can be replaced by meaningful operations while preserving the program's behavior and following the project style guide. The prompt would require intention-revealing names, high cohesion, simple interfaces, and no unnecessary abstractions; it should propose `DeviceUnitsToPoints()` for this conversion. I would validate the resulting code with unit tests and a formatter/linter, check complexity and duplication, and review whether the new operation actually makes the code easier to understand.

## Worksheet Task 5a — Naming `ComputeReportTotals...` (Quiz Frage 10)

A routine computes report totals **and also opens an output file**.

**Correct choices for your corrected answer:**

- **`ComputeReportTotalsAndOpenOutputFile()` is an adequate name for the routine.** **[Updated: also select this]** — it is a truthful name for the *current* combined behavior.
- **`ComputeReportTotalsAndOpenOutputFile()` is too long and “silly” because it reveals a side-effect / mixed responsibility, which should be fixed by splitting the routine.** — the operation's design should still improve.

**Not correct:** saying `ComputeReportTotals()` alone accurately names the existing combined routine, or that merely renaming the method fixes the side effect. **Nuance:** *accurate naming* and *good single-purpose design* are two different evaluations. A long descriptive name can reveal the design flaw rather than solve it.

## Worksheet Task 5b — `HandleOutput()` vs. `FormatAndPrintOutput()` (Quiz Frage 11)

**Correct choices:** `HandleOutput()` is too vague; the suggested descriptive name makes sense **if that is actually what the routine does**; investigate whether the vague name masks a weak or mixed purpose and refactor when necessary. **Do not** accept a rename without checking behavior and cohesion.

## Worksheet Task 5c — `Part1()`, `Part2()` After Every 15 Lines (Quiz Frage 12)

**Correct choices:** Don't distinguish routine names only by a number; splitting a giant method mechanically into 15-line fragments is an **unacceptable design practice**. **Reason:** Methods should be extracted along **responsibility and abstraction boundaries**, not fixed line-count intervals.

## Worksheet Task 5d — How Long Should Method Names Be? (Quiz Frage 13)

**Correct choices:** Routines often need longer names than variables; use names **as long as necessary** and **as clear as possible**; class context can make a method name shorter. The study suggesting 9–15 characters for variable names **does not impose** a fixed 9–15-character limit for methods.

## Worksheet Task 5e — Evaluate Four Names (Quiz Frage 14)

| Name | Good method name? | Reason |
|---|---|---|
| `cos()` | **Yes** | Well-known, unambiguous mathematical operation in context. |
| `customerId.Next()` | **Yes** | Receiver supplies context; concise operation. |
| `printer.IsReady()` | **Yes** | Clearly conveys a Boolean query about the printer. |
| `pen.CurrentColor()` | **Yes — [Updated]** | Receiver `pen` provides context and `CurrentColor` clearly expresses the requested property. |

**Correction explicitly requested:** also select **`pen.CurrentColor()`** in Frage 14. Exact naming case follows the worksheet examples; in conventional Java, `isReady()` or `getCurrentColor()` would be more idiomatic.

## Worksheet Task 5f — Evaluate Four More Names (Quiz Frage 15)

**The selected answers in your worksheet screenshot are all four:** `PrintDocument()`, `CalcMonthlyRevenues()`, `CheckOrderInfo()`, `RepaginateDocument()`. Their purpose is relatively clear; `Calc...` is an accepted abbreviation in this exercise, even though a Java project could prefer `calculateMonthlyRevenues()` for consistency.

## Worksheet Task 6 — Appropriate Method / Function Length (Under 150 Words)

**Exam-ready answer:** There is no universal minimum or maximum number of lines that makes a method good. A method should be short enough to remain understandable and cohesive, while still doing one task completely and hiding relevant implementation complexity; length should depend on responsibility, readability and interface simplicity rather than a rigid LOC limit. Generative AI does not change these principles, but it can create oversized methods, duplicated logic and incidental complexity quickly. Therefore, AI-generated operations should be reviewed and checked using tests, complexity metrics, duplication checks, formatters and linters.

## Worksheet Task 7 — `Sample(int inputVal)` Review and Rewrite

**Original issue:** The method assigns to its input parameter, losing the distinction between the incoming value and the running result; `Sample` and `inputVal` also communicate little intent.

**Exam-ready explanation (2 sentences):** Avoid modifying parameters and use a local result variable so the original input remains available and the data flow is clearer. Rename the method and values to reveal their purposes, while maintaining the order of arithmetic operations so the behavior remains unchanged.

**Improved sketch:**

```java
int calculateAdjustedValue(int inputValue) {
    int result = inputValue;
    result = result * CurrentMultiplier(result);
    result = result + CurrentAdder(result);
    // Keep the original remaining operations here, in their original order.
    return result;
}
```

**Important:** The worksheet shows `...` inside the original operation. This is a **sketch**, not a claim that the omitted operations are known. The helper calls receive the updated `result`, just as they received the updated `inputVal` in the original.

## Worksheet Task 8 — Analyze AI-Generated Complexity Metrics

**Numbers reproduced from the worksheet:**

| Example | Cyclomatic complexity | LOC | Parameters | Nesting | Returns | Variables |
|---|---:|---:|---:|---:|---:|---:|
| a) `validate_detection.py: main()` | **102** | **478** | 0 | 1 | 9 | 116 |
| b) `capture.py: main()` | **30** | **228** | 0 | 1 | 6 | 66 |
| c) `validate_detection.py: AgentProc.__init__()` | **1** | **17** | 9 | 0 | 0 | 0 |
| d) `detector.py: RollingStats.add()` | **5** | **11** | 2 | 1 | 0 | 1 |

**a) Exam-ready conclusion:** This `main()` is a strong maintainability concern: complexity 102, 478 lines, 116 variables, and 9 returns suggest too many paths and responsibilities. Review its behavior and extract cohesive, intention-revealing operations. Protect the refactoring with tests and monitor complexity and duplication in CI.

**b) Exam-ready conclusion:** Complexity 30, 228 lines and 66 variables also suggest a large routine with potentially mixed responsibilities. Inspect the control flow, then extract logical stages into smaller cohesive methods with clear names. Compare behavior with tests and reassess complexity after refactoring.

**c) Exam-ready conclusion:** The constructor is small and has cyclomatic complexity 1, so complexity alone does not justify a rewrite. Its nine parameters may make the interface hard to use correctly, so consider grouping genuinely related parameters into a configuration object if that clarifies the domain. Review manually before introducing an abstraction.

**d) Exam-ready conclusion:** Eleven lines, complexity 5, two parameters and shallow nesting are not by themselves alarming. Review the function for clarity, correctness and cohesive purpose; do not automatically refactor just because a metric is nonzero. Use tests and code review to decide if a change is worthwhile.

---
# Part III — Self-Evaluation Quizzes (Complete Answer Review)

The screenshots contain **two sets**: an initial **5-question coding-practices self-evaluation** and a longer **22-question worksheet-related self-evaluation**. Questions are numbered *within their respective sets*, so the two different “Frage 3” questions are treated separately.

## Self-Evaluation A — Coding Conventions, Comments and Operations (Fragen 1–5)

### A–Frage 1 — Good / Acceptable vs. Bad Practices

| Statement | Answer | Why |
|---|---|---|
| Using Javadoc-style comments to document an API. | **Good / Acceptable** | Public contracts are worth documenting. |
| Abbreviating technical aspects in variable and method names as much as possible to reduce typing. | **Bad** | Brevity without clarity damages readability. |
| Require comments on at least one-fifth of all lines. | **Bad** | Comment count is not a quality measure. |
| Name variables/methods using terminology from the system's business domain. | **Good / Acceptable** | Domain language reveals meaning. |

**Exam rule:** *Prefer intention-revealing names and useful API comments; never optimize for the number of comments or keystrokes.*

### A–Frage 2 — Comments: Four True / False Options

**Correct: d only.**

| Option | Meaning of statement | True / False | Why |
|---|---|---|---|
| a | Use comments mainly as searchable markers dividing code sections. | **False** | Structure and named operations are better ways to organize code. |
| b | Comment every method because natural language is easier than code. | **False** | A clear method should often explain itself; comments should add rationale. |
| c | Track who changed code and when using comments. | **False** | That belongs in version control, not stale source comments. |
| d | If code is hard to read, improve names, abstraction and method structure before adding explanatory comments. | **True** | Refactoring addresses the underlying design problem. |

### A–Frage 3 — Winter/Summer Charge: Four True / False Options

**Original Example 1 (logic inlined):**

```java
if (date.before(SUMMER_START) || date.after(SUMMER_END)) {
    charge = quantity * winterRate + winterServiceCharge;
} else {
    charge = quantity * summerRate;
}
```

**Example 2 (named operations):**

```java
if (notSummer(date)) {
    charge = winterCharge(quantity);
} else {
    charge = summerCharge(quantity);
}
```

**Correct choices: a, b.**

| Option | Statement (paraphrased) | True / False | Why |
|---|---|---|---|
| a | Example 1 is more likely to lead to duplication than the helper-based version. | **True** | Repeating seasonal conditions and calculations in multiple places leads to inconsistent updates. |
| b | Example 1 → Example 2 can improve readability in long, complex methods. | **True** | Helpers hide distracting details and state intent. |
| c | Example 2 → Example 1 is preferable because helpers violate “do one thing”. | **False** | Named, focused helpers generally **support**, rather than violate, single-purpose operations. |
| d | Both examples necessarily have poor method-level cohesion. | **False** | The second can be cohesive and easy to understand. |

#### [Reworked code for Question 3] — clear and behavior-preserving example

The full implementations of `winterCharge(...)`, `summerCharge(...)` and `notSummer(...)` are **not provided** in the quiz; the code below shows how to write them to preserve **the explicit calculations in Example 1**, without inventing additional fees or changing boundaries.

```java
// Assumes SUMMER_START, SUMMER_END, winterRate,
// winterServiceCharge, and summerRate are defined in the class.

private boolean isOutsideSummerSeason(Date date) {
    return date.before(SUMMER_START) || date.after(SUMMER_END);
}

private double calculateWinterCharge(double quantity) {
    return quantity * winterRate + winterServiceCharge;
}

private double calculateSummerCharge(double quantity) {
    return quantity * summerRate;
}

private double calculateCharge(Date date, double quantity) {
    if (isOutsideSummerSeason(date)) {
        return calculateWinterCharge(quantity);
    }
    return calculateSummerCharge(quantity);
}
```

**Why this rewrite is better:** each name reveals one decision or formula; the seasonal predicate and charge formulas can be reused; callers need not inspect the low-level arithmetic. **Behavior preservation:** boundaries and calculation order follow Example 1; equivalence depends on the helpers actually implementing these formulas.

### A–Frage 4 — Ruby Report Generator: Four True / False Options

The example `generate_tps_summary_report` calculates the date range, queries documents, filters errors, formats a report and writes an output file.

**Correct choices: a, c, d.**

| Option | Statement (paraphrased) | True / False | Why |
|---|---|---|---|
| a | Move the preliminary 30-day date calculation into a speaking method such as `thirty_days_ago()`. | **True** | Extracts a named concept and removes the need for an obvious explanatory comment. |
| b | It is automatically easy to test because the interface is clear and the method has no side effects. | **False** | Document queries and file output are side effects and hard to isolate. |
| c | The method is too long/mixed and hard to read or change. | **True** | It handles date logic, data selection, formatting and I/O. |
| d | The method does more than one thing, which should be avoided. | **True** | Low cohesion and multiple responsibilities. |

**Possible improvement:** extract `thirty_days_ago`, `find_documents`, `summarize_documents`, and `write_report` (actual names should reflect the existing application); separate pure calculations from database and file I/O.

### A–Frage 5 — Square-Root Approximation: Four True / False Options

The Java snippet iteratively approximates `sqrt(n)` using Newton-style updates, then prints the result.

**Correct choices: a, b, c.**

| Option | Statement (paraphrased) | True / False | Why |
|---|---|---|---|
| a | A comment describing the purpose (square-root approximation) would help. | **True** | It gives meaning to otherwise opaque mathematics. |
| b | Putting the calculation into `approximateSquareRoot(double n)` is better. | **True** | A speaking operation name removes ambiguity. |
| c | The `System.out.println(...)` should not be in that calculation method. | **True** | Computing and printing are separate responsibilities; printing is a side effect. |
| d | Bad indentation is the main reason this code is hard to understand. | **False** | The core problem is hidden intent, not primarily formatting. |

**Suggested separation:**

```java
static double approximateSquareRoot(double n, double tolerance) {
    double estimate = n / 2.0;
    while (Math.abs(estimate - n / estimate) > tolerance) {
        estimate = 0.5 * (estimate + n / estimate);
    }
    return estimate;
}

// Presentation belongs in the caller:
System.out.println("r = " + approximateSquareRoot(n, tolerance));
```

This sketch preserves the lecture's iterative update for its intended valid input domain. **It does not add edge-case handling** for zero/negative inputs or nonconvergence, which would need an explicit specification and tests.

---

## Self-Evaluation B — Worksheet-Related Quiz (Fragen 1–22)

### B–Frage 1 — Comparing Two Python Programs

**Question:** Are the programs identical/similar/different; which uses intention-revealing names; how should one-letter variables be treated; is indentation acceptable?

**Correct selections:** **identical (in intended functionality)**; **Program 2 uses intention-revealing names, whereas Program 1 does not**; Program 1's one-letter variables **should be avoided**; **both programs are fine** for indentation.

**Why:** Both express the same codon-translation logic when the mapping variables are equivalent, but the domain-specific names in Program 2 make the code much easier to read and search.

### B–Frage 2 — Code Review of `Account.calculateFee(...)`

**Question:** What modifications improve the code? (One sentence per suggestion.)

**Answer:** Use consistent formatting; separate field declarations; clear naming; a named broker-fee constant; a foreach loop; an explicit premium-account check; an extracted fee calculation; and named intermediate computations instead of comments repeating the formula. **Preserve the formula and test equivalence** (see Worksheet Task 2a above).

### B–Frage 3 — LLM Refactoring of Account-Fee Calculation

**Question:** Give your prompt and the refactored code.

**Answer:** Use the **copy-ready prompt and complete Java implementation in Worksheet Task 2b above**. This is the **revised code** in the summary, designed to preserve the original integer account types, package-visible fields, selection logic and numerical calculation.

### B–Frage 4 — Risks of Accepting AI Refactoring Blindly

**Answer:** (1) It may unintentionally change program behavior, formula details or edge-case behavior. (2) It may introduce complexity, duplicated logic, unneeded abstractions, extra dependencies or side effects.

### B–Frage 5 — One Guardrail for AI Refactoring

**Answer:** Run regression/unit tests before and after the change to compare observable results. A formatter, linter and human diff review complement behavioral tests.

### B–Frage 6 — Naming Issues in a JUnit/Mockito Test

**Answer:** Replace implementation-oriented mock variable names with their business roles (`passwordEncoder`, `userRepository`); rename the vague result `modelObject` to `registeredUser`; and give the test a concise behavior-oriented name such as `registersUserUsingSocialSignIn()` (see Worksheet Task 3).

### B–Frage 7 — Extracting a Conversion into a Method

**Correct:** **Yes, in all cases.**

**Why:** A meaningful operation hides the device-units-to-points formula and reduces complexity even if the expression occurs only once.

### B–Frage 8 — Explain the Extraction Choice (2–3 Sentences)

**Exam-ready answer:** The main reason to extract an operation is to reduce complexity and express intent, not simply to eliminate duplication. `DeviceUnitsToPoints()` makes the calculation easy to recognize while hiding its low-level formula. The benefit exists even if the expression appears in only a few places.

### B–Frage 9 — How to Prompt AI for Similar Refactoring

**Exam-ready answer:** Ask the LLM to find repeated or hard-to-understand expressions that benefit from clear, focused operations while preserving behavior and following the style guide. Require meaningful names, simple interfaces and no unnecessary abstractions. Check the result with tests, formatter/linter rules, complexity/duplication checks and a human review before accepting it.

### B–Frage 10 — Report-Calculation Routine Name **[UPDATED]**

**Check TWO options:**

- **Option 3: `ComputeReportTotalsAndOpenOutputFile()` is an adequate name for the routine.** ← **added per your correction**.
- **Option 4: `ComputeReportTotalsAndOpenOutputFile()` is too long and “silly” because of a side effect that can be resolved by splitting the routine.**

**Do not select:** “both names acceptable,” “`ComputeReportTotals()` is an adequate name for current behavior,” or “just renaming the method will fix the problem.”

**Explanation:** The long name accurately describes what the current routine does; at the same time, it exposes a weak design with two responsibilities. A truthful name does not make the design ideal.

### B–Frage 11 — `HandleOutput()` vs. `FormatAndPrintOutput()`

**Correct options: 2, 4, 5.**

- `HandleOutput()` is too vague and should be improved.
- `FormatAndPrintOutput()` is appropriate **if** the method really formats and prints.
- Check whether the weak name signals weak cohesion and whether the operation needs restructuring.

**Incorrect:** both names equally acceptable without review; or the blanket rule that `And`/`Or` is forbidden in any routine name. Such words can **signal** multiple responsibilities, not automatically prove them.

### B–Frage 12 — Splitting a Giant Method into `Part1()`, `Part2()`, ...

**Correct options: 1, 2.** Do not distinguish method names by numbers only; splitting every 15 lines regardless of purpose is poor design. **Incorrect:** claims that a fixed line count produces an optimal operation or that a 10–20-line limit fixes the problem.

### B–Frage 13 — How Long Should Routine Names Be?

**Correct options: 1, 2, 3, 5.**

- Routine names often need more detail than variable names.
- Make names as long as required for clarity.
- Optimize for meaning, not an arbitrary character limit.
- The receiver/class context can reduce necessary name length.

**Incorrect option 4:** method names must always have 9–15 characters.

### B–Frage 14 — Good Method Names **[UPDATED]**

**Correct options: all four — `cos()`, `customerId.Next()`, `printer.IsReady()`, and `pen.CurrentColor()`.**

**Your explicit correction:** **also check `pen.CurrentColor()`**. This property-like name is intelligible because `pen` supplies the context; method naming style may differ across languages and codebases.

### B–Frage 15 — Other Good Method Names

**Correct options: all four** (as marked in the provided quiz screenshot): `PrintDocument()`, `CalcMonthlyRevenues()`, `CheckOrderInfo()`, and `RepaginateDocument()`.

**Why:** All communicate their general task, though a particular project's style standard might prefer more consistent capitalization and expanded abbreviations.

### B–Frage 16 — Method Length / Generative AI (Written Answer)

**Exam-ready answer:** There is no universal correct line count for a function or method. It should be concise enough to understand while performing a cohesive task completely, and its interface should hide implementation complexity rather than expose it. Generative AI can produce large, complicated methods quickly, but this does not change the design rules. Review AI-generated methods using tests, complexity and duplication checks, formatters, linters, and human judgment.

### B–Frage 17 — Review `Sample(int inputVal)` (Written Answer)

**Exam-ready answer:** The method modifies its input parameter, which hides the original value and makes the data flow harder to follow; `Sample` is also a vague name. Use a descriptive method name, keep the parameter unchanged, introduce a result variable and preserve the calculation order (see Worksheet Task 7).

### B–Frage 18 — Improved Program Version

```java
int calculateAdjustedValue(int inputValue) {
    int result = inputValue;

    result = result * CurrentMultiplier(result);
    result = result + CurrentAdder(result);
    // Continue the original omitted calculation steps in the same order.

    return result;
}
```

**Why this is a sketch:** The source includes ellipsis (`...`), so no complete behavior-preserving implementation can be reconstructed beyond the shown lines. A full rewrite would require the missing original operations.

### B–Frage 19 — `validate_detection.py: main()` Metrics

**Input:** cyclomatic complexity **102**, LOC **478**, parameters **0**, nesting depth **1**, return count **9**, variables **116**.

**Exam-ready answer:** These figures suggest a serious maintainability problem: the function is long and has many execution paths, variables and exits, so it is hard to understand, change and test. Review the logic, decompose it into cohesive, intention-revealing operations and preserve behavior using automated tests. Add complexity and duplication checks to prevent the issue from returning.

### B–Frage 20 — `capture.py: main()` Metrics

**Input:** cyclomatic complexity **30**, LOC **228**, parameters **0**, nesting depth **1**, return count **6**, variables **66**.

**Exam-ready answer:** This function is comparatively large and complex; the values suggest mixed responsibilities even though nesting is shallow. Inspect its logical stages, extract cohesive operations and improve naming. Verify unchanged behavior with unit tests and use future metrics as a guardrail.

### B–Frage 21 — `AgentProc.__init__()` Metrics

**Input:** cyclomatic complexity **1**, LOC **17**, parameters **9**, nesting depth **0**, return count **0**, variables **0**.

**Exam-ready answer:** The low complexity and short size do not show a control-flow problem, but nine parameters suggest a potentially difficult interface. Review whether related parameters should be grouped into a meaningful configuration or domain object. Do not automatically refactor without checking real usage and clarity.

### B–Frage 22 — `RollingStats.add()` Metrics

**Input:** cyclomatic complexity **5**, LOC **11**, parameters **2**, nesting depth **1**, return count **0**, variables **1**.

**Exam-ready answer:** The numbers do not indicate an obvious maintainability problem: the method is short, has a simple interface and only modest branching. Review correctness, naming, cohesion and side effects, but do not refactor merely because the metrics are nonzero. Tests and human review should decide whether a change is beneficial.

---

# Part IV — What to Memorize Before the Exam

1. **Goal:** Code should be readable to people/AI tools and maintainable over time; much more code is **read** than written.
2. **Coding conventions** are guidelines; **coding standards** are formally adopted conventions.
3. **Consistency** matters across the whole project; use style guides and automated formatters.
4. **Names:** intention-revealing, meaningful, accurate, searchable, pronounceable; use domain vocabulary; avoid vague names, meaningless numbers and unhelpful abbreviations.
5. **Classes = nouns; operations = verbs** in general; class/receiver context can make operation names shorter; JavaBean accessors use `get`, `set`, `is`.
6. **Comments explain WHY.** Do not repeat obvious code, count comment lines as a goal, or put modification history in comments; keep useful comments up to date.
7. **Bad code + explanations → refactor first.** Extract meaningful operations when it reduces cognitive complexity.
8. **Formatting** communicates control and structure; formatter tools make consistency automatic.
9. **Main reason to create a method:** **reduce complexity**, not necessarily duplication.
10. **Operations:** one purpose, high cohesion, clean/simple interface, deep implementation, no surprising side effects.
11. **Extract `DeviceUnitsToPoints()` even if the expression occurs once** if the abstraction clarifies intent.
12. **No fixed 15-LOC method rule**; never partition into `Part1`, `Part2` solely by line count.
13. **Truthful naming ≠ good design:** `ComputeReportTotalsAndOpenOutputFile()` is an adequate description of current behavior **and** exposes a two-purpose routine worth splitting. **(Quiz Frage 10 correction.)**
14. **`pen.CurrentColor()` is also counted as a good name in this quiz. (Quiz Frage 14 correction.)**
15. **AI guardrails:** explicit prompts/style guides, formatters, linters, type/structural checks, complexity/duplication metrics, tests, human review.
16. **Risk of LLM refactoring:** behavior changes, unnecessary abstraction, duplicate code or side effects.
17. **Metrics are signals, not verdicts:** evaluate complexity, LOC, parameters, returns and variables **together**.
18. **Code review:** prefer intention-revealing names and extraction over explanatory comments; avoid modifying input parameters where a local result is clearer.
19. **Separate computation from output:** calculating a square root and printing it are different operations.
20. **Test the refactoring:** especially calculations, branch selection, input edge cases and preserved APIs.

**Final rule of thumb:** *Make purpose explicit, hide details behind meaningful cohesive operations, preserve behavior, and use automated checks plus thoughtful human review—especially for AI-generated code.*

---

## Source and accuracy notes

- Lecture summary paraphrases the two supplied PDF slide decks; the original worksheet contains **8 named tasks**, some with subquestions, and the supplied screenshots contain **two self-evaluation question groups (5 and 22)**.
- The worksheet examples come from Java, Python, Ruby and pseudocode. Snippets shown under **“illustrative,” “sketch,” or “reworked”** are teaching examples rather than verified copies of complete projects.
- The first Python example refers to a mapping `i` not defined in the excerpt, and the original `Sample(...)` function contains an ellipsis; their missing behavior cannot be inferred.
- **Quiz updates requested by the user:** add *"`ComputeReportTotalsAndOpenOutputFile()` is an adequate name"* to **B–Frage 10**, and add `pen.CurrentColor()` to **B–Frage 14**.
