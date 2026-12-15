Tool: ChatGPT (Codex)
Date: 2026-12-06
Prompt: docs/ai/l4-prompt.txt

## 1. Black-box test cases

Dates use `YYYY-MM-DD`. An expected `NullPointerException` means the call must throw that exception.

| ID    | Method           | Input                | Expected result        | Equivalence partition or boundary covered                        |
| ----- | ---------------- | -------------------- | ---------------------- | ---------------------------------------------------------------- |
| RR-01 | `requiresRating` | `1968-10-31`         | `false`                | Before the cutoff, one day before                                |
| RR-02 | `requiresRating` | `1968-11-01`         | `true`                 | On or after the cutoff, exactly on it                            |
| RR-03 | `requiresRating` | `1968-11-02`         | `true`                 | On or after the cutoff, one day after                            |
| RR-04 | `requiresRating` | `null`               | `NullPointerException` | Null date                                                        |
| RR-05 | `requiresRating` | `1929-12-31`         | `false`                | Before the cutoff, with a release year below 1930                |
| IA-01 | `isAllowed`      | `1968-10-31`, `null` | `true`                 | Before the cutoff, rating absent                                 |
| IA-02 | `isAllowed`      | `1968-10-31`, `G`    | `true`                 | Before the cutoff, rating present                                |
| IA-03 | `isAllowed`      | `1968-11-01`, `null` | `false`                | Exactly on the cutoff, rating absent                             |
| IA-04 | `isAllowed`      | `1968-11-01`, `PG`   | `true`                 | Exactly on the cutoff, rating present                            |
| IA-05 | `isAllowed`      | `1968-11-02`, `null` | `false`                | One day after the cutoff, rating absent                          |
| IA-06 | `isAllowed`      | `1968-11-02`, `R`    | `true`                 | One day after the cutoff, rating present                         |
| IA-07 | `isAllowed`      | `null`, `null`       | `NullPointerException` | Null date, rating absent                                         |
| IA-08 | `isAllowed`      | `null`, `G`          | `NullPointerException` | Null date, rating present                                        |
| IA-09 | `isAllowed`      | `1929-12-31`, `null` | `true`                 | Before the cutoff, rating absent, with a release year below 1930 |

## 2. Equivalence partitions and boundary values

- **`requiresRating`** has three date partitions. A date before `1968-11-01` returns `false`, a date on or after it returns `true`, and a null date throws `NullPointerException`. The cutoff checks use `1968-10-31`, `1968-11-01`, and `1968-11-02`.
- **`isAllowed`** combines the same three date partitions with two rating partitions, present and absent. All five enum constants belong to the present partition because the result depends only on whether a rating is present. The tests check both rating partitions on `1968-10-31`, `1968-11-01`, and `1968-11-02`, and check both with a null date.

`1929-12-31` is an extra representative of the before-cutoff partition. The contract assigns the 1930 rule to `Movie`, so 1930 does not introduce a boundary for either `ReleasePolicy` method.

## 3. Undecided cases and assumptions

- **Outcomes for typed inputs.** The contract determines the boolean result or exception type for every argument combination accepted by these signatures. In particular, `isAllowed(null, rating)` throws `NullPointerException` even when a rating is present.
- **Unspecified exception details.** The contract specifies the exception type and leaves its message and cause unspecified.
- **Inputs outside these signatures.** Malformed dates, date strings, and unknown rating strings concern parsing or object construction before either method is called. The contract gives no behavior for those operations.
- **Assumptions.** No extra behavioral assumptions were made. The selected enum values are representatives of the present-rating partition defined by the contract.
