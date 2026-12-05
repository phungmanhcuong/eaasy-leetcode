## The task

For each query, return the longest subsequence whose sum is at most the query.

## Background

**Take the smallest numbers.** The order of a subsequence does not affect its sum, so the longest one under a limit uses
the smallest numbers. Sort, build prefix sums, and binary search each query.

## Approaches

### 1. To fit the most numbers under a limit, take the smallest ones; sort, build prefix sums, and binary search each query

**Complexity.** O((n + q) log n).

<!-- code: smallest_first -->

## The general form

*"As many as possible under a budget", many times: sort once, prefix sums, binary search.*

- 2389 Longest Subsequence With Limited Sum.
- 1833 Maximum Ice Cream Bars.

## Edge cases

- A query smaller than every number (0).

## Related problems

- 1833.
