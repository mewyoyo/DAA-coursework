# Recurrence Relations and Master Theorem — Coursework

## Overview
Brief description of the coursework and goals.

## Task 1: Decreasing Functions and Master Theorem
### Master Theorem for Decreasing Functions
This theorem is used to analyze recursive algorithms where the input size decreases by a constant amount at each step:

`T(n) = aT(n - b) + f(n)`

- **a** (`a > 0`): the number of recursive calls made in each step.
- **b** (`b > 0`): the constant amount by which the input size is reduced.
- **f(n)**: the amount of non-recursive work performed outside the recursive calls (e.g., loops, print statements).

Depending on the value of **a**, we get three cases:
1. **Case 1 (`a < 1`):** `T(n) = O(f(n))` — the recursive work shrinks (rare in standard code).
2. **Case 2 (`a = 1`):** `T(n) = O(n * f(n))` — there is only one recursive call per level, so the work `f(n)` is repeated about `n/b` times.
3. **Case 3 (`a > 1`):** `T(n) = O(a^(n/b) * f(n))` — the number of recursive calls grows exponentially, dominating the runtime.

### Function 1: T(n) = T(n - 1) + 1
### Function 2: T(n) = T(n - 1) + n
### Function 3: T(n) = T(n - 1) + log n
### Function 4: T(n) = 2T(n - 1) + 1

### Comparison of Decreasing Functions

## Task 2: Dividing Functions and Master Theorem
### Master Theorem for Dividing Functions
(Explanation of T(n) = aT(n / b) + f(n), parameters a, b, f(n), and theorem cases.)

### Function 1: T(n) = T(n / 2) + 1
### Function 2: T(n) = T(n / 2) + n
### Function 3: T(n) = 2T(n / 2) + n

### Comparison of Dividing Functions

## References
-
