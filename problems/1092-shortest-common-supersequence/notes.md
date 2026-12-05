## The task

Return a shortest string that has both `str1` and `str2` as **subsequences**. Any shortest one is accepted.

## Background

**Supersequence and common subsequence are dual.** Write the two strings into one, sharing as many
characters as possible. The shared characters form a common subsequence, so

```text
|SCS| = |str1| + |str2| − |LCS|
```

and a shortest supersequence is obtained by taking a **longest common subsequence** and inserting the
remaining characters of both strings around it, in order.

**Two phases.**

1. **Fill the LCS table** (1143): `lcs[i][j]` for prefixes of lengths `i` and `j`.
2. **Reconstruct by walking the table backwards** from `(m, n)`:

```text
equal last characters      → write it once; i −= 1, j −= 1
lcs[i−1][j] ≥ lcs[i][j−1]  → write str1[i−1]; i −= 1        (that character is not needed for the LCS)
otherwise                  → write str2[j−1]; j −= 1
finally copy what is left of either string;  reverse
```

The full table (not just two rows) is needed because the walk consults earlier rows.

**Why not build strings in the DP.** Storing the best supersequence string in every cell works but costs
O(m · n · (m + n)) time and memory; the table-then-backtrack scheme is the standard way to recover an
optimal *object* from a DP that computes an optimal *value* (also in 72 for the edit script, 300 for the
LIS itself, 943).

**Checking.** Several shortest supersequences exist: the tests verify the length and both subsequence
relations.

## Approaches

### 1. Build the LCS table, then walk it backwards: common characters are written once, all others are copied

**Complexity.** O(m · n) time and space.

<!-- code: lcs_and_backtrack -->

## The general form

See the table in [problem 1035](../1035-uncrossed-lines/README.md): DP over pairs of prefixes.

- 1092 Shortest Common Supersequence (reconstruct from the LCS table).
- 1143 Longest Common Subsequence, 1035 Uncrossed Lines.
- 583 Delete Operation for Two Strings (`m + n − 2·LCS`).
- 72 Edit Distance (with the edit script by the same backtracking).
- 943 Find the Shortest Superstring (substrings instead of subsequences: a different, harder problem).

## Edge cases

- No common character (plain concatenation).
- One string a subsequence of the other (the longer string).
- Equal strings.
- Many optimal answers.

## Related problems

- 1143 Longest Common Subsequence, 583, 72 Edit Distance.
