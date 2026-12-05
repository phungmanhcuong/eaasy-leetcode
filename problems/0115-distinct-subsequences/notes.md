## The task

Count the ways to obtain `t` from `s` by deleting characters of `s` (keeping the rest in order). Two ways are
different when they keep different positions.

## Background

**A counting DP on two sequences.** State: `ways[i][j]` = the number of ways to form the first `j` letters of
`t` using the first `i` letters of `s`. Decide the fate of the last letter of that prefix of `s`:

```text
ways[i][j] = ways[i-1][j]                              s[i-1] is deleted
           + ways[i-1][j-1]   if s[i-1] == t[j-1]      s[i-1] is kept and serves as t[j-1]
```

The two cases are **disjoint** (the letter is kept or it is not) and **exhaustive**, which is what a counting
recurrence must guarantee: every way is counted exactly once. Compare with edit distance (72), where the same
table held a minimum over the cases; here it holds their sum.

Base cases: `ways[i][0] = 1` (the empty target: delete everything, one way), `ways[0][j] = 0` for `j > 0`.

**Rolling to one row, and the direction of the update.** Row `i` needs only row `i − 1`: `ways[j]` from the old
`ways[j]` and the old `ways[j − 1]`. If `j` runs **left to right**, `ways[j − 1]` has already been updated for
the current letter and that letter would be used twice. Running `j` from **right to left** reads the old value.
This is exactly the 0/1-knapsack update rule: each item (here, each letter of `s`) may be used at most once, so
the table is swept downwards. (Problem 97 swept upwards because its row depended on the *current* row's left
neighbour.)

**Size of the numbers.** The counts can exceed the 32-bit range in intermediate cells even though the final
answer is promised to fit; use 64-bit cells in Java.

## Approaches

### 1. Count per prefix of t, updated right to left

**Complexity.** Time O(m·n), space O(n).

**Choose it when** asked this question.

<!-- code: dp_one_row -->

### 2. Full table over prefixes of s and t

**Complexity.** Time and space O(m·n) (1000 × 1000 cells).

**Choose it when** deriving the recurrence, or when the table is needed afterwards (for example to list the
ways).

<!-- code: dp_table -->

## The general form

*Count the ways one sequence embeds in another:* sum over "skip" and "match".

| Problem | Twist |
|---|---|
| 115 Distinct Subsequences | count embeddings of `t` in `s` |
| 392 Is Subsequence | does one exist (greedy two pointers suffice) |
| 940 Distinct Subsequences II | count distinct subsequence **strings** of one string |
| 1143 Longest Common Subsequence | maximise instead of count |
| 2222 Number of Ways to Select Buildings | the target is fixed and short ("010" / "101") |
| 494 Target Sum, 416 Partition Equal Subset Sum | the same right-to-left update on sums |

## Edge cases

- `t` longer than `s`: 0.
- A letter of `t` missing from `s`.
- Repeated letters (binomial counts: `aaaa` → `aa` is 6).
- The right letters in the wrong order.

## Related problems

- 392 Is Subsequence, 940 Distinct Subsequences II, 1143 Longest Common Subsequence, 72 Edit Distance.
