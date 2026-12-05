## The task

Decide whether `s3` can be formed by interleaving `s1` and `s2`: all letters of both are used, and the letters of
each keep their own order.

## Background

**Why the obvious method fails.** Walking `s3` with one pointer in each source and taking a matching letter works
until **both** sources offer the wanted letter. Then the choice matters and cannot be made locally:
`s1 = "aa"`, `s2 = "ab"`, `s3 = "abaa"`: after the first `a`, taking the second `a` from `s1` leads to a dead end.
A greedy algorithm needs an argument that one choice is never worse; here there is none.

**The state is two numbers.** After some letters have been placed, all that matters is how many came from each
source: `(i, j)`. The position in `s3` is not a third dimension, because it is always `i + j`. That gives
`(m + 1)(n + 1)` states:

```text
ok[i][j] = ( ok[i-1][j] and s1[i-1] == s3[i+j-1] )      the last letter came from s1
        or ( ok[i][j-1] and s2[j-1] == s3[i+j-1] )      the last letter came from s2
```

**The grid picture.** Put `s1` along the rows and `s2` along the columns. A way to interleave is a path from the
top-left to the bottom-right corner that moves down (take from `s1`) or right (take from `s2`), where each move
is allowed only if its letter matches `s3`. It is problem 63 (unique paths with obstacles) with boolean cells,
and it belongs to the two-sequence family of problems 10, 44 and 72.

**A check that costs nothing.** If the lengths do not add up, the answer is no. Without this test the table
would even give wrong answers, since it never looks at letters of `s3` beyond position `m + n`.

## Approaches

### 1. Table over (letters used from s1, letters used from s2), one row kept

Fill row by row; a single array is enough because a cell needs the cell above (still in the array from the
previous row) and the cell to its left (already updated).

**Complexity.** Time O(m·n), space O(n). The follow-up asks for O(|s2|) memory; this is it.

**Choose it when** asked this question.

<!-- code: dp_row -->

### 2. Recursion with memo

Try both sources whenever they offer the wanted letter, remembering each `(i, j)`.

**Complexity.** Time and space O(m·n); only the states reachable from the start are computed. Without the memo
it is exponential on inputs with many equal letters.

**Choose it when** you start from "try both options" and add the memo.

<!-- code: memo_recursion -->

## The general form

*Merge two sequences into a third under rules:* a grid of states `(i, j)`, steps down and right.

| Problem | Cell holds |
|---|---|
| 97 Interleaving String | can the prefix be formed? |
| 1143 Longest Common Subsequence | best length |
| 72 Edit Distance | fewest edits |
| 1092 Shortest Common Supersequence | the merged string of minimum length |
| 115 Distinct Subsequences | number of ways |

## Edge cases

- Lengths that do not add up.
- One or both source strings empty.
- Equal letters offered by both sources (where greedy goes wrong).
- The right letters in an order that breaks one source's order.

## Related problems

- 72 Edit Distance, 1143 Longest Common Subsequence, 63 Unique Paths II, 115 Distinct Subsequences.
