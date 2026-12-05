## The task

For each `i`, return (number of distinct values in `nums[0..i]`) − (number of distinct values in `nums[i+1..]`).

## Background

**Two passes.** From the right, count the distinct values of each suffix. From the left, count the distinct values of each
prefix. Subtract.

## Approaches

### 1. Count the distinct values of every suffix from the right; then walk from the left counting distinct values of the prefix; the answer at i is prefix count minus the count of the suffix after i

**Complexity.** O(n).

<!-- code: distinct_both_sides -->

## The general form

*Questions about "everything before" and "everything after": one pass from each side.*

- 2670 Find the Distinct Difference Array.
- 238 Product of Array Except Self.

## Edge cases

- All values equal.

## Related problems

- 238.
