## The task

Return the **number** of longest strictly increasing subsequences of an array.

## Background

**Counting optimal solutions: carry a count next to the optimum.** Take the O(n²) DP of
[problem 300](../0300-longest-increasing-subsequence/README.md) and give every state a second number:

```text
length[i] = longest increasing subsequence ending at i
count[i]  = how many subsequences of that length end at i
```

When `j < i` and `nums[j] < nums[i]`, the candidate length is `length[j] + 1`:

| Candidate vs `length[i]` | Action |
|---|---|
| longer | `length[i]` = candidate; `count[i] = count[j]` (the old ways are obsolete) |
| equal | `count[i] += count[j]` (more ways to reach the same optimum) |
| shorter | ignore |

The answer sums `count[i]` over all `i` whose length equals the global maximum. This **replace / add / ignore**
rule is how any optimisation DP becomes a "number of optimal solutions" DP: shortest paths (1976), knapsack,
edit distance.

**Faster: a structure that merges (length, count) pairs.** For each element we need *the best pair among all
earlier elements with a smaller value*: a prefix query over values. A Fenwick tree (or segment tree) indexed by
the **rank** of the value stores in each node the merged pair of its range, where merging two pairs uses the
same rule (longer wins; equal lengths add counts). Query the ranks below `x`, add one to the length, insert at
`x`'s rank. O(n log n).

A Fenwick tree normally needs an invertible operation; here it works because only **prefix** queries are made
and values are only ever merged in, never removed.

**Why the patience-sorting method of problem 300 does not count directly.** The `tails` array keeps one
representative per length and forgets how many subsequences there were; counting needs per-pile prefix sums and
a second binary search (possible, intricate).

## Approaches

### 1. DP with two arrays: the longest length ending at i and the number of such subsequences

**Complexity.** O(n²) time, O(n) space; n ≤ 2000.

**Choose it when** asked this question.

<!-- code: dp_length_and_count -->

### 2. Fenwick tree over value ranks storing (best length, number of ways)

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** `n` is large.

<!-- code: fenwick_tree -->

## The general form

*Count the optimal solutions: extend the DP value to (optimum, ways) with the replace / add / ignore rule.*

- 673 Number of Longest Increasing Subsequence.
- 1976 Number of Ways to Arrive at Destination (Dijkstra with counts).
- 1301 Number of Paths with Max Score (grid DP with counts).
- 300 Longest Increasing Subsequence (the optimum alone).
- 2407 Longest Increasing Subsequence II (segment tree over values, with a window).

## Edge cases

- All elements equal (every single element is a longest subsequence).
- Strictly decreasing input (n subsequences of length 1).
- Equal values (not increasing: the comparison is strict, the query covers ranks strictly below).
- Counts that multiply along the chain.

## Related problems

- 300 Longest Increasing Subsequence, 1976, 674 Longest Continuous Increasing Subsequence, 2407.
