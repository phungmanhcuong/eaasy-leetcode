## The task

Each query sets `nums[pos] = x`. After each query, find the largest sum of a subsequence with no two neighbouring indexes (the empty one
counts, so the answer is at least 0). Return the sum of all answers, modulo 10⁹ + 7.

## Background

**This is House Robber with updates.** Recomputing the whole DP after each change is too slow.

**A segment tree that remembers its ends.** For each range, store the best sum in 4 versions, depending on whether the first and last
element may be taken. To join two halves, the two inner ends touch, so at most one of them may be taken:

```text
join[a][b] = max(left[a][off] + right[free][b],  left[a][free] + right[off][b])
```

An update changes one leaf and re-joins the nodes above it. The root's "both ends free" value is the answer.

## Approaches

### 1. A segment tree where each node stores the best non-adjacent sum for its range in 4 versions (first and last element allowed or not); two halves join as long as the touching ends are not both taken; each update fixes one path, and the root gives the answer

**Complexity.** O((n + q) log n).

<!-- code: end_state_tree -->

## The general form

*A DP with updates: put it in a segment tree, storing a small state for each end of every range.*

- 3165 Maximum Sum of Subsequence With Non-adjacent Elements.
- 198 House Robber.

## Edge cases

- All numbers negative (0).

## Related problems

- 198.
