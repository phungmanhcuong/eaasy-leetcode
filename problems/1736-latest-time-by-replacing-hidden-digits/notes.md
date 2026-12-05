## The task

A time `"hh:mm"` has some digits hidden as `?`. Fill them to get the latest valid time (`00:00` to `23:59`).

## Background

**Fill from the left with the largest digit that still works.**

- First hour digit: `2`, unless the second hour digit is 4–9 (then `24` to `29` would be invalid): use `1`.
- Second hour digit: `3` if the first is `2`, otherwise `9`.
- Minutes: `5`, then `9`.

## Approaches

### 1. Fill each '?' with the largest digit allowed by the digits around it (hours up to 23, minutes up to 59)

**Complexity.** O(1).

<!-- code: largest_digits -->

## The general form

*Largest valid value with blanks: fill from the most important digit, using the largest allowed digit.*

- 1736 Latest Time by Replacing Hidden Digits.
- 2437 Number of Valid Clock Times.

## Edge cases

- All hidden (`23:59`).
- A second hour digit above 3 (the first must be 1).

## Related problems

- 2437.
