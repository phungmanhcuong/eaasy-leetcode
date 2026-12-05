## The task

Design a structure over an array that answers: how many times does `value` appear between indexes `left` and `right`
(inclusive)?

## Background

**Keep each value's positions in a sorted list** (building them in index order makes them sorted automatically). A
query counts the positions inside `[left, right]` with two binary searches.

## Approaches

### 1. Store the sorted list of positions for each value; a query counts that value's positions inside [left, right] with two binary searches

**Complexity.** O(n) to build, O(log n) per query.

<!-- code: positions_per_value -->

## The general form

*Count one value in a range: positions per value, binary search the range.*

- 2080 Range Frequency Queries.
- 1157 Online Majority Element In Subarray.

## Edge cases

- A value that never appears (0).

## Related problems

- 1157.
