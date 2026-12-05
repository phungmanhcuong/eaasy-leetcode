## The task

A number made only of the digits 6 and 9. Change **at most one** digit (6 → 9 or 9 → 6) to make the number
as large as possible.

## Background

**Change the leftmost 6 into a 9.** A digit further left is worth more (thousands beat hundreds). Turning a
9 into a 6 only makes the number smaller, so the only useful change is 6 → 9, and it should be the leftmost
6. If there is no 6, leave the number as it is.

**Related "make the biggest number with one change" problems:** 670 (maximum swap), 1432, 2566.

## Approaches

### 1. Change the leftmost 6 into a 9 (if there is one)

**Complexity.** O(number of digits).

<!-- code: first_six -->

## The general form

*Greedy on digits: a change further left matters more.*

- 1323 Maximum 69 Number.
- 670 Maximum Swap.
- 2566 Maximum Difference by Remapping a Digit.

## Edge cases

- No 6 at all (unchanged).
- A single digit.

## Related problems

- 670, 2566.
