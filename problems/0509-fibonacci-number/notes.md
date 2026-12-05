## The task

Return the n-th Fibonacci number: `F(0) = 0`, `F(1) = 1`, `F(n) = F(n − 1) + F(n − 2)`.

## Background

The smallest problem that shows the whole ladder of techniques for a recurrence.

**1. Naive recursion** follows the definition and takes **exponential** time: `F(n − 2)` is recomputed inside
`F(n − 1)`, and so on; the call tree has about φⁿ nodes. It is the textbook example of *overlapping
subproblems*.

**2. Memoisation / bottom-up DP.** Store each value once: O(n) time, O(n) memory.

**3. Rolling variables.** Each value needs only the previous two: keep two variables, O(1) memory. This is the
form to write, and it is the same code as problem 70 (Climbing Stairs), with the indices shifted by one.

**4. O(log n): matrix power or fast doubling.** The recurrence is linear, so one step is a matrix
multiplication,

```text
[F(n+1)]   [1 1] [F(n)  ]
[F(n)  ] = [1 0] [F(n−1)]
```

and `n` steps are the n-th power of that matrix, computed by repeated squaring (problem 50). Expanding the
squared matrix gives the **fast-doubling identities**, which avoid the matrix altogether:

```text
F(2k)   = F(k) · (2·F(k+1) − F(k))
F(2k+1) = F(k)² + F(k+1)²
```

Each call halves the index: O(log n) arithmetic operations. For n ≤ 30 this is unnecessary; it is what makes
"the 10¹⁸-th Fibonacci number modulo a prime" possible, and the matrix method generalises to **any linear
recurrence** (Tribonacci 1137, counting problems with a fixed transition matrix such as 1220, 552, 790).

**5. Closed form.** Binet's formula `F(n) = (φⁿ − ψⁿ)/√5` is exact mathematics and unreliable in floating
point beyond n ≈ 70.

## Approaches

### 1. Iterate with the last two values

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_variables -->

### 2. Fast doubling: F(2k) and F(2k+1) from F(k) and F(k+1)

**Complexity.** O(log n) arithmetic operations.

**Choose it when** `n` is huge (with a modulus), or to show the logarithmic method.

<!-- code: fast_doubling -->

## The general form

*Linear recurrences:*

| Problem | Recurrence | Notes |
|---|---|---|
| 509 Fibonacci Number, 70 Climbing Stairs | f(n) = f(n−1) + f(n−2) | two variables |
| 1137 N-th Tribonacci Number | three terms | three variables |
| 746 Min Cost Climbing Stairs, 198 House Robber | min / max instead of + | the same rolling shape |
| 1220 Count Vowels Permutation, 552, 935 | a vector of states with a fixed transition | matrix power for huge n |
| 50 Pow(x, n), 372 | repeated squaring | the engine behind matrix powers |

## Edge cases

- n = 0 and n = 1 (the base values).
- The largest n (832 040 fits easily; overflow starts at F(47) for 32 bits and F(93) for 64 bits).

## Related problems

- 70 Climbing Stairs, 1137 N-th Tribonacci Number, 50 Pow(x, n), 746 Min Cost Climbing Stairs.
