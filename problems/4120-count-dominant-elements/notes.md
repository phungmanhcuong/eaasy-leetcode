## The task

A number is *dominant* if it is at least the average of its neighbours (one or two of them). A lone number is dominant. Count the dominant numbers.

## Background

**No fractions.** Compare `x · (number of neighbours)` with the neighbours' sum.

## Approaches

### 1. Compare each number with the average of the neighbours it has (one or two), using whole numbers: 2 * x >= left + right when there are two

**Complexity.** O(n).

<!-- code: compare_with_neighbours -->

## The general form

*Comparisons with an average: multiply instead of dividing.*

- 4120 Count Dominant Elements.
- 1588 Sum of All Odd Length Subarrays.

## Edge cases

- One number (dominant).

## Related problems

- 4088.
