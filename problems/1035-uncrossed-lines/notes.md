## The task

Two rows of numbers are written one above the other. A line may join `nums1[i]` and `nums2[j]` if the values
are equal; lines may not cross or share an endpoint. Return the maximum number of lines.

## Background

**Recognise the disguise: longest common subsequence.** Lines `(i₁, j₁)` and `(i₂, j₂)` do not cross exactly
when `i₁ < i₂ ⇔ j₁ < j₂`. So a set of non-crossing lines is a sequence of matched pairs increasing in both
rows: a **common subsequence**. The maximum number of lines is the LCS length (1143).

**The LCS recurrence.** `best[i][j]` for the first `i` elements of `nums1` and the first `j` of `nums2`:

```text
equal last elements:   best[i][j] = best[i−1][j−1] + 1
otherwise:             best[i][j] = max(best[i−1][j], best[i][j−1])
```

Matching equal last elements is always optimal (an exchange argument: any solution that does not use both
can be changed to match them without losing a line).

**Space.** Each row needs only the previous one: O(min(m, n)).

**The two-sequence DP family** (state = a prefix of each sequence): 1143 (LCS), 72 (edit distance), 583 /
712 (deletions to make equal), 718 (longest common **substring**: reset on mismatch), 97 (interleaving), 115.

## Approaches

### 1. The lines are a common subsequence: classic LCS DP with two rows

**Complexity.** O(m · n) time, O(n) space.

<!-- code: lcs_rolling_rows -->

## The general form

*Align two sequences: DP over pairs of prefixes.*

| Problem | Recurrence on a match / mismatch |
|---|---|
| 1143 LCS, 1035 Uncrossed Lines | +1 diagonal / max of left and up |
| 72 Edit Distance | diagonal / 1 + min of three |
| 718 Maximum Length of Repeated Subarray | +1 diagonal / 0 |
| 583 Delete Operation for Two Strings | `m + n − 2·LCS` |
| 1092 Shortest Common Supersequence | `m + n − LCS`, with reconstruction |

## Edge cases

- No common value (0).
- Identical arrays.
- Reversed arrays (1 if any value is shared).
- Repeated values (each element used at most once).

## Related problems

- 1143 Longest Common Subsequence, 72 Edit Distance, 718.
