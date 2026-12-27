# Recurrence Relations and Master Theorem — Coursework

## Overview
## Overview
This coursework explores how to represent and analyze the time complexity of recursive algorithms using recurrence relations and the Master Theorem. It covers two main types of recurrences:
- **Task 1 (Decreasing Functions):** four recursive functions where the input size decreases by a constant amount (`T(n) = aT(n - b) + f(n)`).
- **Task 2 (Dividing Functions):** three recursive functions where the input size is divided by a constant factor (`T(n) = aT(n / b) + f(n)`).

For each function, this repository provides the recurrence derivation from the Java code, parameter identification (`a`, `b`, `f(n)`), step-by-step analysis, recursion tree diagrams (in `images/`), Master Theorem application, and Java implementations (in `code/`).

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
![Recursion Tree](images/task1_func1.jpg)

**6. Master Theorem case (for decreasing functions):**
Since a = 1, Case 2 applies: `T(n) = O(n * f(n)).`

**7. Resulting asymptotic time complexity:**
`T(n) = O(n * 1) = O(n).`

**8. Comparison (manual solution vs. theorem):**
Both the step-by-step substitution (`T(n) = n + 1`) and the Master Theorem for decreasing functions (`O(n * 1)`) give the exact same result: linear time complexity, `O(n)`.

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
![Recursion Tree](images/task1_func2.jpg)

**6. Master Theorem case (for decreasing functions):**
Since `a = 1`, **Case 2** applies: `T(n) = O(n * f(n))`.

**7. Resulting asymptotic time complexity:**
`T(n) = O(n * n) = O(n²)`.

**8. Comparison (manual solution vs. theorem):**
Both the step-by-step substitution (`T(n) = n(n + 1)/2 + 1`) and the Master Theorem for decreasing functions (`O(n * n)`) give the exact same result: **quadratic time complexity, `O(n²)`**.

### Function 3: T(n) = T(n - 1) + log n

**1. Parameters:**
- `a = 1` (there is 1 recursive call: `fun(n - 1)`)
- `b = 1` (the input size decreases by 1 at each step)
- `f(n) = log n` (the `for` loop multiplies `i` by 2 each iteration, so it runs `log₂ n` times)

**2. Derivation from the code:**
When `n > 0`, the function executes a `for` loop starting at `i = 1` and doubling `i` (`i = i * 2`) until `i >= n`, which performs `O(log n)` work (simplified as `log n`). After the loop finishes, it makes one recursive call `fun(n - 1)`, taking `T(n - 1)` time. Thus, the recurrence relation is `T(n) = T(n - 1) + log n`, with base case `T(0) = 1`.

**3. Step-by-step solution (substitution / iteration method):**
- `T(n) = T(n - 1) + log n`
- `T(n) = T(n - 2) + log(n - 1) + log n`
- `T(n) = T(n - 3) + log(n - 2) + log(n - 1) + log n`
- After `k` steps: `T(n) = T(n - k) + log(n - k + 1) + ... + log(n - 1) + log n`
- The recursion stops when `n - k = 0`, so `k = n`.
- Substituting `k = n`: `T(n) = T(0) + log 1 + log 2 + ... + log n`
- Using the logarithm property `log a + log b = log(a * b)`:
  `T(n) = 1 + log(1 * 2 * ... * n) = 1 + log(n!)`
- By Stirling's approximation, `log(n!) = Θ(n log n)`, so the time complexity is **`O(n log n)`** (more tightly, **`Θ(n log n)`**).

**4. Recursion depth:**
`n` (there are `n` recursive calls from `n` down to `1`, plus the base call `n = 0`).

**5. Recursion tree:**
![Recursion Tree](images/task1_func3.jpg)

**6. Master Theorem case (for decreasing functions):**
Since `a = 1`, **Case 2** applies: `T(n) = O(n * f(n))`.

**7. Resulting asymptotic time complexity:**
`T(n) = O(n * log n) = O(n log n)`.

**8. Comparison (manual solution vs. theorem):**
Both the step-by-step substitution (`T(n) = 1 + log(n!) = Θ(n log n)`) and the Master Theorem for decreasing functions (`O(n * log n)`) give the exact same result: **linearithmic time complexity, `O(n log n)`**.

### Function 4: T(n) = 2T(n - 1) + 1

**1. Parameters:**
- `a = 2` (there are 2 recursive calls: `fun(n - 1)` is called twice)
- `b = 1` (the input size decreases by 1 at each step)
- `f(n) = 1` (constant work outside the recursive calls: one `if` check and one `System.out.println(n)`)

**2. Derivation from the code:**
When `n > 0`, the function performs a constant amount of work (`1`) to print `n` and then makes **two** identical recursive calls with `n - 1`, each taking `T(n - 1)` time. Thus, the recurrence relation is `T(n) = 2T(n - 1) + 1`, with base case `T(0) = 1`.

**3. Step-by-step solution (substitution / iteration method):**
- `T(n) = 2T(n - 1) + 1`
- `T(n) = 2(2T(n - 2) + 1) + 1 = 2²T(n - 2) + 2 + 1`
- `T(n) = 2²(2T(n - 3) + 1) + 2 + 1 = 2³T(n - 3) + 2² + 2 + 1`
- After `k` steps: `T(n) = 2^k T(n - k) + (2^(k-1) + ... + 2 + 1)`
- The recursion stops when `n - k = 0`, so `k = n`.
- Substituting `k = n` and using the geometric series formula `1 + 2 + ... + 2^(n-1) = 2^n - 1`:
  `T(n) = 2^n * T(0) + (2^n - 1) = 2^n * 1 + 2^n - 1 = 2^(n+1) - 1`
- Dropping constants gives **`O(2^n)`** (more tightly, **`Θ(2^n)`**).

**4. Recursion depth:**
`n` (the longest path from `fun(n)` down to `fun(0)` has length `n`, although the total number of calls in the tree is `2^(n+1) - 1`).

**5. Recursion tree:**
![Recursion Tree](images/task1_func4.jpg)

**6. Master Theorem case (for decreasing functions):**
Since `a = 2 > 1`, **Case 3** applies: `T(n) = O(a^(n/b) * f(n))`.

**7. Resulting asymptotic time complexity:**
`T(n) = O(2^(n/1) * 1) = O(2^n)`.

**8. Comparison (manual solution vs. theorem):**
Both the step-by-step substitution (`T(n) = 2^(n+1) - 1`) and the Master Theorem for decreasing functions (`O(2^n * 1)`) give the exact same result: **exponential time complexity, `O(2^n)`**.

### Comparison of Decreasing Functions

| Function | Recurrence | `a` | `b` | `f(n)` | Recursion Depth | Theorem Case | Time Complexity | Growth Type |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| Function 1 | `T(n) = T(n - 1) + 1` | 1 | 1 | `1` | `n` | Case 2 (`a = 1`) | `O(n)` | Linear |
| Function 2 | `T(n) = T(n - 1) + n` | 1 | 1 | `n` | `n` | Case 2 (`a = 1`) | `O(n²)` | Quadratic |
| Function 3 | `T(n) = T(n - 1) + log n` | 1 | 1 | `log n` | `n` | Case 2 (`a = 1`) | `O(n log n)` | Linearithmic |
| Function 4 | `T(n) = 2T(n - 1) + 1` | 2 | 1 | `1` | `n` | Case 3 (`a > 1`) | `O(2^n)` | Exponential |

**Key takeaway:** All four functions have the same recursion depth (`n`), because `n` decreases by `1` at every step. However, when `a = 1`, the total time depends only on multiplying `f(n)` by `n` (giving polynomial or linearithmic growth). As soon as `a` becomes `2` (even with constant work `f(n) = 1`), the number of calls doubles at every level, causing **exponential growth (`O(2^n)`)** — making Function 4 drastically slower than the others for large `n`.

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

**1. Parameters:**
- `a = 1` (there is 1 recursive subproblem: `fun(n / 2)`)
- `b = 2` (the input size is divided by 2 at each step)
- `f(n) = 1` (constant work outside the recursive call: one `if` check and one `System.out.println(n)`)

**2. Derivation from the code:**
When `n > 1`, the function performs a constant amount of work (`1`) to print `n` and then makes a single recursive call with `n / 2`, which takes `T(n / 2)` time. Thus, the recurrence relation is `T(n) = T(n / 2) + 1`, with base case `T(1) = 1`.

**3. Recursion tree:**
![Recursion Tree](images/task2_func1.jpg)

**4. Levels analysis (number of calls, input size, work per level):**

| Level | Number of Calls | Input Size per Call | Work at Level |
| :---: | :---: | :---: | :---: |
| 0 | 1 | `n` | `1` |
| 1 | 1 | `n / 2` | `1` |
| 2 | 1 | `n / 4` | `1` |
| ... | ... | ... | ... |
| `k` | 1 | `n / 2^k` | `1` |
| `log₂ n` (base) | 1 | `1` | `1` |

**5. Height (depth) of the recursion tree:**
The recursion stops when `n / 2^k = 1`, which gives `2^k = n`, so **`k = log₂ n`**.

**6. Total work calculation (step-by-step):**
- There are `log₂ n + 1` levels in total (from level `0` to level `log₂ n`).
- At every level, the work performed is `1`.
- Total work: `T(n) = 1 + 1 + ... + 1` (`log₂ n + 1` times) `= log₂ n + 1`.
- Dropping constants gives **`O(log n)`** (more tightly, **`Θ(log n)`**).

**7. Master Theorem case (for dividing functions):**
- Compute `n^(log_b a) = n^(log_2 1) = n^0 = 1`.
- Compare `f(n) = 1` with `n^(log_b a) = 1`: they grow at the exact same rate (`f(n) = Θ(n^(log_b a))`).
- Therefore, **Case 2** applies: `T(n) = Θ(n^(log_b a) * log n)`.

**8. Resulting asymptotic time complexity:**
`T(n) = Θ(1 * log n) = Θ(log n)`.

**9. Comparison (recursion-tree / manual analysis vs. Master Theorem):**
Both the recursion-tree analysis (`log₂ n + 1`) and the Master Theorem (**Case 2**: `Θ(log n)`) produce the exact same result: **logarithmic time complexity, `Θ(log n)`**.

### Function 2: T(n) = T(n / 2) + n

**1. Parameters:**
- `a = 1` (there is 1 recursive subproblem: `fun(n / 2)`)
- `b = 2` (the input size is divided by 2 at each step)
- `f(n) = n` (the `for` loop runs `n` times, printing `n` at each iteration)

**2. Derivation from the code:**
When `n > 1`, the function executes a `for` loop from `0` to `n - 1`, which performs `O(n)` work (simplified as `n`). After the loop finishes, it makes one recursive call `fun(n / 2)`, taking `T(n / 2)` time. Thus, the recurrence relation is `T(n) = T(n / 2) + n`, with base case `T(1) = 1`.

**3. Recursion tree:**
![Recursion Tree](images/task2_func2.jpg)

**4. Levels analysis (number of calls, input size, work per level):**

| Level | Number of Calls | Input Size per Call | Work at Level |
| :---: | :---: | :---: | :---: |
| 0 | 1 | `n` | `n` |
| 1 | 1 | `n / 2` | `n / 2` |
| 2 | 1 | `n / 4` | `n / 4` |
| ... | ... | ... | ... |
| `k` | 1 | `n / 2^k` | `n / 2^k` |
| `log₂ n` (base) | 1 | `1` | `1` |

**5. Height (depth) of the recursion tree:**
The recursion stops when `n / 2^k = 1`, which gives `2^k = n`, so **`k = log₂ n`**.

**6. Total work calculation (step-by-step):**
- Summing the work across all levels gives a geometric series:
  `T(n) = n + n/2 + n/4 + ... + 2 + 1`
- Factor out `n`:
  `T(n) = n * (1 + 1/2 + 1/4 + ... + 1/n)`
- The sum of the infinite geometric series `1 + 1/2 + 1/4 + ...` converges to `2`.
- Therefore, `T(n) <= 2n`, which gives **`O(n)`** (more tightly, **`Θ(n)`**).

**7. Master Theorem case (for dividing functions):**
- Compute `n^(log_b a) = n^(log_2 1) = n^0 = 1`.
- Compare `f(n) = n` with `n^(log_b a) = 1`: `f(n)` grows polynomially faster (`n = Ω(n^(0 + ε))` for `ε = 1`).
- Check the regularity condition: `a * f(n / b) <= c * f(n)` → `1 * (n / 2) <= c * n`, which holds for `c = 1/2 < 1`.
- Therefore, **Case 3** applies: `T(n) = Θ(f(n))`.

**8. Resulting asymptotic time complexity:**
`T(n) = Θ(n)`.

**9. Comparison (recursion-tree / manual analysis vs. Master Theorem):**
Both the recursion-tree analysis (geometric series converging to `2n`) and the Master Theorem (**Case 3**: `Θ(n)`) produce the exact same result: **linear time complexity, `Θ(n)`**.

### Function 3: T(n) = 2T(n / 2) + n

**1. Parameters:**
- `a = 2` (there are 2 recursive subproblems: `fun(n / 2)` is called twice)
- `b = 2` (the input size is divided by 2 at each step)
- `f(n) = n` (the `for` loop runs `n` times, printing `n` at each iteration)

**2. Derivation from the code:**
When `n > 1`, the function executes a `for` loop from `0` to `n - 1`, which performs `O(n)` work (simplified as `n`). After the loop finishes, it makes **two** recursive calls `fun(n / 2)`, each taking `T(n / 2)` time. Thus, the recurrence relation is `T(n) = 2T(n / 2) + n`, with base case `T(1) = 1`.

**3. Recursion tree:**
![Recursion Tree](images/task2_func3.jpg)

**4. Levels analysis (number of calls, input size, work per level):**

| Level | Number of Calls | Input Size per Call | Work at Level |
| :---: | :---: | :---: | :---: |
| 0 | `1` (`2^0`) | `n` | `1 * n = n` |
| 1 | `2` (`2^1`) | `n / 2` | `2 * (n / 2) = n` |
| 2 | `4` (`2^2`) | `n / 4` | `4 * (n / 4) = n` |
| ... | ... | ... | ... |
| `k` | `2^k` | `n / 2^k` | `2^k * (n / 2^k) = n` |
| `log₂ n` (base) | `n` (`2^(log₂ n)`) | `1` | `n * 1 = n` |

**5. Height (depth) of the recursion tree:**
The recursion stops when `n / 2^k = 1`, which gives `2^k = n`, so **`k = log₂ n`**.

**6. Total work calculation (step-by-step):**
- There are `log₂ n + 1` levels in total (from level `0` to level `log₂ n`).
- At **every single level**, the total work across all calls is exactly `n`.
- Total work: `T(n) = n * (log₂ n + 1) = n log₂ n + n`.
- Keeping the dominant term gives **`O(n log n)`** (more tightly, **`Θ(n log n)`**).

**7. Master Theorem case (for dividing functions):**
- Compute `n^(log_b a) = n^(log_2 2) = n^1 = n`.
- Compare `f(n) = n` with `n^(log_b a) = n`: they grow at the exact same rate (`f(n) = Θ(n^(log_b a))`).
- Therefore, **Case 2** applies: `T(n) = Θ(n^(log_b a) * log n)`.

**8. Resulting asymptotic time complexity:**
`T(n) = Θ(n * log n) = Θ(n log n)`.

**9. Comparison (recursion-tree / manual analysis vs. Master Theorem):**
Both the recursion-tree analysis (`n log₂ n + n`) and the Master Theorem (**Case 2**: `Θ(n log n)`) produce the exact same result: **linearithmic time complexity, `Θ(n log n)`**.

### Comparison of Dividing Functions

| Function | Recurrence | `a` | `b` | `f(n)` | `n^(log_b a)` | Tree Height | Master Theorem Case | Time Complexity | Growth Type |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| Function 1 | `T(n) = T(n / 2) + 1` | 1 | 2 | `1` | `1` | `log₂ n` | Case 2 (`f(n) = Θ(n^(log_b a))`) | `Θ(log n)` | Logarithmic |
| Function 2 | `T(n) = T(n / 2) + n` | 1 | 2 | `n` | `1` | `log₂ n` | Case 3 (`f(n) = Ω(n^(log_b a + ε))`) | `Θ(n)` | Linear |
| Function 3 | `T(n) = 2T(n / 2) + n` | 2 | 2 | `n` | `n` | `log₂ n` | Case 2 (`f(n) = Θ(n^(log_b a))`) | `Θ(n log n)` | Linearithmic |

**Key takeaway:** All three dividing functions have the same tree height (`log₂ n`), because `n` is halved at every step. In Function 1, every level does constant work (`1`), leading to `Θ(log n)`. In Function 2, the work at the root (`n`) dominates the decreasing geometric series below it, leading to `Θ(n)`. In Function 3, the number of subproblems doubles (`a = 2`) while the input size halves, so the work remains balanced at `n` on every level — resulting in `Θ(n log n)` (the same complexity as Merge Sort).

## Code Verification Output

The Java implementations in `code/RecurrenceFunctions.java` were compiled and executed with `n = 16` (and `n = 8` for Task 1 Function 4 due to exponential growth):

```text
=== Testing with n = 16 ===
T1F1 O(n):        calls=17, work=16
T1F2 O(n^2):      calls=17, work=136
T1F3 O(n log n):  calls=17, work=49
T1F4 O(2^n) [n=8]: calls=511, work=255
T2F1 O(log n):    calls=5, work=4
T2F2 O(n):        calls=5, work=30
T2F3 O(n log n):  calls=31, work=64\
```

## References
- YouTube Video - https://youtu.be/6IBuvYqxk1w?si=SmJ6T-uqclotY4K-
- YouTube Video - https://youtu.be/CyknhZbfMqc?si=tu1MuHKglSxbaTSx
- Youtube Playlist - https://youtube.com/playlist?list=PLDN4rrl48XKpZkf03iYFl-O29szjTrs_O&si=AhBwrE9mXM3qLJx2
- Book - https://mcube.lab.nycu.edu.tw/~cfung/docs/books/cormen2001algorithms.pdf
