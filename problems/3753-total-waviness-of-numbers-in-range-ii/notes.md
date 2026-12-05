## The task

Same as [problem 3751](../3751-total-waviness-of-numbers-in-range-i/README.md) (total peaks and valleys over a range), with numbers up to 10¹⁵.

## Background

**Digit DP up to `x`.** Count the total waviness of all numbers from 1 to `x`, then subtract: `F(num2) − F(num1 − 1)`.

**What to remember.** The last two digits (if the number has started). When a new digit arrives, the previous digit has both neighbours, so we can
tell whether it was a peak or a valley.

**Adding up.** The DP returns two things for the remaining places: how many numbers complete it, and their total waviness. A peak found now counts once
for every number that completes it.

## Approaches

### 1. Count total waviness up to x with a digit DP that remembers the last two digits; each new digit decides whether the previous digit was a peak or a valley; the DP returns both how many numbers continue and how much waviness they add; the answer is F(num2) - F(num1 - 1)

**Complexity.** O(digits · 100 · 10).

<!-- code: digit_dp_peaks -->

## The general form

*Sum of a digit property over a huge range: digit DP that returns (count, total), with the last few digits in the state.*

- 3753 Total Waviness of Numbers in Range II.
- 233 Number of Digit One.

## Edge cases

- Ranges with only small numbers (0).

## Related problems

- 3751, 3490.
