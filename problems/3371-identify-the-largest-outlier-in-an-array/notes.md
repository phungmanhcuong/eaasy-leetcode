## The task

All numbers except two are *special*. One of the two is the sum of the special numbers; the other is the *outlier*. Return the largest possible
outlier.

## Background

**Try each number as the outlier.** If `x` is the outlier, the other numbers are the special ones plus their sum `s`, so they add up to `2s`.
That means `s = (total − x) / 2`, and `s` must be another number in the array (a different copy if it equals `x`). A count map checks this
in O(1).

## Approaches

### 1. If x is the outlier, the rest adds up to twice the 'sum' number, so (total - x) / 2 must be another number in the array; count the values and try every x, keeping the largest that works

**Complexity.** O(n).

<!-- code: check_each_outlier -->

## The general form

*"One item is the sum of the others": total minus a candidate, then look the rest up.*

- 3371 Identify the Largest Outlier in an Array.
- 1991 Find the Middle Index in Array.

## Edge cases

- The sum number and the outlier are equal values.

## Related problems

- 1991.
