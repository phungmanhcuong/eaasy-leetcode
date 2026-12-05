## The task

All salaries are different. Return the average salary without the lowest and the highest one.

## Background

**Sum, then take out the two extremes.** Add everything up, subtract the smallest and the largest, and divide
by the number of salaries left (`n − 2`). One pass, no sorting.

## Approaches

### 1. Add up all salaries, subtract the smallest and the largest, divide by n - 2

**Complexity.** O(n) time, O(1) space.

<!-- code: drop_min_max -->

## The general form

*Totals without a few special items: compute the full total, then subtract them.*

- 1491 Average Salary Excluding the Minimum and Maximum Salary.
- 1619 Mean of Array After Removing Some Elements.

## Edge cases

- Three salaries (the average is the middle one).
- An average that is not a whole number.

## Related problems

- 1619.
