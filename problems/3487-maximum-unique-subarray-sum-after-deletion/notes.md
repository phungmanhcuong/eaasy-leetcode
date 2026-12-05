## The task

Delete any numbers you like (but not all), then pick a subarray whose numbers are all different. Return the largest possible sum.

## Background

**Deleting removes all limits.** You can delete everything except one copy of each value you want, so the "subarray" can be any set of different
values.

- If some number is positive, take every different positive value once.
- If none is, the best is the largest single number.

## Approaches

### 1. Deleting lets us keep any set of distinct values in a row, so take every distinct positive value once; if there is none, the best is the largest single number

**Complexity.** O(n).

<!-- code: distinct_positives -->

## The general form

*When deleting is free, ask which items you would keep.*

- 3487 Maximum Unique Subarray Sum After Deletion.
- 1695 Maximum Erasure Value.

## Edge cases

- All numbers negative.
- Zeros (they add nothing).

## Related problems

- 1695.
