## The task

Build a number with exactly `num` digits whose digits add up to `sum`, making the sum of the squares of its digits as large as possible. Among the
best, return the largest number (as a string), or an empty string if it is impossible.

## Background

**Bunch the sum together.** Moving 1 from a smaller digit to a bigger one raises the sum of squares. So use as many 9s as possible, then the
leftover, then zeros. Putting the big digits first also gives the largest number. If `sum > 9 · num`, no number works.

## Approaches

### 1. Squares grow faster than the digits, so packing the sum into as many 9s as possible gives the biggest sum of squares; write the 9s first, then the leftover digit, then zeros (the biggest number among the best); impossible if the sum is more than 9 per digit

**Complexity.** O(num).

<!-- code: nines_first -->

## The general form

*Maximise a sum of squares under a fixed total: make the parts as uneven as allowed.*

- 3723 Maximize Sum of Squares of Digits.
- 1798 Maximum Number of Consecutive Values You Can Make.

## Edge cases

- `sum > 9 · num` (empty string).

## Related problems

- 3560.
