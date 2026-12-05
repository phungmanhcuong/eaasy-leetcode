## The task

Count the subarrays whose sum starts and ends with the digit `x`.

## Background

**Small input.** With at most 1500 numbers there are about a million subarrays. Grow each one from its start with a running sum. Check the last digit
first (`sum % 10`); only then find the first digit, which takes at most 13 divisions.

## Approaches

### 1. From each start, grow the subarray keeping its sum; it counts when the last digit (sum % 10) and the first digit (divide by 10 until one digit is left) both equal x

**Complexity.** O(n² · 13).

<!-- code: check_each_sum -->

## The general form

*Small input with a rule on each subarray's sum: running sums from each start.*

- 3969 Valid Subarrays With Matching Sum Digits I.
- 560 Subarray Sum Equals K.

## Edge cases

- One-digit sums (first digit = last digit).
- Sums above 2³¹ (use 64-bit integers).

## Related problems

- 560.
