## The task

Cut a string into pieces so that every piece is a palindrome. Return all possible ways.

## Background

**Partition = a choice of cut positions.** A string of length `n` has `n − 1` gaps, each cut or not: 2ⁿ⁻¹
partitions. The search of problem 93 applies: *choose where the first piece ends, then partition the rest*. A
piece is accepted only if it is a palindrome, which prunes the tree; for `"aaa…a"` nothing is pruned and all
2ⁿ⁻¹ partitions are answers, so exponential time is unavoidable (n ≤ 16).

**Do not test the same substring twice.** The search asks "is `s[i..j]` a palindrome?" again and again for the
same `(i, j)` along different branches. All O(n²) answers can be computed once, with the interval table of
problem 5:

```text
pal[i][j] = (s[i] == s[j]) and (j − i < 2 or pal[i+1][j−1])
```

filled with `i` descending so that `pal[i+1][·]` is ready. Each test in the search is then O(1).

This split, **a table that answers the validity question + a search that enumerates**, recurs wherever all
solutions are wanted and validity has overlapping sub-problems (140 Word Break II, 126 Word Ladder II).

## Approaches

### 1. Backtracking over cut positions, palindrome test by a precomputed table

**Complexity.** O(n²) for the table, then O(n) per produced partition for copying it: O(n · 2ⁿ) in the worst
case.

**Choose it when** asked this question; the table is reused directly in problem 132.

<!-- code: backtracking_with_table -->

### 2. Backtracking, testing each piece directly

Check each candidate piece by comparing it with its reverse.

**Complexity.** The same exponential bound, with an extra O(n) per test. For n ≤ 16 the difference is not
measurable.

**Choose it when** you want the shortest code.

<!-- code: backtracking_check -->

## The general form

See the "split a string into valid pieces" skeleton in problem 93. With a table for the validity test:

- 131 Palindrome Partitioning: list the partitions.
- 132 Palindrome Partitioning II: fewest cuts: a DP over positions, using the same table.
- 1278 Palindrome Partitioning III: exactly k pieces with the fewest letter changes.
- 1745 Palindrome Partitioning IV: can it be done with exactly three pieces?
- 140 Word Break II: pieces must be dictionary words.

## Edge cases

- A single character.
- All characters equal: every partition is valid.
- No palindrome longer than one character: exactly one partition.

## Related problems

- 132 Palindrome Partitioning II, 5 Longest Palindromic Substring, 93 Restore IP Addresses, 140 Word Break II.
