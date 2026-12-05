## The task

Insert the digit `x` somewhere in the number `n` (given as a string, possibly negative) to make the result as large
as possible.

## Background

**Earlier digits matter most.**

- **Positive number:** put `x` just before the first digit **smaller** than `x`. Before that, every digit is at
  least `x`, so putting `x` there would make the number smaller.
- **Negative number:** we want the absolute value as **small** as possible, so put `x` before the first digit
  **larger** than `x`.

If no such digit exists, `x` goes at the end.

## Approaches

### 1. For a positive number, insert x before the first digit smaller than x; for a negative number, before the first digit larger than x

**Complexity.** O(n).

<!-- code: first_place_to_insert -->

## The general form

*Make a number largest with one insertion or change: the first position where it helps wins.*

- 1881 Maximum Value after Insertion.
- 1323 Maximum 69 Number.

## Edge cases

- Negative numbers (the rule flips).
- Insert at the very end.

## Related problems

- 1323.
