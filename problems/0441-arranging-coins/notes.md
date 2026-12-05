## The task

`n` coins are arranged as a staircase: row `i` holds exactly `i` coins. Return the number of **complete** rows.

## Background

`k` complete rows use `1 + 2 + … + k = k(k + 1)/2` coins (a triangular number). The answer is the largest `k`
with

```text
k (k + 1) / 2  ≤  n
```

**Binary search on the answer.** The left side grows with `k`, so the predicate "k rows fit" is true up to a
threshold and false after: search `k` in `[0, n]` for the **last true** value. For a last-true search the
midpoint must round **up** (`(lo + hi + 1) / 2`) because the loop assigns `lo = mid`; with the lower midpoint a
range of two elements would never shrink. (Compare the first-true template of problems 278 / 35, which uses the
lower midpoint with `hi = mid`.)

**Closed form.** Solving `k² + k − 2n = 0` gives

```text
k = ⌊ (−1 + √(1 + 8n)) / 2 ⌋
```

With floating point the square root may be a hair off for large `n`: correct the candidate with exact integer
checks, or use an integer square root (`math.isqrt` is exact).

**Overflow.** `mid · (mid + 1)` exceeds 32 bits long before `mid` reaches `n`; `8n + 1` exceeds 32 bits too.
Use 64-bit arithmetic.

A loop subtracting 1, 2, 3, … from `n` also works in O(√n) steps (about 65 000 at the limit).

## Approaches

### 1. Binary search for the largest k with k(k+1)/2 <= n

**Complexity.** O(log n).

**Choose it when** asked this question; it needs no formula.

<!-- code: binary_search -->

### 2. Solve k(k+1)/2 <= n with the quadratic formula and correct by integer checks

**Complexity.** O(1).

**Choose it when** you can derive the formula and handle the rounding.

<!-- code: quadratic_formula -->

## The general form

See [problem 69](../0069-sqrtx/README.md) and [problem 367](../0367-valid-perfect-square/README.md): *the
largest integer for which a monotone formula stays below a bound.*

- 441 Arranging Coins (triangular numbers).
- 69 Sqrt(x), 367 Valid Perfect Square (squares).
- 1954 Minimum Garden Perimeter, 2485 Find the Pivot Integer (closed-form sums, searched or solved).
- 1802 Maximum Value at a Given Index in a Bounded Array (sum of a "mountain", searched on its peak).

## Edge cases

- n exactly a triangular number, and one below it.
- n = 1.
- The largest input (overflow of the products).

## Related problems

- 69 Sqrt(x), 367 Valid Perfect Square, 2485 Find the Pivot Integer, 1802.
