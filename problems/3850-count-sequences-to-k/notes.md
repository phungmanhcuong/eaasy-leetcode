## The task

Start with `val = 1`. For each number, either multiply `val` by it, divide `val` by it (exact fractions), or leave `val` alone. Count the choice
sequences that end with `val = k`.

## Background

**Only three primes.** Every number is between 1 and 6, so `val` is always `2^a · 3^b · 5^c` with whole (maybe negative) exponents. If `k` has any
other prime factor, the answer is 0.

**Count by exponents.** Multiplying adds the number's exponents, dividing subtracts them. So count the ways to reach each `(a, b, c)` after each
number. At most 19 numbers keep the exponents small (`|a| ≤ 38`, `|b|, |c| ≤ 19`), so there are few states.

## Approaches

### 1. Every number is at most 6, so the value is always 2^a * 3^b * 5^c; count the ways to reach each (a, b, c) one number at a time (multiply adds the number's exponents, divide subtracts them, skip keeps them), then read the count at k's exponents

**Complexity.** O(n · states).

<!-- code: exponent_states -->

## The general form

*Products of small numbers: track prime exponents instead of the value.*

- 3850 Count Sequences to K.
- 494 Target Sum.

## Edge cases

- `k` with a prime factor above 5 (0).
- Ones in `nums` (all three choices give the same value, but they count as different sequences).

## Related problems

- 494.
