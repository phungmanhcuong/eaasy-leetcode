## The task

Count the numbers that have at least one strictly smaller and one strictly bigger number in the array.

## Background

**That means: not the minimum and not the maximum.** Find both, then count the numbers strictly between them.

## Approaches

### 1. A number has something smaller and something bigger exactly when it is neither the minimum nor the maximum

**Complexity.** O(n).

<!-- code: between_min_and_max -->

## The general form

*"Has something smaller and bigger": compare with the min and the max.*

- 2148 Count Elements With Strictly Smaller and Greater Elements.
- 1491 Average Salary Excluding the Minimum and Maximum Salary.

## Edge cases

- All numbers equal (0).

## Related problems

- 1491.
