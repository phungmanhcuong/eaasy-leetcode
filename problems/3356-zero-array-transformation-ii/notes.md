## The task

Query `[l, r, val]` may lower each index in its range by up to `val`. Queries are used in order. Return the fewest queries (from the start)
that can make every number 0, or −1.

## Background

**Add queries only when needed.** Walk the indexes from left to right. Keep how much the queries used so far can lower the current index (a
difference array handles ranges). If it is not enough, add the next query, and repeat. A query whose range is already behind us does not
help, but it still counts as used.

The count of queries used when we reach the end is the answer.

## Approaches

### 1. Walk the indexes left to right, keeping how much the queries used so far can lower the current index; whenever that is not enough, add the next query; the number of queries added at the end is the answer

**Complexity.** O(n + q).

<!-- code: add_queries_as_needed -->

## The general form

*"Fewest prefix of updates": sweep once and add updates lazily with a difference array (or binary search the count).*

- 3356 Zero Array Transformation II.
- 3355 Zero Array Transformation I.

## Edge cases

- Already all zero (0).

## Related problems

- 3355.
