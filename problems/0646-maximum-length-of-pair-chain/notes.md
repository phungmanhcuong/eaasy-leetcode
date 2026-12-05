## The task

Each pair `[a, b]` has `a < b`. Pair `[c, d]` can **follow** pair `[a, b]` when `b < c`. Pairs may be used in
any order. Return the length of the longest chain.

## Background

**This is interval scheduling.** Read each pair as an interval; a chain is a set of pairwise disjoint
intervals (with strict separation: touching is not allowed here), and the order of the input is irrelevant. The
maximum number of disjoint intervals is found by the greedy of
[problem 435](../0435-non-overlapping-intervals/README.md):

```text
sort by the right end;   take a pair whenever it starts after the end of the last pair taken
```

*Why:* among all pairs that could start the chain, the one that **ends earliest** leaves the most room for the
rest; any optimal chain can have its first pair replaced by it without losing length (exchange argument), and
the reasoning repeats.

**The comparison is strict** (`start > lastEnd`): `[1, 2]` and `[2, 3]` do **not** chain. In problem 435
touching intervals were compatible (`≥`); in 452 touching balloons shared an arrow. The three problems differ
in exactly this character.

**The DP alternative.** Sort by the left end and compute, as in the longest increasing subsequence (problem
300), `best[i]` = longest chain ending with pair `i`. O(n²), no greedy insight required; it is the method that
survives when pairs carry weights (1235).

## Approaches

### 1. Sort by the second number; take every pair that starts after the last taken pair ends

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: greedy_earliest_end -->

### 2. Sort by the first number; longest chain ending at each pair

**Complexity.** O(n²) time, O(n) space (n ≤ 1000).

**Choose it when** deriving the solution, or when the greedy argument is not at hand.

<!-- code: dp_longest_chain -->

## The general form

See the interval table in [problem 435](../0435-non-overlapping-intervals/README.md) and the chain table in
[problem 300](../0300-longest-increasing-subsequence/README.md).

| Problem | Compatible when | Asked for |
|---|---|---|
| 646 Maximum Length of Pair Chain | next start > last end | longest chain |
| 435 Non-overlapping Intervals | next start ≥ last end | fewest removals |
| 452 Minimum Number of Arrows | (groups share a point) | fewest groups |
| 354 Russian Doll Envelopes | both coordinates larger | longest chain: sort + LIS |
| 1235 Maximum Profit in Job Scheduling | next start ≥ last end, weighted | DP + binary search |

## Edge cases

- Pairs that touch (`[1, 2]`, `[2, 3]`): not chainable.
- Identical or nested pairs.
- A single pair.
- A long pair that starts first and blocks several short ones.

## Related problems

- 435 Non-overlapping Intervals, 300 Longest Increasing Subsequence, 452, 1235 Maximum Profit in Job Scheduling.
