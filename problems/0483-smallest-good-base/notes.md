## The task

A base `k ≥ 2` is *good* for `n` if `n` written in base `k` consists only of the digit 1. Given `n` as a string
(3 ≤ n ≤ 10¹⁸), return its smallest good base.

## Background

**The equation.** `n` is "m ones" in base `k` when

```text
n = 1 + k + k² + … + k^(m−1)  =  (k^m − 1) / (k − 1)
```

Two unknowns, `k` and `m`. Searching `k` directly is hopeless (up to 10¹⁸). The key is that **`m` is tiny**:

- the smallest base is 2, and in base 2 the number has at most 60 digits, so `m ≤ 60`;
- `m = 2` always works with `k = n − 1` (`n = 1 + (n − 1)`), so an answer exists.

**Enumerate `m`, solve for `k`.** For a fixed number of ones the sum is strictly increasing in `k`, so the base,
if it exists, is found by **binary search**. And since *more ones means a smaller base*, try `m` from the
largest possible value downwards and return the first base found: it is the smallest good base.

This is the general strategy *"two unknowns, one of them with a small range: enumerate the small one and solve
for the other"*.

**A narrower search range.** From `k^(m−1) < n` follows `k < n^(1/(m−1))`: the upper bound of the binary search
can be the (m−1)-th root of `n` (plus a margin for floating-point error). In fact the base, if it exists, is
exactly `⌊n^(1/(m−1))⌋`, so one candidate per `m` could be checked directly; the binary search avoids relying on
the precision of a floating-point root.

**Overflow.** The partial sums approach 10¹⁸ and the next power can exceed 64 bits. Stop the summation as soon
as the sum exceeds `n`, and test `term > n / k` **before** multiplying. Python integers are unbounded, so the
closed formula can be evaluated exactly.

## Approaches

### 1. For every possible number of ones, from the largest down, binary search the base

**Complexity.** At most 58 values of `m`, each with a binary search of about 60 steps, each step up to `m`
multiplications: a few hundred thousand operations.

<!-- code: try_each_length -->

## The general form

*Solve an equation in two unknowns by enumerating the one with a logarithmic range:*

- 483 Smallest Good Base (enumerate the number of digits).
- 829 Consecutive Numbers Sum (enumerate the number of terms: at most √(2n)).
- 2396 Strictly Palindromic Number, 479 (reason about representations in other bases).
- 326 / 342 Power of Three / Four, 1780 (digits in a given base).
- 50 Pow(x, n), 372 (the powers themselves).

## Edge cases

- Numbers of the form 2ᵐ − 1 (base 2).
- Numbers whose only good base is `n − 1`.
- Three ones in a large base (`1 + k + k²`), where the square nearly overflows.
- The largest input, 10¹⁸.

## Related problems

- 829 Consecutive Numbers Sum, 69 Sqrt(x), 367 Valid Perfect Square, 504 Base 7.
