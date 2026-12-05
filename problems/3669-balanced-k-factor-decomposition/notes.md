## The task

Write `n` as a product of exactly `k` positive whole numbers so that the largest minus the smallest is as small as possible. Return any such list.

## Background

**Few choices.** `n ≤ 10⁵` and `k ≤ 5`. List the factors in non-decreasing order: each one divides what is left and is at least the previous one, and
all but the last are at most the square root of what is left. The last factor takes the rest. Try them all and keep the best.

## Approaches

### 1. Try every way to write n as a product of k factors in non-decreasing order (each factor is a divisor of what is left and at least the previous one); keep the one with the smallest max - min

**Complexity.** O(d^(k−1)) for `d` divisors.

<!-- code: factors_in_order -->

## The general form

*Split a number into a product of a few factors: backtrack over divisors in order.*

- 3669 Balanced K-Factor Decomposition.
- 254 Factor Combinations (paid; not in this repo).

## Edge cases

- `n` prime (factors of 1 are needed).

## Related problems

- 1492.
