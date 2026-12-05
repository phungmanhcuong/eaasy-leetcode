## The task

Each query `[l, r]` may lower each index in its range by at most 1. Remove as many queries as possible so that the rest can still make every
number 0. Return how many can be removed, or −1.

## Background

**Use as few queries as possible.** Walk the indexes from left to right. Keep the queries that have already started in a heap, ordered by how
far right they reach.

**Which query to use?** When the current index needs more, every started query helps it equally. The one reaching furthest right also helps the
most indexes later, so use that one. If even that one ends before the current index, it is impossible.

Every query never used can be removed.

## Approaches

### 1. Walk the indexes left to right; keep the queries that have started in a max-heap by their right end; when the current index needs more, use the started query that reaches furthest right (it helps the most later); the unused queries can be removed

**Complexity.** O((n + q) log q).

<!-- code: reach_furthest -->

## The general form

*Choose the fewest intervals to cover demands: sweep left to right, always take the started interval that reaches furthest.*

- 3362 Zero Array Transformation III.
- 1024 Video Stitching.

## Edge cases

- Impossible (−1).

## Related problems

- 1024.
