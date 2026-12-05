## The task

`nums` is sorted. Nodes `i` and `j` are linked if their numbers differ by at most `maxDiff`. For each query, can you get from `u` to `v`?

## Background

**Groups are runs.** In a sorted list, you can walk between neighbours whose gap is at most `maxDiff`. A bigger gap cannot be crossed by any link
(every link across it would be even longer). So the groups are runs separated by big gaps.

## Approaches

### 1. The numbers are sorted, so each connected group is a run of neighbours whose gaps are at most maxDiff; give each index its group number and compare the numbers for each query

**Complexity.** O(n + q).

<!-- code: group_ids -->

## The general form

*Connectivity on a sorted line: groups are runs split by gaps that are too big.*

- 3532 Path Existence Queries in a Graph I.
- 3534 Path Existence Queries in a Graph II.

## Edge cases

- A query from a node to itself.

## Related problems

- 3534.
