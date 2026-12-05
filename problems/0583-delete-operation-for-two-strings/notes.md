## The task

In one step you may delete one character from either of two words. Return the minimum number of steps needed to
make the two words equal.

## Background

**What survives is a common subsequence.** After the deletions, the two words are the same string, and that
string is a subsequence of both. To delete as little as possible, keep as much as possible: a **longest common
subsequence** (problem 1143). Everything else goes:

```text
deletions = (len(word1) − LCS) + (len(word2) − LCS) = m + n − 2·LCS
```

The problem is LCS with a different way of reporting the result.

**The LCS recurrence** on prefixes `i` and `j`:

```text
last letters equal:    L(i, j) = L(i−1, j−1) + 1
otherwise:             L(i, j) = max( L(i−1, j), L(i, j−1) )
```

One row of the table suffices if the diagonal value is saved before it is overwritten.

**Direct DP.** Counting deletions instead of kept letters gives the edit-distance shape (problem 72) with only
the delete operation:

```text
D(i, 0) = i,  D(0, j) = j
last letters equal:    D(i, j) = D(i−1, j−1)
otherwise:             D(i, j) = 1 + min( D(i−1, j), D(i, j−1) )
```

The two tables are related cell by cell by `D = i + j − 2L`.

**One family.** Edit distance (insert, delete, replace), delete distance (this problem), LCS, shortest common
supersequence (1092: `m + n − LCS`), minimum ASCII delete sum (712: weighted deletions), and the diff of two
files are all the same two-prefix DP with different costs.

## Approaches

### 1. Keep a longest common subsequence: answer = m + n - 2 * LCS

**Complexity.** O(m·n) time, O(n) space.

**Choose it when** asked this question; say why the reduction holds.

<!-- code: via_lcs -->

### 2. Direct DP on the number of deletions

**Complexity.** O(m·n) time, O(n) space.

**Choose it when** you want the edit-distance formulation.

<!-- code: delete_distance_dp -->

## The general form

*DP over prefixes of two strings:*

| Problem | Operations / objective | Relation to LCS |
|---|---|---|
| 1143 Longest Common Subsequence | keep the most | LCS |
| 583 Delete Operation for Two Strings | deletions in both | m + n − 2·LCS |
| 1092 Shortest Common Supersequence | shortest string containing both | m + n − LCS |
| 712 Minimum ASCII Delete Sum | weighted deletions | weighted LCS |
| 72 Edit Distance | insert, delete, replace | (replace changes the diagonal cost) |
| 516 Longest Palindromic Subsequence | LCS with the reverse | LCS(s, reverse(s)) |

## Edge cases

- Equal words (0).
- No common letter (delete everything: m + n).
- One word a subsequence of the other.
- Repeated letters.

## Related problems

- 1143 Longest Common Subsequence, 72 Edit Distance, 712 Minimum ASCII Delete Sum for Two Strings, 1092.
