## The task

Is every integer from `left` to `right` inside at least one of the ranges?

## Background

**Check each point.** Everything is at most 50, so this is tiny. (For big inputs: sort the ranges and sweep, or a
difference array.)

## Approaches

### 1. For every integer from left to right, check that some range contains it

**Complexity.** O((right − left) · ranges).

<!-- code: check_each_point -->

## The general form

*Coverage of points by intervals: check each point, or a difference array for large inputs.*

- 1893 Check if All the Integers in a Range Are Covered.
- 1854 Maximum Population Year.

## Edge cases

- A point between ranges.

## Related problems

- 1854.
