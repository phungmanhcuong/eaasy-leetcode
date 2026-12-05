## The task

Each query `[l, r, val]` may subtract `val` from any chosen indexes in its range (or none). Queries are used in order. Return the fewest queries
from the start that can make every number exactly 0, or −1.

## Background

**Each index on its own.** Index `i` reaches 0 when some of the queries covering it add up to exactly `nums[i]`. That is a subset-sum question.

**Add queries one at a time.** For each index, keep the set of sums it can reach (a bitset; values are at most 1000). A new query adds its value to
every reachable sum of each index it covers. Stop at the first query after which every index can reach its own value.

## Approaches

### 1. Each index is on its own: it reaches 0 when some of the queries covering it add up to exactly its value; add queries one at a time, updating each index's set of reachable sums, and stop when every index can reach its value

**Complexity.** O(q · n · V).

<!-- code: reachable_sums -->

## The general form

*"Exact total from a subset", growing over time: keep a bitset of reachable sums and shift it in.*

- 3489 Zero Array Transformation IV.
- 416 Partition Equal Subset Sum.

## Edge cases

- Already all zero (0).
- A value no subset can hit (−1).

## Related problems

- 3356, 416.
