## The task

Count the subarrays whose sum is odd, modulo 10⁹ + 7.

## Background

**Use prefix sums.** The sum of a subarray is `prefix[j] − prefix[i]`. It is odd exactly when one of the two
prefixes is odd and the other is even.

**So count as you go.** Keep how many earlier prefixes were even and how many were odd (the empty prefix, 0,
is even). At each position, if the current prefix is odd, every earlier even prefix gives an odd subarray,
and the other way round.

**Related prefix-count problems:** 560, 974, 1442.

## Approaches

### 1. A subarray sum is odd when the two prefix sums around it have different parity; count odd and even prefixes as you go

**Complexity.** O(n) time, O(1) space.

<!-- code: parity_counts -->

## The general form

*Count subarrays by a property of their sum: count matching prefix sums.*

- 1524 Number of Sub-arrays With Odd Sum.
- 560 Subarray Sum Equals K.
- 974 Subarray Sums Divisible by K.

## Edge cases

- All even numbers (0).
- One odd number.

## Related problems

- 560, 974.
