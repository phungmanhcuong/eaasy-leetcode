## The task

Return the square root of a non-negative integer, rounded down, without using a built-in power or root function.

## Background

**Binary search on the answer.** Nothing here is a sorted array, yet binary search applies, because the question
"is `r · r ≤ x`?" is true for every `r` up to the answer and false beyond it. Binary search needs exactly this: a
range of candidates and a **monotone yes/no test**. The answer is the *last* `r` for which the test is true.

Looking for the **last true** value needs one adjustment compared with the lower-bound template of problem 34
(which finds the *first* true): the midpoint must round **up**. With `lo = mid` as the "keep" step and a
rounded-down midpoint, a range of two values `[lo, lo + 1]` would give `mid = lo` for ever.

| Goal | Midpoint | Step when the test holds | Otherwise |
|---|---|---|---|
| first true | `(lo + hi) / 2` | `hi = mid` | `lo = mid + 1` |
| last true | `(lo + hi + 1) / 2` | `lo = mid` | `hi = mid − 1` |

**Overflow, twice.** `mid · mid` can reach about 4.6·10¹⁸ for 32-bit inputs: compute it in 64 bits, or compare
`mid ≤ x / mid` instead. And the rounded-up midpoint adds 1 to a value that can be the largest `int`
(`lo = 0`, `hi = 2³¹ − 1`): compute it in 64 bits too. The case `x = 2147483647` in `cases.json` fails without
that.

**Newton's method.** To solve `r² = x`, repeatedly replace `r` by the average of `r` and `x / r`. If `r` is too
large, `x / r` is too small, and their mean is much closer; the number of correct digits roughly doubles each
step. With integer division and a start above the root, the sequence decreases and stops exactly at ⌊√x⌋.

## Approaches

### 1. Binary search for the last r with r · r ≤ x

**Complexity.** O(log x) steps (31 at most), O(1) space.

**Choose it when** asked this question; it is the pattern for every "largest value that still works" problem.

<!-- code: binary_search -->

### 2. Newton's iteration on integers

**Why it stops at the right value.** For any positive `r`, `(r + x/r)/2 ≥ √x` (the arithmetic mean is at least
the geometric mean), so the iteration never goes below ⌊√x⌋; and while `r² > x` the next value is strictly
smaller. The first `r` with `r² ≤ x` is therefore the answer.

**Complexity.** Roughly log log x steps once close; from the start `r = x` about log x halvings at worst, in
practice under 20 steps for 32-bit inputs.

**Choose it when** speed matters or for floating-point roots; it is what numeric libraries use.

<!-- code: newton -->

## The general form

*Find the largest (or smallest) value for which a monotone test holds*, when the candidates are numbers and not
array indices:

- 69 Sqrt(x), 367 Valid Perfect Square: `r · r ≤ x`.
- 875 Koko Eating Bananas: smallest speed that finishes in time.
- 1011 Capacity To Ship Packages, 410 Split Array Largest Sum: smallest capacity for which a greedy packing fits.
- 1482 Minimum Number of Days to Make m Bouquets, 2226 Maximum Candies Allocated to K Children.
- 374 Guess Number Higher or Lower, 278 First Bad Version: the test is an oracle.

The recipe: (1) is the test monotone in the candidate? (2) what are the smallest and largest possible answers?
(3) first-true or last-true template.

## Edge cases

- 0 and 1.
- Values just below, at and just above a perfect square.
- The largest 32-bit input (overflow in `mid · mid`).

## Related problems

- 367 Valid Perfect Square, 50 Pow(x, n), 875 Koko Eating Bananas, 34 Find First and Last Position.
