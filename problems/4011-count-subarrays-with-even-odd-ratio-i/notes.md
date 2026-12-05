## The task

Count the subarrays that have at least one odd number and whose ratio (even count) / (odd count) is at most `a / b`.

## Background

**No fractions.** `x / y ≤ a / b` with `y > 0` is the same as `b·x − a·y ≤ 0`. Give each even number the weight `b` and each odd number `−a`; the
condition is "weight sum ≤ 0".

**The `y > 0` rule takes care of itself.** A subarray with no odd numbers has weight sum `b · x > 0`, so it never passes.

**Prefix sums.** The subarray from `i` to `j − 1` has weight `P[j] − P[i]`. With at most 1000 numbers, check every pair.

## Approaches

### 1. Give each even number the weight b and each odd number the weight -a; a subarray is valid exactly when its weight sum is at most 0 (an all-even subarray always has a positive sum), so count pairs of prefix sums P[i] >= P[j] with i < j

**Complexity.** O(n²).

<!-- code: weighted_prefix_pairs -->

## The general form

*Ratio conditions on counts: cross-multiply into a weighted sum, then use prefix sums.*

- 4011 Count Subarrays With Even-Odd Ratio I.
- 525 Contiguous Array.

## Edge cases

- All even numbers (0).

## Related problems

- 4013.
