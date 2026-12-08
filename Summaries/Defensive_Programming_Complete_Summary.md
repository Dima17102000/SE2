# Defensive Programming — Complete Lecture Summary, Worksheet & Self-Evaluation Quiz

**Chapter 3 · Software Engineering — exam preparation**  
**Materials used:** `defensive_programming1.pdf` (*Introduction, Input Validation, and Error Handling*, 14 slides) and `defensive_programming2.pdf` (*Exceptions, AI Components, and Use in Production*, 18 slides), from `03 Defensive Programming-20261016(5).zip`; `defensive programming worksheet(2).pdf` (7 pages); your completed worksheet screenshots and five self-evaluation quiz screenshots.  
**Purpose:** A complete, **English-language** study guide following the same four-part structure as your Chapter 1 and Chapter 2 summaries: lecture → all worksheet tasks → all quiz questions → exam revision.  
**Notation:** **True / False** refers to the quiz's expected interpretation; **Good / Bad** refers to recommended engineering practice. The code marked *your submitted answer* is preserved as supplied. Other snippets are teaching examples, not verbatim lecture code.

---

# Part I — Lecture Summary

## 1. What Is Defensive Programming? (Lecture 1, slides 2–3)

**Defensive programming** is writing software on the assumption that **inputs, dependencies, other components, and future modifications can cause problems**. A defensive routine handles invalid data from its caller without behaving unpredictably or corrupting the wider system.

- **Anticipate errors**, including mistakes made by other routines, users, external services, and generated code.
- **Check expectations at boundaries** before the input can affect important computations or state.
- **Handle expected failures explicitly**, choosing how to recover or report them.
- **Protect correctness and invariants**: do not continue with fabricated data when wrong results could be dangerous.
- **Balance strictness and continuity** according to the application's purpose.

**Exam sentence:** *Defensive programming anticipates invalid inputs and exceptional situations and handles them in ways appropriate to the system's correctness, safety, and robustness requirements.*

## 2. Beyond “Garbage In, Garbage Out” (Lecture 1, slides 3–6)

**GIGO** means *Garbage In, Garbage Out*: invalid input can yield invalid output. The lecture argues that this is **not good enough for production software**. It introduces three alternatives:

| Strategy | Meaning | When appropriate |
|---|---|---|
| **Garbage in, nothing out** | Ignore or reject the invalid sample without producing a normal result. | A corrupt noncritical sensor sample can be discarded. |
| **Garbage in, error message out** | Reject the bad input and explain the failure. | An invalid user form produces a helpful error. |
| **No garbage allowed in** | Validate before processing; keep asking or reject the request until the input satisfies the contract. | Entering a strictly positive integer or validating a critical API request. |

**Lecture example (concept):** an input value is a valid sensor reading only if it is numeric and within −50…150 °C. The following illustrates the three responses:

```python
# 1: Garbage in, nothing out
if isinstance(reading, (int, float)) and -50 <= reading <= 150:
    process(reading)
# Otherwise, ignore the value.

# 2: Garbage in, error message out
if not isinstance(reading, (int, float)) or not -50 <= reading <= 150:
    print("Invalid sensor reading")

# 3: No garbage allowed in: reject until a valid value is received
while True:
    raw = input("Enter a positive integer: ")
    if raw.isdigit() and int(raw) > 0:
        break
    print("Input must be a positive integer")
```

**Key distinction:** rejecting input, reporting an error, and substituting a fallback are **different policies**. Choose based on the damage caused by a wrong result.

## 3. Protecting Programs from Invalid Inputs (Worksheet Task 1; Lecture 1, slides 3–6)

The worksheet broadens the lecture's input-validation examples into several techniques:

| Technique | What it does | Example / limitation |
|---|---|---|
| **Input validation** | Checks whether data meets expected rules. | Type, range (`18–99`), length (`3–12`), format. |
| **Sanitization** | Removes or escapes harmful content for a specific output context. | Appropriate HTML escaping; does not replace SQL parameterization. |
| **Input normalization** | Converts alternative representations into a consistent format. | Trimming whitespace or normalizing letter case when appropriate. |
| **Robust error handling** | Responds to invalid data in a predictable, controlled way. | Validation error with a safe message rather than a crash. |
| **Obfuscation** | Makes code/data harder to reverse-engineer. | **Not an input-validation technique.** |

**Practical distinction:** validation checks **whether input is allowed**; normalization makes its **representation consistent**; sanitization/encoding prevents **harm in a particular context**; error handling deals with **rejected or failed operations**. Normalization should not silently change meaning (for example, case-sensitive identifiers).

**Server vs. client:** **Server-side validation is essential** because the server cannot trust requests from browsers or other clients. **Client-side validation is a useful addition** for immediate user feedback, but is bypassable. The worksheet accepts **“Server-side validation is a must; client-side validation is a plus”** and **“If possible, do both.”**

### JBoss/Bean Validation annotations (Worksheet 1b)

```java
@Size(min = 3, max = 12)
private String name;

@Pattern(regexp = "...", message = "Bad email")
private String email;

@Min(18)
@Max(99)
private Integer age;
```

- `@Size`: checks the length of the name.
- `@Pattern`: checks the email against a regular expression.
- `@Min` / `@Max`: check the numeric age range.
- Such annotations are **declarative validation rules**, not Java `assert` statements.

**Technical caveat:** In typical Bean Validation, `@Size`, `@Pattern`, `@Min` and `@Max` do **not themselves reject `null`**. Add `@NotNull` or `@NotBlank` when required, and ensure the application actually **invokes validation**. A regular expression cannot guarantee that an email address exists or is deliverable.

## 4. Error-Handling Techniques — All Options (Lecture 1, slides 7–10)

The lecture asks: **How should software handle errors that are expected to occur?** Choose between local recovery and surfacing the error according to whether the program can still preserve **correctness, invariants, and user trust**. When uncertain, prefer not to continue.

| Technique | Definition | Suitable example |
|---|---|---|
| **Return a neutral value** | Return a value known to be harmless in the given context. | Empty string for optional display text; zero only if semantically safe. |
| **Substitute next valid data** | Skip a bad record and read the next valid one. | A high-frequency stream with a corrupted sample. |
| **Reuse previous valid answer** | Return the last trustworthy reading. | A thermometer misses one sample; a game reuses the last color. |
| **Use closest legal value** | Clamp to an allowed boundary. | Negative string length becomes zero, if the contract permits. |
| **Log a warning** | Record an anomaly for later investigation. | A few invalid readings are logged. |
| **Return an error code** | Return a designated status such as `E_ERROR`. | A low-level API that specifies error codes. |
| **Call an error-handling routine** | Delegate response to a dedicated component. | Central error reporter. |
| **Display an error message** | Notify the relevant user/developer. | Invalid form input gets useful feedback. |
| **Handle locally** | Recover at the point where enough information is available. | Retry an intermittent, idempotent operation. |
| **Shut down / stop** | Do not continue when safety/correctness cannot be assured. | Safety-critical robotic movement on invalid input. |

**Important:** A “neutral” value is neutral **only if it does not conceal a dangerous wrong answer**. For example, silently replacing a failed database constraint with `TRUE` is not safe.

### Small practical examples

```python
# Robustness-first: preserve the last valid noncritical reading
if valid_reading(new_reading):
    last_valid_reading = new_reading
else:
    log_warning("Invalid sensor measurement")
return last_valid_reading
```

```java
// Correctness-first: do not proceed with an unsafe operation
if (!isValidSensorData(sensorData)) {
    stopRoboticArmSafely();
    throw new InvalidSensorDataException();
}
```

## 5. Robustness vs. Correctness (Lecture 1, slide 11)

The lecture presents a **deliberate trade-off**:

| Quality | Lecture's emphasis | Typical policy |
|---|---|---|
| **Correctness** | *Never return an inaccurate result.* No result is preferable to a false result. | Reject uncertain X-ray data; stop a robotic arm when data is invalid. |
| **Robustness** | *Try to keep the program running*, sometimes with an approximate or substitute result. | Use a previous sensor value; use a safe color in a game. |

**Safety-critical applications** (medical data, machines next to humans) generally favor **correctness and safety**. **Consumer applications** (graphics, noncritical measurements) often favor **robustness and graceful degradation**.

**Avoid a common mistake:** Correctness-first does not mean “crash unpredictably.” It means **fail safely** instead of pretending the result is trustworthy. Robustness-first does not mean “silently ignore every error.”

## 6. Exceptions: Purpose, `try`/`catch`/`finally` (Lecture 2, slides 2–4)

An **exception** is a mechanism for passing a failure or exceptional event to a caller when the current operation **cannot sensibly handle it**. Instead of forcing ordinary code to check many status codes, exceptions can move error handling into a separate control path.

```java
try (BufferedReader reader = new BufferedReader(new FileReader("example.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (FileNotFoundException error) {
    System.err.println("File not found");
} catch (IOException error) {
    System.err.println("Unable to read file");
}
```

This is a *cleaned-up teaching version* of the lecture's file-reading example. In the slides, `finally` explicitly closes a `BufferedReader`; modern **try-with-resources** performs cleanup automatically.

| Element | Role |
|---|---|
| `try` | Executes the potentially failing operation. |
| `throw` | Signals a failure that the current code cannot resolve. |
| `catch` | Handles a matching exception. More specific catches should precede general ones. |
| `finally` | Runs cleanup whether execution succeeds or fails. |
| **Propagation** | A failure travels to higher-level code if it is not handled locally. |
| **Custom exception** | Expresses a meaningful domain-specific failure (e.g., `InsufficientBalanceException`). |

**Exam sentence:** *Exceptions separate exceptional error handling from the main execution path and allow errors to be handled at a suitable abstraction level.*

## 7. Exception-Handling Guidelines (Lecture 2, slides 5–7; Worksheet Task 3)

The lecture's rules, expanded by the worksheet's best-practice checklist:

1. **Use exceptions for errors that should not be ignored.** Throw only for genuinely exceptional conditions, not ordinary control flow.
2. **Handle an error locally when possible**, but do not swallow an error that cannot be recovered from.
3. **Catch the specific exception type** (`IOException`, a domain exception) instead of always catching the broad base `Exception`.
4. **Catch at the appropriate level.** A local routine should handle what it understands; otherwise let the exception propagate to a capable layer.
5. **Keep the abstraction level consistent.** An `Employee.getTaxId()` API should not expose an unrelated file-format exception like `EOFException` if a domain error would be meaningful.
6. **Never leave an empty catch block** without a strong, explicit justification.
7. **Provide meaningful, non-sensitive messages**; protect passwords, tokens and private internal state.
8. **Know library exceptions**, standardize the project policy, and consider centralized reporting.
9. **Log errors responsibly** with enough diagnostics, but not secret values; avoid duplicate/noisy logging at multiple layers.
10. **Use meaningful custom exception types** and hierarchies when the application needs them.
11. **Test exception paths**, including failed operations and cleanup.
12. **Consider alternatives** such as result/status types for ordinary, expected outcomes.

### Bad vs. good error handling

```java
// Bad: failure is silently ignored
try {
    updateAccount();
} catch (Exception ignored) {
}

// Better: catch the relevant failure, react or propagate
try {
    updateAccount();
} catch (AccountStorageException error) {
    logger.error("Unable to update account", error);
    throw error;
}
```

**Nuance:** The lecture cautions against throwing exceptions from constructors/destructors unless handled appropriately. Java has no C++-style destructors; for Java, think in terms of constructors and resource cleanup.

## 8. Why Use Exceptions Instead of Deep Error-Code Nesting? (Worksheet Task 2; Lecture 2, slides 3–7)

The worksheet uses a three-step delete operation: delete a page, delete its registry reference, and delete a configuration key. The **error-code version** nests three `if` statements and repeatedly compares the result to `E_OK`. The main flow becomes difficult to see.

```java
// Before: nested error-code checks
if (deletePage(page) == E_OK) {
    if (registry.deleteReference(page.name) == E_OK) {
        if (configKeys.deleteKey(page.name.makeKey()) == E_OK) {
            logger.log("page deleted");
        } else {
            logger.log("configKey not deleted");
        }
    } else {
        logger.log("deleteReference from registry failed");
    }
} else {
    logger.log("delete failed");
    return E_ERROR;
}
```

A refactoring **if the lower-level APIs are redesigned to throw specific exceptions**:

```java
try {
    deletePage(page);
    registry.deleteReference(page.name);
    configKeys.deleteKey(page.name.makeKey());
    logger.log("page deleted");
} catch (DeletePageException error) {
    logger.log("delete failed");
} catch (DeleteReferenceException error) {
    logger.log("deleteReference from registry failed");
} catch (DeleteKeyException error) {
    logger.log("configKey not deleted");
}
```

**Why clearer:** the successful sequence is visible top-to-bottom, and specific `catch` clauses describe failures. **Important behavior warning:** Merely replacing the caller's code does not make `E_OK`-returning functions throw. The functions or adapters must implement that contract. The original snippet returns `E_ERROR` for the first failure only; removing this return may also change the caller's behavior. If partial deletions are unacceptable, consider transaction/rollback/compensation separately.

## 9. Defensive Programming for Runtime AI Components (Lecture 2, slides 8–11)

The lecture treats runtime AI components as **unreliable dependencies**, whether they are LLM APIs, tool-using agents, classical ML models, or RL policies/planners.

**Expected failure modes:** stochastic variation between runs or model versions; unsafe/policy-violating outputs and tool actions; out-of-distribution (**OOD**) inputs; network latency, timeouts, service rate limits, and quotas.

**Core strategy:** define and enforce **preconditions and postconditions** at strict boundaries, validate both inputs and outputs, restrict tool permissions, and provide safe fallbacks.

```text
Untrusted user input / external data
       ↓  validate type, shape, size, constraints
AI component / LLM / agent
       ↓  validate structured output, permissions, policy, facts
Decision gate: high confidence → apply; medium → confirm;
               low confidence → fallback / human review / block
       ↓
Safe application action (with logging and monitoring)
```

**Correctness-first AI context:** if confidence is low or policy/OOD checks fail, **block/defer** the action; prefer deterministic rules or human approval for impactful actions.  
**Robustness-first AI context:** offer an approximate, clearly labeled answer with an explicit **confirm/apply** step where appropriate.

**Remember:** a syntactically valid output is **not necessarily correct, authorized or safe**. AI-generated SQL, code, URLs and tool arguments should be treated as untrusted external input.

## 10. Defensive Programming in Production (Lecture 2, slides 12–15)

Development and production can handle anomalies differently:

- **During development:** make unexpected situations conspicuous (diagnostics, assertions, failing tests).
- **In production:** handle significant failures safely and log actionable information instead of producing a mysterious hard crash.
- **Remove or disable debugging aids** not intended for production using build tools, version control, or compile-time conditions.
- **Keep checks for important errors**; remove trivial, noisy checks and code that causes avoidable hard crashes.
- **Preserve graceful failure paths**, meaningful logs and user-friendly error messages.

```c
#define DEBUG

#if defined(DEBUG)
    /* Development-only diagnostic code */
#endif
```

The slide also mentions build tools such as **Gradle, Ant and Make** as ways to exclude debugging helpers.

**Be defensive about defensive programming:** excessive checks, misleading fallbacks, fragile retries or verbose error disclosure can make a system worse. Keep the checks that protect **important assumptions**.

## 11. Defensive Programming and Security (Worksheet Task 5)

Defensive programming helps prevent **security issues and vulnerabilities** by checking untrusted input, handling failures, protecting data and avoiding information leaks.

- **Validate and sanitize inputs** in context: the worksheet mentions buffer overflows, SQL/HTML injection and integer overflows.
- **Handle error codes and exceptions** instead of ignoring failed critical operations.
- **Stay stable and resilient** when encountering unforeseen conditions.
- **Protect sensitive information:** error messages for users should not disclose credentials, internal database schemas or stack traces.
- **Log enough for debugging** while applying access controls and data minimization.

**Exam distinction:** an informative error message tells users *what they can do next*; it does **not** publish secrets or internal implementation details.

---

# Part II — Complete Worksheet (All Tasks 1–6)

## Worksheet Task 1a — Protecting Programs from Invalid Inputs

**Question:** Which practices protect a program from invalid inputs? Five alternatives are given.

| Option | Answer | Reason |
|---|---|---|
| **Sanitization** | **True** | Removes/escapes harmful content in the appropriate context. |
| **Obfuscation** | **False** | Obscures implementation; it does not check whether inputs are valid. |
| **Input validation** | **True** | Enforces type, format, range and length constraints. |
| **Robust error handling** | **True** | Rejects bad input safely and supplies useful, non-sensitive feedback. |
| **Input normalization** | **True** | Makes accepted input formats consistent when suitable. |

**Correct choices: 1, 3, 4, 5.** The submitted worksheet screenshot shows the same selection.

## Worksheet Task 1b — JBoss Field Validation (1–2 Sentences, up to 50 Words)

**Question:** Are `@Size`, `@Pattern`, `@Min` and `@Max` relevant to invalid-input protection?

**Your submitted answer, matching the screenshot:**

> Yes. The annotations validate input by restricting the permitted length, format, and numerical range of the fields. This is an effective defensive programming method because invalid data can be detected before further processing, reducing errors and ensuring that only values satisfying predefined constraints are accepted by the application during execution.

**Explanation:** `@Size(min=3,max=12)` constrains the name; `@Pattern(...)` constrains email format; `@Min(18)` and `@Max(99)` constrain age. The approach is **server-side declarative validation** when validation is invoked.

**Exam caveat:** the annotation example does not, by itself, enforce non-null fields. This does not change the intended worksheet answer but matters in real Java applications.

## Worksheet Task 1c — Client-Side vs. Server-Side Validation

| Statement | Correct? | Why |
|---|---|---|
| Client-side validation is a must; server-side is a plus. | **False** | Requests can bypass the browser. |
| **Server-side validation is a must; client-side is a plus.** | **True** | The server must distrust client-provided values. |
| Neither kind is helpful. | **False** | Both can reject malformed input. |
| **If possible, do both.** | **True** | Combine usability with enforcement. |

**Correct choices: 2 and 4.**

## Worksheet Task 1d — Client-Side and Server-Side Validation Code

**Your submitted answer, reproduced:**

**Client-side validation (HTML):**

```html
<form id="userForm" action="/register" method="post">
    <input
        type="text"
        name="name"
        minlength="3"
        maxlength="12"
        required
    >

    <input
        type="email"
        name="email"
        required
    >

    <input
        type="number"
        name="age"
        min="18"
        max="99"
        required
    >

    <button type="submit">Submit</button>
</form>
```

**Server-side validation (Java):**

```java
public void registerUser(String name, String email, int age) {

    if (name == null || name.length() < 3 || name.length() > 12) {
        throw new IllegalArgumentException("Invalid name");
    }

    if (email == null || !email.contains("@")) {
        throw new IllegalArgumentException("Invalid email");
    }

    if (age < 18 || age > 99) {
        throw new IllegalArgumentException("Invalid age");
    }

    // Process and store user data
}
```

**What it demonstrates:** client-side constraints (`required`, `minlength`, `maxlength`, `type="email"`, `min` and `max`) provide fast browser feedback. The Java code re-checks length, rudimentary email format and age **on the trusted side**; a malicious caller cannot bypass those server checks merely by editing HTML.

**Technical note:** `email.contains("@")` is **only a minimal example**, not a complete email validation rule. For production, use an appropriate validator, length limits and an API-layer validation boundary; HTML validation alone never guarantees security.

## Worksheet Task 2 — Error Handling: Replace Nested Error Codes

**Question:** How can we avoid mixing error-code checks with the main logic of the page/registry/config-key deletion sequence?

**Expected improvement:** replace nested `E_OK` conditions with **specific exceptions** (`DeletePageException`, `DeleteReferenceException`, `DeleteKeyException`), assuming the lower layers throw them. See the full before/after examples in **Part I §8**.

**Submitted result (core):**

```java
try {
    deletePage(page);
    registry.deleteReference(page.name);
    configKeys.deleteKey(page.name.makeKey());

    logger.log("page deleted");
} catch (DeletePageException error) {
    logger.log("delete failed");
} catch (DeleteReferenceException error) {
    logger.log("deleteReference from registry failed");
} catch (DeleteKeyException error) {
    logger.log("configKey not deleted");
}
```

**Why this is better:** the normal successful path is simple; the specific exception handlers express separate failure cases. **What to verify:** lower-level methods must genuinely throw these exceptions, and the caller's error-return/partial-update behavior must be defined rather than accidentally changed.

## Worksheet Task 3 — Exception-Handling Best Practices (All 12 Statements)

| # | Statement (shortened faithfully) | Answer | Reason |
|---|---|---|---|
| 1 | Always catch broad `Exception`. | **False** | May mask unrelated problems and prevent targeted recovery. |
| 2 | **Identify and handle specific exceptions.** | **True** | Different failures can require different actions. |
| 3 | **Catch at the appropriate level.** | **True** | Handle where the code has enough context to recover. |
| 4 | **Provide meaningful, safe error messages.** | **True** | Helps the user and developer without exposing secrets. |
| 5 | Leave empty catch blocks when no action is needed. | **False** | Silently suppresses failures. |
| 6 | **Avoid generic catches unless necessary.** | **True** | Specific handling makes failure paths clear. |
| 7 | Suppress noncritical exceptions for smooth UX. | **False** | Blind suppression hides defects and data loss. |
| 8 | **Log exceptions and relevant diagnostics.** | **True** | Supports debugging and recurring-issue analysis. |
| 9 | **Consider exception propagation.** | **True** | A higher-level handler may be better equipped to respond. |
| 10 | **Use hierarchies and custom exceptions.** | **True** | Domain types make errors actionable. |
| 11 | Log passwords/personal data to help debugging. | **False** | Creates security and privacy risks. |
| 12 | **Test exception-handling paths.** | **True** | Ensures cleanup, failure reporting and behavior work. |

**Correct choices: 2, 3, 4, 6, 8, 9, 10, 12.**

## Worksheet Task 4 — Correctness vs. Robustness in Four Scenarios

**Instructions:** For each scenario, choose a defensive programming approach and explain it in one or two sentences (maximum 40 words). The answers below reflect your completed worksheet.

### 4a. X-ray imaging for cancer patients

**Preference: Correctness over robustness.**

> Because the routine displays X-ray data for cancer patients, invalid input should be rejected or produce no result. Showing potentially inaccurate medical information could be dangerous, so continuing with uncertain data is not appropriate.

**Reason:** a bad image may mislead clinical decisions; fail visibly and safely rather than invent data.

### 4b. Thermometer: 100 readings per second

**Preference: Robustness.**

> If the thermometer occasionally produces an invalid reading while measuring 100 times per second, the program can return the previous valid reading. This keeps the system operating smoothly without overreacting to a small number of faulty measurements.

**Reason:** high-frequency data often tolerates a few lost readings; a last-known-good sample can be an acceptable fallback when clearly treated as stale.

### 4c. Invalid color in a video game

**Preference: Robustness.**

> If a video game receives an invalid color value, the drawing routine can reuse the previous valid color or substitute a safe default. Continuing operation is preferable because an incorrect color is not critical to the application overall.

**Reason:** minor rendering issues do not justify a complete application shutdown.

### 4d. Robotic arm close to a human

**Preference: Correctness and safety over robustness.**

> If a robotic arm working closely with a human receives invalid input, it should stop or enter a safe state. Continuing with uncertain data could cause dangerous movements and put the nearby person at serious risk.

**Reason:** unsafe motion is not an acceptable fallback.

## Worksheet Task 5 — Defensive Programming and Security (Fill-in)

**Use these nine phrases exactly once, in the worksheet's original order:**

1. **security issues and vulnerabilities**
2. **protect sensitive information**
3. **validating and sanitizing user input**
4. **input validation and handling**
5. **checking error-return codes and handling errors gracefully**
6. **exception-handling mechanisms**
7. **stable and resilient to unforeseen circumstances**
8. **informative error messages**
9. **error messages**

**Completed text (worksheet wording reconstructed around the blanks):**

> Defensive programming practices play a crucial role in enhancing the security of software applications. By proactively addressing potential **security issues and vulnerabilities**, defensive programming helps prevent security breaches and **protect sensitive information**.
>
> Defensive programming involves **validating and sanitizing user input** to ensure it does not contain malicious or unexpected data. By implementing proper **input validation and handling**, the application can defend against common attack vectors and protect against unauthorized access or manipulation of data.
>
> Defensive programming emphasizes the importance of **checking error-return codes and handling errors gracefully**. This prevents vulnerabilities from ignored failures.
>
> Defensive programming encourages **exception-handling mechanisms** to catch and handle unexpected errors. This helps the application remain **stable and resilient to unforeseen circumstances**.
>
> Defensive programming promotes providing **informative error messages** to developers for debugging, while avoiding details useful to an attacker. **Error messages** must not reveal credentials, database schema or other sensitive internal information.

**Exam connection:** security is not just input filtering; it also requires robust failure handling, correct reporting and protecting confidential information.

## Worksheet Task 6 — AI-Generated Invalid PostgreSQL `CHECK` Constraint

**Source studied in the worksheet:** the supplied appendix describing Claude Code issue `anthropics/claude-code#10516` (pages 5–7). The reported code generated `CHECK` constraints that contain `SELECT` subqueries; PostgreSQL rejected them during table creation/deployment with the error **`cannot use subquery in check constraint`**.

### What went wrong?

- **Precondition violation:** the generated SQL did not respect PostgreSQL's rules for `CHECK` constraints.
- **Missing input validation / hard gate:** generated SQL should be treated as untrusted input to the DB and checked before deployment.
- **Late failure:** the database reported the error at deployment rather than a domain-appropriate, earlier validation stage.
- **Correctness-first lesson:** reject an invalid schema migration instead of silently altering constraints just to make it deploy.

**Invalid pattern from the worksheet (simplified):**

```sql
-- INVALID in PostgreSQL: SELECT subquery inside CHECK
CREATE TABLE example (
    value integer,
    CONSTRAINT invalid_rule CHECK (
        (SELECT count(*) FROM other_table) > 0
    )
);
```

**Better approach in this case:** enforce rules that require cross-table lookups in **properly validated application logic or a suitable database-side mechanism** rather than generating unsupported `CHECK` subqueries. Test migrations against a PostgreSQL instance or a valid SQL parser, and make invalid output fail CI before deployment.

### All Seven Worksheet Statements

| # | Statement | Answer | Explanation |
|---|---|---|---|
| 1 | Model produced “garbage out” by ignoring PostgreSQL preconditions. | **True** | Generated DDL used unsupported `CHECK` subqueries. |
| 2 | Missing “no garbage allowed in”: generated SQL was not validated before reaching deployment. | **True** | An earlier validation gate could have rejected it. |
| 3 | Failure surfaced early as a domain `NotSupportedFeatureError`. | **False** | The reported failure was a database/deployment error. |
| 4 | Failure occurred late at deployment rather than generation/validation. | **True** | Late defects cost more to diagnose and correct. |
| 5 | Critical migrations should be correctness-first; “no result” beats invalid DDL. | **True** | Do not deploy a fake or nonfunctional schema. |
| 6 | Lack of hard gates: AI output treated as ready to execute. | **True** | Model output needs validation before execution. |
| 7 | Substitute `TRUE`/empty constraints to continue without affecting correctness. | **False** | Removes safeguards and silently changes database semantics. |

**Correct choices: 1, 2, 4, 5, 6.**  
**One-line exam answer:** *Validate AI-generated code against the real target system's preconditions and block incorrect output before it reaches a critical deployment step.*

---
# Part III — Complete Self-Evaluation Quiz (Questions 1–5)

The screenshots show five **Defensive Programming** self-evaluation questions; this part records **every option**, including the unchecked ones, and explains why each is correct or incorrect. The answers are consistent with the full-score selections displayed in the uploaded screenshots.

## Quiz Frage 1 — JBoss Input Validation Annotations

**Code context:** A `UserBean` uses `@Size(min=3,max=12)`, `@Pattern(...)` for email, and `@Min(18)` / `@Max(99)` for age.

| Option | Statement (faithful summary) | Answer | Why |
|---|---|---|---|
| **a** | This code offers strong **Web server-side input validation** with annotations. | **True** | Declarative constraints enforce the intended length, format and range when evaluated on the server. |
| **b** | Do these checks **only client-side** because the server would just duplicate them. | **False** | Client code and submitted requests can be modified or bypassed; the server must validate. |
| **c** | The example uses **assertions** for defensive programming. | **False** | `@Size`, `@Pattern`, `@Min`, `@Max` are **Bean Validation annotations**, not Java `assert`. |
| **d** | Checking client-provided input server-side is a must; client-side validation adds responsiveness. | **True** | Enforce trust boundaries on the server; use the client for fast feedback. |

**Correct choices: a and d.**  
**Lecture connection:** Lecture 1, slides **3–6** (reject bad input); worksheet Task **1b–1d** (annotations and server/client validation).

**Know the difference:**

```java
// Java assertion: generally a development-time invariant check
assert balance >= 0;

// Bean Validation: a declared constraint, evaluated by the validation framework
@Min(18)
private Integer age;
```

An `assert` can be disabled in typical Java execution; it must **not** be the only protection of an untrusted web request.

## Quiz Frage 2 — “Execution Should Never Reach Here”

**Original sketch:**

```java
void foo() {
    for (...) {
        if (...) {
            return;
        }
    }
    // Execution should never reach this point!!!
}
```

A comment expressing a supposedly impossible condition is **not a runtime guarantee**. If execution actually reaches that line, the program just continues unless there is an explicit check.

| Option | Statement (faithful summary) | Answer | Why |
|---|---|---|---|
| **a** | Replace the comment with `assert false;` to catch an unreachable path. | **True** | In development with assertions enabled, it detects a violated assumption. |
| **b** | Replace the comment with a meaningful exception, e.g. `AssertionError`. | **True** | A thrown error makes the violation observable even if Java assertions are disabled. |
| **c** | A stronger improvement may be to **restructure the code** so this path is unambiguously unreachable and no comment/assertion is needed. | **True** | Fix the confusing control flow instead of compensating for it with comments. |
| **d** | The original structure is already good defensive programming merely because of the comment. | **False** | A comment never enforces a requirement. |

**Correct choices: a, b, c.**  
**Lecture connection:** Lecture 2, slides **5–7** (failures that should not be ignored; handling exceptions), **13–15** (development/production diagnostics).

**Illustrative guard:**

```java
throw new AssertionError("Unexpected control-flow path");
```

**Important distinction:** `assert false;` only works when assertions are enabled (`java -ea`). An explicit throw does not depend on that switch. However, **the best solution may be refactoring**, when the unexpected path reflects confused structure.

## Quiz Frage 3 — `withdraw(int amount)` and Error Codes

**Original Java example:**

```java
int withdraw(int amount) {
    if (amount > balance) {
        return -1;
    } else {
        balance -= amount;
        return 0;
    }
}
```

**What happens:** The method subtracts the requested amount from the balance if sufficient funds exist. It returns a **status code** (`-1` = insufficient balance; `0` = success), **not** the resulting account balance.

| Option | Statement (faithful summary) | Answer | Why |
|---|---|---|---|
| **a** | Exceptions can remove repeated error-code checks from calling code. | **True** | Normal calls need not be nested among many `if (status == ...)` branches. |
| **b** | Error codes are preferable because they separate abnormal and normal paths more clearly than exceptions. | **False** | In this example the status value forces the caller to check an error code; exceptions give a separate failure path. |
| **c** | The method returns the **balance after withdrawal**. | **False** | It returns `0` or `-1`; neither is the updated balance. |
| **d** | This is an error-handling technique; a specific exception such as a balance exception could improve it. | **True** | A domain-specific error can describe why the operation failed. |
| **e** | Error codes signal that a withdrawal failed. | **True** | `-1` is the failure code in the example. |

**Correct choices: a, d, e.**  
**Lecture connection:** Lecture 1, slide **10** (return an error code); Lecture 2, slides **3–7** (use exceptions appropriately).

### More expressive alternative

```java
void withdraw(int amount) {
    if (amount > balance) {
        throw new InsufficientBalanceException("Insufficient balance");
    }
    balance -= amount;
}
```

**Design warning:** This is a **redesign of the error-reporting contract**, not a purely behavior-preserving replacement. Both client code and tests must be adapted. The quiz is comparing approaches, not asking you to preserve the old status API exactly.

## Quiz Frage 4 — Weather-Station Sensor (Every 0.01 Seconds)

**Scenario:** An edge device reads a weather-station sensor **100 times per second**. On rare occasions, it receives an invalid value.

| Option | Defensive technique | Answer | Why |
|---|---|---|---|
| **a** | Shut down. | **False** | Disproportionate response to an occasional, noncritical bad sample. |
| **b** | **Log a warning message to a file.** | **True** | Records the anomaly without necessarily interrupting service. |
| **c** | **Substitute the next piece of valid data.** | **True** | Can skip a corrupt sample in a rapid stream and continue with reliable readings. |
| **d** | Exception (as the proposed response). | **False** | An exception for every occasional invalid sample is not the favored strategy here. |
| **e** | Stop all action immediately. | **False** | The system can tolerate an isolated bad measurement in this context. |
| **f** | Reset all values to factory defaults and resume. | **False** | Throws away trustworthy state unnecessarily. |
| **g** | Return an arbitrary “neutral value.” | **False** | A plausible but invented sensor reading can be misleading. |

**Correct choices: b and c.**  
**Lecture connection:** Lecture 1, slides **8–10**, especially **“substitute the next piece of valid data”** and **“log a warning message to a file.”**

**Do not mix up two related examples:** Worksheet Task 4b allows **reusing the previous valid reading**; this particular quiz offers **substituting the next valid reading** as a selectable strategy. Both appear among the lecture's error-handling options and can be appropriate for a noncritical stream.

## Quiz Frage 5 — Bad CSS Font in a Browser

**Scenario:** An HTML rendering function receives an invalid font value in a CSS style.

| Option | Defensive technique | Answer | Why |
|---|---|---|---|
| **a** | Shut down. | **False** | An invalid font should not crash the entire browser. |
| **b** | **Neutral value.** | **True** | Fall back to a safe default/generic font that permits rendering. |
| **c** | Reset every value to factory defaults. | **False** | Too invasive for a single bad font setting. |
| **d** | Substitute the next valid data item. | **False** | Font selection is not this type of sampled data stream. |
| **e** | Throw an exception as the preferred user-facing recovery. | **False** | A noncritical style issue should degrade gracefully. |
| **f** | Stop all action immediately. | **False** | Unnecessary disruption of the page display. |
| **g** | **Log a warning message to a file.** | **True** | Can make the invalid style diagnosable while the browser keeps working. |

**Correct choices: b and g.**  
**Lecture connection:** Lecture 1, slides **8–10** (neutral value, logging); slide **11** (consumer applications often prioritize robustness).

**Example:** If CSS requests an unsupported font, use an appropriate fallback such as `sans-serif` while recording a diagnostic. A user should still be able to read the page.

---

# Part IV — What to Memorize Before the Exam

## 1. The Fundamental Vocabulary

| Term | Exam-ready meaning |
|---|---|
| **Defensive programming** | Anticipating errors and invalid inputs and reacting safely. |
| **Precondition** | Requirement that must hold before an operation starts. |
| **Postcondition** | Requirement that must hold after successful completion. |
| **Invariant** | Condition that must remain true as the program operates. |
| **GIGO** | Bad input can lead to bad output; not an adequate production policy. |
| **Validation** | Check input against declared rules. |
| **Sanitization / encoding** | Make data safe for its target context. |
| **Normalization** | Convert alternative representations to one consistent form. |
| **Obfuscation** | Make code harder to understand; not input validation. |
| **Robustness** | Keep operating under difficult/unexpected conditions where safe. |
| **Correctness** | Prefer no answer to a wrong answer when result accuracy matters. |
| **Neutral value** | A safe fallback with no damaging semantic effect in context. |
| **Error code** | Explicit return value indicating success or failure. |
| **Exception** | Explicit mechanism to signal an exceptional condition to callers. |
| **Propagation** | Passing an exception to an outer handler. |
| **Custom exception** | Domain-specific error type such as `InsufficientBalanceException`. |
| **Assertion** | Development-time check of an assumption; may be disabled in Java. |
| **Client-side validation** | Browser/UI checks for quick feedback, bypassable. |
| **Server-side validation** | Trusted-side enforcement for untrusted inputs; essential. |
| **OOD** | Out-of-distribution input unfamiliar to a model's training regime. |
| **Fallback** | A predefined safe alternative when a component fails. |
| **Quality gate / hard gate** | A check that blocks unsafe or invalid changes before the next stage. |
| **Graceful degradation** | Continue with reduced but acceptable functionality rather than fail unnecessarily. |

## 2. Correctness vs. Robustness — Decision Table

| Situation | Preferred answer | Reason |
|---|---|---|
| Medical X-ray visualization | **Correctness** | A wrong image may be dangerous. |
| Robotic arm near humans | **Correctness / safety** | Stop or enter a safe state on invalid data. |
| Thermometer (rare bad sample) | **Robustness** | Reuse/skip samples when allowed, possibly log. |
| Video-game drawing color | **Robustness** | Reuse last color / safe default. |
| Browser receives bad CSS font | **Robustness** | Default font + warning, keep rendering. |
| Database migration generated by AI | **Correctness** | Reject invalid DDL; never silently remove constraints. |
| AI agent controlling an important external action | **Correctness-first** | Check authorization, validate outputs, consider human approval. |

## 3. How to Choose an Error-Handling Response

**Ask these questions in order:**

1. **Is the input valid?** Enforce types, ranges, syntax and application/business constraints at the trusted boundary.
2. **Is a wrong result dangerous?** If yes, **block, reject, throw a meaningful error or enter a safe state**.
3. **Can the system safely recover?** If yes, choose a **clearly safe neutral/default value**, previous valid data, next valid data, or a permitted clamp.
4. **Can this layer handle the failure?** If no, **propagate** a meaningful exception or error result.
5. **How will the failure be diagnosed?** Log useful nonsensitive details and test the negative path.
6. **Will the same failure recur?** Fix the root cause; do not normalize silent failure.

## 4. Frequent Traps in Multiple-Choice Questions

- **“Always use client-side validation”** → **False**. Trust boundaries require server-side validation.
- **“Obfuscation protects from invalid input”** → **False**. It is not input validation.
- **“Validation annotations are assertions”** → **False**. They are distinct mechanisms.
- **“Always catch the base `Exception`”** → **False**. Specific exceptions are preferred.
- **“Empty catch blocks are good style”** → **False**. They mask failures.
- **“Log passwords for debugging”** → **False**. Protect secrets.
- **“Exceptions are always better than error codes”** → **Too absolute**. The course emphasizes exceptions for exceptional conditions, not ordinary branching.
- **“Returning a fake neutral value preserves correctness”** → **False** when the fallback changes semantics or conceals danger.
- **“A comment saying unreachable makes code safe”** → **False**. Enforce or refactor the invariant.
- **“A rare invalid sensor sample requires shutdown”** → **False** in the provided noncritical examples.
- **“AI-generated SQL is safe because the AI wrote it”** → **False**. Validate it against the target system.
- **“Failing late at deployment is better than rejecting bad AI output early”** → **False**. Install hard checks before critical actions.

## 5. Cheat Sheet — Answers by Question Number

### Worksheet

| Task | Exam answer |
|---|---|
| **1a** | **Sanitization; Input validation; Robust error handling; Input normalization** (not Obfuscation). |
| **1b** | **Yes**: Bean Validation annotations constrain fields; used properly on the server, they reject invalid inputs. |
| **1c** | **Server-side is a must, client-side a plus; do both if possible.** |
| **1d** | Your complete HTML form and Java `registerUser()` example in **Part II §1d**. |
| **2** | Refactor nested error-code checks using **specific exceptions** and clear success flow. |
| **3** | Select **2, 3, 4, 6, 8, 9, 10, 12**. |
| **4a** | X-rays → **correctness**. |
| **4b** | Thermometer → **robustness**, last valid sample. |
| **4c** | Game color → **robustness**, previous or safe default. |
| **4d** | Robotic arm → **correctness/safety**, stop or safe state. |
| **5** | Nine fill-in phrases in **Part II §5**. |
| **6** | PostgreSQL/Claude issue → select **1, 2, 4, 5, 6**. |

### Self-Evaluation Quiz

| Frage | Correct options | Topic |
|---|---|---|
| **1** | **a, d** | JBoss annotation validation and server-side checks. |
| **2** | **a, b, c** | Assertions, exception, or restructuring unreachable control flow. |
| **3** | **a, d, e** | `withdraw()`, error codes and exceptions. |
| **4** | **b, c** | Weather sensor: logging and next valid sample. |
| **5** | **b, g** | CSS font: neutral default and warning. |

## 6. Short Exam-Ready Answers

**Q: What is defensive programming?**  
*A software-development approach that anticipates invalid inputs, component failures and exceptional conditions and handles them in a way that protects the system's correctness, robustness and safety.*

**Q: What is the difference between robustness and correctness?**  
*Correctness prioritizes accurate results and may reject an operation rather than return an invalid result. Robustness prioritizes continued operation using an acceptable fallback when that does not create unacceptable risks.*

**Q: Why is server-side input validation mandatory?**  
*Because clients and requests can be modified or bypassed. The server must validate all untrusted input independently; client-side checks only add faster feedback.*

**Q: Why are specific exceptions better than catch-all handling?**  
*Different failures have different recovery options; specific exception types make these distinctions explicit and prevent accidental suppression of unrelated errors.*

**Q: How should runtime AI components be defended?**  
*Treat them as unreliable external dependencies, validate inputs and outputs, enforce preconditions, postconditions and permissions, and use confidence-based approval, fallback or rejection.*

**Q: What does the PostgreSQL case illustrate?**  
*AI-generated code can violate the target system's constraints; the SQL must pass validation gates before deployment, and invalid schema changes must be rejected rather than quietly weakened.*

## 7. Final 60-Second Revision

**Input protection:** validate, normalize, sanitize contextually; reject unsafe input. **Server-side is essential.**  
**Error handling:** error codes, neutral value, next/previous valid data, logging, exceptions, stop/shutdown — choose based on safety.  
**Correctness vs robustness:** critical actions → **no wrong results**; noncritical displays/streams → **safe fallbacks**.  
**Exceptions:** specific types, appropriate handling level, meaningful messages, no empty catches, test negative paths.  
**AI in production:** untrusted and variable outputs; validate both sides of the model; permissions and hard gates; human review for critical actions.  
**Production:** keep meaningful checks and graceful recovery; remove development-only debug aids.  
**Quiz key:** **1 a+d · 2 a+b+c · 3 a+d+e · 4 b+c · 5 b+g**.

---

## Sources, Accuracy, and Scope Notes

- **Primary lecture basis:** `defensive_programming1.pdf`, slides **2–12**; `defensive_programming2.pdf`, slides **2–16**, supplied inside the Chapter 3 ZIP. Slide numbering here follows the displayed slide/page number.
- **Worksheet basis:** `defensive programming worksheet(2).pdf`, **pages 1–7**, including the PostgreSQL example as copied into the worksheet appendix.
- **Submitted answers:** completed worksheet and quiz screenshots provided with this request; your Task **1d** HTML and Java code are reproduced in full.
- **Scope:** the lecture slides supply the primary theory; the worksheet supplies some added topics (security/sanitization, client-side annotations, the PostgreSQL example). Practical code caveats are clearly labeled as technical notes and should **not** be confused with additional course answer choices.
- **Do not silently substitute a different answer for a quiz scenario.** For example, “last valid measurement” is your **worksheet 4b** explanation, while “next valid piece of data” is the selected **quiz Frage 4** option.
- **Some source code is schematic.** The lecture's file-reading snippet contains presentation-level typos; revised illustrative snippets here use valid syntax. The `try/catch` transformation is a conceptual redesign and needs matching lower-level exception APIs to work.
