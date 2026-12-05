## The task

A positive integer is *magical* if it is divisible by `a` or by `b`. Return the n-th magical number modulo
10⁹ + 7 (`n` up to 10⁹, `a`, `b` up to 4 · 10⁴).

## Background

**Count instead of enumerate.** The number of magical integers in `[1, x]` has a closed form by
**inclusion-exclusion**:

```text
count(x) = ⌊x / a⌋ + ⌊x / b⌋ − ⌊x / lcm(a, b)⌋
```

(multiples of both are multiples of the least common multiple and were counted twice).

**Binary search on the value.** `count` is non-decreasing, and the n-th magical number is the smallest `x` with
`count(x) ≥ n` (the smallest such `x` is itself magical: otherwise `x − 1` would have the same count). Upper
bound: `n · min(a, b)`. About 50 halvings, each O(1).

This is the "k-th element by counting" template of 668, 719, 786, with the simplest possible counting
function. Three divisors (1201 Ugly Number III) need the full inclusion-exclusion with three pairwise lcms and
one triple lcm.

**The periodic view.** The pattern of magical numbers repeats with period `L = lcm(a, b)`, and each period
contains `m = L/a + L/b − 1` of them. So

```text
n = q · m + r        →        answer = q · L + (the r-th magical number within one period)
```

and the r-th one inside a period is found by merging the two arithmetic progressions for at most `m` steps
(under `a/gcd + b/gcd` ≤ 8 · 10⁴).

**Arithmetic care.** `lcm` can reach 1.6 · 10⁹ and the search bound 4 · 10¹³: use 64-bit integers; apply the
modulus only to the final result (the search itself must run on true values).

## Approaches

### 1. Binary search the smallest x with x/a + x/b - x/lcm >= n

**Complexity.** O(log(n · min(a, b))) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_count -->

### 2. The pattern repeats every lcm(a, b): skip whole periods, then step through the remainder

**Complexity.** O(a + b) time, O(1) space.

**Choose it when** the periodic structure is to be shown.

<!-- code: period_then_step -->

## The general form

See the table in [problem 668](../0668-kth-smallest-number-in-multiplication-table/README.md).

- 878 Nth Magical Number (multiples of a or b).
- 1201 Ugly Number III (three divisors: full inclusion-exclusion).
- 793 Preimage Size of Factorial Zeroes Function.
- 204 Count Primes, 264 Ugly Number II (generate in order when counting is not available).
- 2513 Minimize the Maximum of Two Arrays (binary search with a similar count).

## Edge cases

- `a = b`, or one divides the other (the lcm is the larger).
- Common multiples (counted once).
- The largest inputs (values beyond 32 bits before the modulus).

## Related problems

- 1201 Ugly Number III, 668, 2513, 264 Ugly Number II.
