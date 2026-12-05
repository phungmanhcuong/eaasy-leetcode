## The task

Replace a digit string by the sums of each pair of neighbouring digits (mod 10), so it gets one digit shorter. Repeat until two digits are left.
Are they equal?

## Background

**The string is short** (at most 100 digits), so just do it. For long strings, see
[problem 3463](../3463-check-if-digits-are-equal-in-string-after-operations-ii/README.md).

## Approaches

### 1. Replace the string by the sums of neighbouring digits mod 10 until two digits are left, then compare them

**Complexity.** O(n²).

<!-- code: shrink_until_two -->

## The general form

*Small input: simulate.*

- 3461 Check If Digits Are Equal in String After Operations I.
- 3463 Check If Digits Are Equal in String After Operations II.

## Edge cases

- Three digits (one round).

## Related problems

- 3463.
