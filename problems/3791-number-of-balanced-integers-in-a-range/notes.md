## The task

A number is *balanced* if it has at least two digits and the sum of its digits at odd positions equals the sum at even positions (positions counted
from the left, starting at 1). Count the balanced numbers from `low` to `high`.

## Background

**One running number.** Keep (odd-position sum) − (even-position sum); the number is balanced when it ends at 0. One-digit numbers can only reach 0
with the digit 0, which is not counted, so the "at least two digits" rule takes care of itself.

**Digit DP.** Count balanced numbers up to `x`, then subtract: `count(high) − count(low − 1)`. The state is the position, the difference, whether the
next digit sits at an odd or even position (it starts at odd once the number starts), and the usual "still on `x`'s digits" and "started" flags.

## Approaches

### 1. A number is balanced when (digits at odd positions) - (digits at even positions) is 0; count such numbers up to x with a digit DP that tracks that difference, the position parity and whether the number has started; answer = count(high) - count(low - 1)

**Complexity.** O(digits · 300 · 10).

<!-- code: alternating_sum_dp -->

## The general form

*Count numbers in a range by a digit rule: digit DP up to `x`, then subtract.*

- 3791 Number of Balanced Integers in a Range.
- 2999 Count the Number of Powerful Integers.

## Edge cases

- Ranges with only one-digit numbers (0).

## Related problems

- 3490, 3753.
