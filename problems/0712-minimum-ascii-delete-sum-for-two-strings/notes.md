## The task

Delete characters from two strings so that they become equal, minimising the **sum of the ASCII codes** of the
deleted characters.

## Background

[Problem 583](../0583-delete-operation-for-two-strings/README.md) with a **cost per character** instead of a
count. The two-string DP is unchanged; only the numbers added differ.

**Direct DP on the cost.** `dp[i][j]` = minimum cost to make `s1[0 … i)` and `s2[0 … j)` equal.

```text
dp[0][j] = sum of s2[0 … j)             (delete everything)
dp[i][0] = sum of s1[0 … i)
s1[i−1] == s2[j−1]:   dp[i][j] = dp[i−1][j−1]                              keep both
otherwise:            dp[i][j] = min(dp[i−1][j] + s1[i−1],  dp[i][j−1] + s2[j−1])   delete one
```

When the characters match, keeping them is never worse than deleting either (deleting costs something and
gains no flexibility), so the first case needs no `min`.

**The complementary view: what is kept.** The characters that survive form a **common subsequence**. Deleting
costs the least when the survivors are worth the most:

```text
answer = (ASCII sum of s1) + (ASCII sum of s2) − 2 · (largest ASCII sum of a common subsequence)
```

This is the LCS DP (problem 1143) maximising a weight instead of a length. Note that the *longest* common
subsequence is not necessarily the heaviest: for `aaaaazzzz` and `zzzzaaaaa` the choice is between `aaaaa`
(weight 485) and the shorter `zzzz` (weight 488). The DP must maximise the weight directly.

**Space.** Each row depends on the previous row only: one array plus the diagonal value suffices for the cost
DP.

## Approaches

### 1. DP on prefixes: the cheapest deletions that make the two prefixes equal

**Complexity.** O(m·n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp_delete_cost -->

### 2. Keep the common subsequence with the largest ASCII sum; delete everything else

**Complexity.** O(m·n) time and space.

**Choose it when** you see the problem as a weighted LCS.

<!-- code: max_common_ascii -->

## The general form

See the two-string DP table in [problem 583](../0583-delete-operation-for-two-strings/README.md).

| Problem | Operations | Cost |
|---|---|---|
| 1143 Longest Common Subsequence | keep | +1 per kept pair (maximise) |
| 583 Delete Operation for Two Strings | delete | 1 each |
| 712 Minimum ASCII Delete Sum | delete | ASCII code |
| 72 Edit Distance | insert, delete, replace | 1 each |
| 1035 Uncrossed Lines, 1458 Max Dot Product of Two Subsequences | keep pairs | count / product |

## Edge cases

- Equal strings (0).
- No common character (delete everything).
- One string a subsequence of the other.
- A heavy single character against a longer light subsequence.

## Related problems

- 583 Delete Operation for Two Strings, 1143 Longest Common Subsequence, 72 Edit Distance.
