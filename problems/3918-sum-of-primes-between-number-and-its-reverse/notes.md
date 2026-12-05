## The task

Reverse the digits of `n` to get `r`. Return the sum of all primes between `n` and `r` (inclusive, in whichever order).

## Background

**Small numbers.** `n ≤ 1000`, so check each number in the range with trial division. Reversing drops leading zeros (10 becomes 1).

## Approaches

### 1. Reverse the digits of n, then add up every prime between the smaller and the larger of the two numbers

**Complexity.** O(R · √R) with `R ≤ 1000`.

<!-- code: reverse_then_sum -->

## The general form

*Small prime questions: trial division is enough; for many queries, sieve once.*

- 3918 Sum of Primes Between Number and Its Reverse.
- 204 Count Primes.

## Edge cases

- No prime in range (0).
- `n` ends with 0 (its reverse is shorter).

## Related problems

- 204.
