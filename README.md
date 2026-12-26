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

**1. Parameters:**
- `a = 1` (there is 1 recursive call: `fun(n - 1)`)
- `b = 1` (the input size decreases by 1 at each step)
- `f(n) = 1` (constant work outside the recursive call: one `if` check and one `System.out.println(n)`)

**2. Derivation from the code:**
When `n > 0`, the function performs a constant amount of work (`1`) to print `n` and then makes a single recursive call with `n - 1`, which takes `T(n - 1)` time. Thus, the recurrence relation is `T(n) = T(n - 1) + 1`, with base case `T(0) = 1` (just the `if` check).

**3. Step-by-step solution (substitution / iteration method):**
- `T(n) = T(n - 1) + 1`
- `T(n) = (T(n - 2) + 1) + 1 = T(n - 2) + 2`
- `T(n) = (T(n - 3) + 1) + 2 = T(n - 3) + 3`
- After `k` steps: `T(n) = T(n - k) + k`
- The recursion stops when `n - k = 0`, which means `k = n`.
- Substituting `k = n`: `T(n) = T(0) + n = 1 + n`.
- Dropping constants gives **`O(n)`** (more tightly, **`Θ(n)`**).

**4. Recursion depth:**
`n` (there are `n` recursive calls from `n` down to `1`, plus the base call `n = 0`).

**5. Recursion tree:**
![Recursion Tree](images/task1_func2.png)

6. Master Theorem case (for decreasing functions):
Since a = 1, Case 2 applies: T(n) = O(n * f(n)).

7. Resulting asymptotic time complexity:
T(n) = O(n * 1) = O(n).

8. Comparison (manual solution vs. theorem):
Both the step-by-step substitution (T(n) = n + 1) and the Master Theorem for decreasing functions (O(n * 1)) give the exact same result: linear time complexity, O(n).

### Function 2: T(n) = T(n - 1) + n

**1. Parameters:**
- `a = 1` (there is 1 recursive call: `fun(n - 1)`)
- `b = 1` (the input size decreases by 1 at each step)
- `f(n) = n` (the `for` loop runs `n` times, printing `n` at each iteration)

**2. Derivation from the code:**
When `n > 0`, the function executes a `for` loop from `0` to `n - 1`, which performs `O(n)` work (simplified as `n`). After the loop finishes, it makes one recursive call `fun(n - 1)`, which takes `T(n - 1)` time. Thus, the recurrence relation is `T(n) = T(n - 1) + n`, with base case `T(0) = 1`.

**3. Step-by-step solution (substitution / iteration method):**
- `T(n) = T(n - 1) + n`
- `T(n) = (T(n - 2) + (n - 1)) + n = T(n - 2) + (n - 1) + n`
- `T(n) = T(n - 3) + (n - 2) + (n - 1) + n`
- After `k` steps: `T(n) = T(n - k) + (n - k + 1) + ... + (n - 1) + n`
- The recursion stops when `n - k = 0`, so `k = n`.
- Substituting `k = n`: `T(n) = T(0) + 1 + 2 + ... + (n - 1) + n`
- Using the arithmetic series formula `1 + 2 + ... + n = n(n + 1) / 2`:
  `T(n) = 1 + n(n + 1) / 2 = (n² + n) / 2 + 1`
- Keeping only the dominant term gives **`O(n²)`** (more tightly, **`Θ(n²)`**).

**4. Recursion depth:**
`n` (there are `n` recursive calls from `n` down to `1`, plus the base call `n = 0`).

**5. Recursion tree:**
![Recursion Tree](images/task1_func2.png)

**6. Master Theorem case (for decreasing functions):**
Since `a = 1`, **Case 2** applies: `T(n) = O(n * f(n))`.

**7. Resulting asymptotic time complexity:**
`T(n) = O(n * n) = O(n²)`.

**8. Comparison (manual solution vs. theorem):**
Both the step-by-step substitution (`T(n) = n(n + 1)/2 + 1`) and the Master Theorem for decreasing functions (`O(n * n)`) give the exact same result: **quadratic time complexity, `O(n²)`**.
### Function 3: T(n) = T(n - 1) + log n
### Function 4: T(n) = 2T(n - 1) + 1

### Comparison of Decreasing Functions

## Task 2: Dividing Functions and Master Theorem
### Master Theorem for Dividing Functions
This theorem applies to divide-and-conquer recurrences where the input size is divided by a constant factor:

`T(n) = aT(n / b) + f(n)`

- **a** (`a >= 1`): the number of recursive subproblems.
- **b** (`b > 1`): the factor by which the input size is divided at each step.
- **f(n)**: the work done outside the recursive calls (dividing and combining).

We compare **f(n)** with **n^(log_b a)** (which represents the cost of the leaves in the recursion tree):
1. **Case 1:** If `f(n)` grows polynomially slower than `n^(log_b a)`, then `T(n) = Θ(n^(log_b a))` (the leaves dominate).
2. **Case 2:** If `f(n)` grows at the same rate as `n^(log_b a)`, then `T(n) = Θ(n^(log_b a) * log n)` (work is balanced across all levels).
3. **Case 3:** If `f(n)` grows polynomially faster than `n^(log_b a)` and satisfies the regularity condition `a * f(n/b) <= c * f(n)` for some `c < 1`, then `T(n) = Θ(f(n))` (the root dominates).

### Function 1: T(n) = T(n / 2) + 1
### Function 2: T(n) = T(n / 2) + n
### Function 3: T(n) = 2T(n / 2) + n

### Comparison of Dividing Functions

## References
- YouTube Video - https://youtu.be/6IBuvYqxk1w?si=SmJ6T-uqclotY4K-
- YouTube Video - https://youtu.be/CyknhZbfMqc?si=tu1MuHKglSxbaTSx
- Book - https://mcube.lab.nycu.edu.tw/~cfung/docs/books/cormen2001algorithms.pdf
