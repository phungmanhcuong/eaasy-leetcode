## The task

Find the longest strictly increasing subsequence where each step goes up by at most `k`.

## Background

**DP keyed by the last value.** `best[v]` = the longest valid subsequence ending with value `v`. A new number `x` can follow
any subsequence ending at a value from `x − k` to `x − 1`, so `best[x] = 1 + max(best[x − k .. x − 1])`.

**A range maximum, fast.** Values go up to 10⁵, and checking every value in the range would be too slow. A segment tree
over the values answers "max over a range" and "update one value" in O(log max).

## Approaches

### 1. best[v] = the longest valid subsequence ending with value v; a new number x extends the best one ending at a value in [x - k, x - 1]; a segment tree over values gives that range maximum quickly

**Complexity.** O(n log max).

<!-- code: max_tree_over_values -->

## The general form

*DP where each step takes the best over a range of earlier values: a segment tree over values.*

- 2407 Longest Increasing Subsequence II.
- 300 Longest Increasing Subsequence.

## Edge cases

- Steps bigger than `k` break the chain.
- Equal values (strictly increasing, so they cannot follow each other).

## Related problems

- 300.
