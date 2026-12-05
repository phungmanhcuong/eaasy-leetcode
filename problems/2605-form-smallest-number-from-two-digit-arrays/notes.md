## The task

Two arrays of distinct non-zero digits. Return the smallest number that contains at least one digit from each array.

## Background

**One digit if possible.** A digit in both arrays counts for both; the smallest such digit wins.

**Otherwise two digits:** the smallest digit of each array, with the smaller one first.

## Approaches

### 1. If some digit is in both arrays, the smallest such digit is the answer; otherwise build a two-digit number from the smallest digit of each, smaller digit first

**Complexity.** O(n + m).

<!-- code: common_or_two_digits -->

## The general form

*Smallest number meeting rules: try the fewest digits first.*

- 2605 Form Smallest Number From Two Digit Arrays.
- 2578 Split With Minimum Sum.

## Edge cases

- A shared digit.

## Related problems

- 2578.
