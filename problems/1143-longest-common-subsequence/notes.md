## The task

Return the length of the longest **common subsequence** of two strings (characters in the same relative
order in both, not necessarily adjacent).

## Background

**The canonical two-sequence DP.** Let `L[i][j]` be the LCS of the first `i` characters of `text1` and the
first `j` of `text2`. Look at the two last characters:

```text
equal:      L[i][j] = L[i−1][j−1] + 1                 match them
different:  L[i][j] = max(L[i−1][j], L[i][j−1])       one of them is not used
L[0][j] = L[i][0] = 0
```

**Why matching equal last characters is safe.** If an optimal common subsequence does not pair the two last
characters with each other, at most one of them is used; re-pairing it with the other last character keeps
the length. So `L[i−1][j−1] + 1` is optimal whenever they are equal.

**Why the three options suffice when they differ.** They cannot both be the last matched pair, so at least
one of them is unused.

**Space.** A row depends only on the previous row: two arrays of length `n + 1` (or one array plus a saved
diagonal value). The full table is needed only to **reconstruct** the subsequence (see 1092).

**Suffix formulation.** The recursion `lcs(i, j)` on suffixes is the mirror image; memoised it is the same
O(m · n). In Python the recursion depth (up to 2,000) makes the table version preferable.

**Faster in special cases.** If one string has distinct characters, LCS reduces to a longest increasing
subsequence in O(n log n) (1713). Bit-parallel algorithms give O(m · n / 64).

**Applications.** `diff` tools, DNA alignment, and the problems in the table below.

## Approaches

### 1. DP over pairs of prefixes, keeping two rows

**Complexity.** O(m · n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp_two_rows -->

### 2. Memoised recursion on (i, j): the LCS of the suffixes starting there

**Complexity.** O(m · n) time and space.

**Choose it when** the recursive definition is the starting point (the Python file tabulates the same
suffix recurrence to stay within the recursion limit).

<!-- code: memo_top_down -->

## The general form

See the table in [problem 1035](../1035-uncrossed-lines/README.md).

- 1143 Longest Common Subsequence.
- 1035 Uncrossed Lines (the same problem on arrays).
- 583 Delete Operation for Two Strings, 712 Minimum ASCII Delete Sum.
- 1092 Shortest Common Supersequence, 72 Edit Distance.
- 516 Longest Palindromic Subsequence (LCS of the string and its reverse).

## Edge cases

- No common character (0).
- Identical strings.
- One string a subsequence of the other.
- Repeated characters (each position used once).

## Related problems

- 1035, 583, 72 Edit Distance, 516.
