## The task

Pick exactly `k` subarrays that do not overlap, each with at least `m` numbers. Return the largest possible total sum.

## Background

**DP over pieces.** `best[t][i]` is the largest sum of `t` pieces inside the first `i` numbers. Either number `i` is not in the last piece
(`best[t][i − 1]`), or the `t`-th piece ends at `i` and starts at some `j ≤ i − m`: `best[t − 1][j] + prefix[i] − prefix[j]`.

**Make it fast.** As `i` grows, one more start `j` becomes allowed. Keep the running maximum of `best[t − 1][j] − prefix[j]`, so each step is O(1).

## Approaches

### 1. best[t][i] = largest sum of t pieces inside the first i numbers; the t-th piece ends at i and starts at some j <= i - m, so keep the running max of best[t-1][j] - prefix[j]

**Complexity.** O(k · n).

<!-- code: k_pieces -->

## The general form

*Pick `k` non-overlapping pieces with a length rule: DP over (pieces, prefix), with a running max for the best start.*

- 3473 Sum of K Subarrays With Length at Least M.
- 689 Maximum Sum of 3 Non-Overlapping Subarrays.

## Edge cases

- All numbers negative (some pieces must still be taken).

## Related problems

- 689.
