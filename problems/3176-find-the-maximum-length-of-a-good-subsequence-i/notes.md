## The task

A subsequence is *good* if at most `k` neighbouring pairs in it are different. Return the length of the longest good subsequence.

## Background

**DP on the last index and the changes used.** `best[i][j]` is the longest good subsequence that ends at index `i` and has `j` changes. It
extends an earlier one ending at `p`: same value, no new change; different value, one more change.

The array is small here (at most 500), so this simple DP is fast enough. For the big version, see
[problem 3177](../3177-find-the-maximum-length-of-a-good-subsequence-ii/README.md).

## Approaches

### 1. best[i][j] = longest good subsequence ending at index i that uses j changes; extend from any earlier index, adding a change when the values differ

**Complexity.** O(n² · k).

<!-- code: end_and_changes -->

## The general form

*Longest subsequence with a budget of "bad steps": DP on (last item, budget used).*

- 3176 Find the Maximum Length of a Good Subsequence I.
- 3177 Find the Maximum Length of a Good Subsequence II.

## Edge cases

- `k = 0` (only equal values).

## Related problems

- 3177.
