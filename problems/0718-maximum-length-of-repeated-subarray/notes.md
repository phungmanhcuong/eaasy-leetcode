## The task

Return the maximum length of a **contiguous** subarray that appears in both arrays.

## Background

The *longest common substring* problem (on integer arrays). Compare with the longest common **subsequence**
(1143): there gaps are allowed and a mismatch keeps the best value so far; here a mismatch **breaks** the run.

**DP: longest common suffix of prefixes.** Let `dp[i][j]` be the length of the longest common subarray that
**ends** at `nums1[i − 1]` and at `nums2[j − 1]`:

```text
nums1[i−1] == nums2[j−1]:   dp[i][j] = dp[i−1][j−1] + 1
otherwise:                  dp[i][j] = 0
answer = the maximum over the whole table
```

Two differences from the subsequence DP: the mismatch case is `0` (not a `max` of neighbours), and the answer
is the **maximum cell** (not the last cell). One row suffices if `j` runs from right to left, so that
`dp[j − 1]` is still the previous row's value.

**The same thing, seen along diagonals.** A cell depends only on its upper-left neighbour: each diagonal of the
table is independent and corresponds to one **alignment** (offset) of the two arrays. Slide one array along the
other; for each offset, scan the overlapping part and track the longest run of equal positions. O(1) memory,
same time.

**Faster for long inputs: binary search on the length + rolling hash.** If a common subarray of length `L`
exists, one of length `L − 1` exists: the predicate is monotone. For a candidate `L`, hash all windows of
length `L` of one array into a set and probe with the other's (Rabin-Karp): O((m + n) log min(m, n)). Suffix
automata and suffix arrays solve it in linear time.

## Approaches

### 1. DP: the longest common suffix of every pair of prefixes

**Complexity.** O(m·n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp_common_suffix -->

### 2. Slide one array along the other; for each offset find the longest run of equal positions

**Complexity.** O((m + n)·min(m, n)) time, O(1) space.

**Choose it when** constant memory is wanted.

<!-- code: slide_alignments -->

## The general form

See the two-string DP table in [problem 583](../0583-delete-operation-for-two-strings/README.md).

| Problem | On a match | On a mismatch | Answer |
|---|---|---|---|
| 718 Maximum Length of Repeated Subarray | diagonal + 1 | 0 | max cell |
| 1143 Longest Common Subsequence | diagonal + 1 | max(up, left) | last cell |
| 1044 Longest Duplicate Substring | (one string: binary search + hashing) | | |
| 5 Longest Palindromic Substring | (a string against its reverse, with care) | | |

## Edge cases

- No common element (0).
- Identical arrays; arrays of equal elements.
- One array contained in the other.
- Repeated patterns where runs overlap.

## Related problems

- 1143 Longest Common Subsequence, 1044 Longest Duplicate Substring, 209, 28.
