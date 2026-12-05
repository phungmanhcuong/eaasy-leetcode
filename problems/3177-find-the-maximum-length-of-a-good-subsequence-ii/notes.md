## The task

Same as [problem 3176](../3176-find-the-maximum-length-of-a-good-subsequence-i/README.md), with up to 5000 numbers: the longest subsequence
with at most `k` neighbouring pairs that differ.

## Background

**Only the last value matters.** Instead of the last index, keep for each value (and each change count `j`) the longest good subsequence
ending with that value. Also keep `best[j]`, the longest ending with **any** value.

**A new number `x`:**

- continues a subsequence that ends with `x`: no new change;
- or follows the best subsequence of any value with `j − 1` changes: one more change.

(If that best one also ends with `x`, the first option is at least as good, so this is safe.)

## Approaches

### 1. Keep, for each value and each change count j, the longest good subsequence ending with that value; a new number x either continues its own value (no change) or follows the best subsequence of any value with j - 1 changes

**Complexity.** O(n · k).

<!-- code: by_value_dp -->

## The general form

*Subsequence DP where only the last value matters: key the DP by value, plus a "best over all values".*

- 3177 Find the Maximum Length of a Good Subsequence II.
- 3176 Find the Maximum Length of a Good Subsequence I.

## Edge cases

- All values equal.

## Related problems

- 3176.
