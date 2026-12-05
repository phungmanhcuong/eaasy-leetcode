## The task

A number is *special* if its 1-based index divides the array length `n`. Return the sum of the squares of the special
numbers.

## Background

**Check every index.** Keep the ones where `n % i == 0` and add up their squares.

## Approaches

### 1. Add the squares of the numbers at the 1-based indexes that divide n

**Complexity.** O(n).

<!-- code: divisor_indexes -->

## The general form

*Filter by an index rule, then sum.*

- 2778 Sum of Squares of Special Elements.
- 1588 Sum of All Odd Length Subarrays.

## Edge cases

- One number (index 1 always divides `n`).

## Related problems

- 1588.
