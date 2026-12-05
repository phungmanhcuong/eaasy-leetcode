## The task

Each query `[index, k]` marks `nums[index]`, then marks the `k` smallest unmarked numbers (smaller index first on ties). After each query,
return the sum of the unmarked numbers.

## Background

**Sort once.** The "smallest unmarked" order never changes, so sort the indexes by (value, index) at the start. A pointer walks this list;
it skips numbers that were already marked by the first part of a query. Since the pointer only moves forward, the total work is O(n).

**Keep the sum.** Start with the total and subtract each number when it gets marked.

## Approaches

### 1. Sort the indexes by (value, index) once; a pointer walks this order to find the smallest unmarked numbers; keep the sum of unmarked numbers and subtract as you mark

**Complexity.** O(n log n + q).

<!-- code: sorted_pointer -->

## The general form

*"Take the smallest remaining" many times: sort once and move a pointer, skipping used items.*

- 3080 Mark Elements on Array by Performing Queries.
- 2593 Find Score of an Array After Marking All Elements.

## Edge cases

- `k` larger than the unmarked count (mark everything).

## Related problems

- 2593.
