## The task

A subsequence is *good* if it is not the whole array and its gcd is exactly `p`. After each update of one number, check whether a good subsequence
exists. Return how many updates leave one.

## Background

**Only multiples of `p` can be used.** Any number that is not a multiple of `p` breaks a gcd of `p`. Among the multiples, every subset's gcd is a
multiple of `g`, the gcd of all of them. So `g` must be exactly `p`, and then taking all multiples reaches `p`.

**The "not the whole array" rule.** If some number is not a multiple of `p`, the set of multiples is already smaller than the array. If every number
is a multiple, we need a smaller subset whose gcd is still `p`:

- Divide everything by `p`; now we need a subset with gcd 1. Pick any number `x`; for each prime of `x`, add one number that this prime does not
  divide. That gives a gcd-1 subset of at most 1 + (number of primes of `x`) ≤ 7 numbers (numbers are at most 5·10⁴, and 2·3·5·7·11·13·17 is
  bigger). So for `n ≥ 8` it always works.
- For `n ≤ 7`, try leaving each number out.

**Updates.** A segment tree of gcds (non-multiples count as 0) gives `g` after each update in O(log n).

## Approaches

### 1. Only multiples of p can be used, and the gcd of a subset is a multiple of the gcd of all multiples; so a good subsequence exists when that gcd is exactly p and either some number is not a multiple, or (all are) a subset of size below n reaches p, which always holds for n >= 8 and is checked directly for smaller n; a gcd segment tree handles the updates

**Complexity.** O((n + q) log n).

<!-- code: gcd_tree -->

## The general form

*GCD questions with updates: a segment tree of gcds, plus a short argument for small special cases.*

- 3901 Good Subsequence Queries.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- No multiple of `p` at all.
- Every number is a multiple and `n` is small (try leaving one out).

## Related problems

- 2447.
