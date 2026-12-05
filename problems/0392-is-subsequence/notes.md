## The task

Decide whether `s` is a **subsequence** of `t`: `s` can be obtained from `t` by deleting some characters without
changing the order of the rest. The follow-up: `t` is fixed and there are billions of strings `s` to test.

## Background

**The greedy scan.** Walk through `t` once with a pointer into `s`; whenever the current character of `t` equals
the next unmatched character of `s`, advance in `s`. `s` is a subsequence exactly when all of it gets matched.

*Why matching at the earliest opportunity is safe:* if some embedding of `s` in `t` matches character `s[i]` at
a later position, then matching it at the earliest possible position leaves at least as much of `t` for the
rest. Any valid embedding can be shifted left into the greedy one (an exchange argument). Hence no backtracking
is needed, in contrast to counting embeddings (problem 115) or matching with wildcards.

**The follow-up: preprocess `t`.** Scanning all of `t` (say 10⁴ characters, or far more) for each of 10⁹ short
queries wastes work. Build, once, for each letter the sorted list of its positions in `t`. To match a query,
keep the smallest index allowed for the next match and, for each character of `s`, **binary search** its
position list for the first index at or after that bound. Each query then costs O(|s| log |t|), independent of
the length of `t`.

An alternative preprocessing is the table `next[i][c]` = first position ≥ i where letter `c` occurs (filled from
right to left): O(26·|t|) memory, and each query costs O(|s|) with no searching at all. This "automaton over
positions" is the structure behind problems 792 and 1055.

## Approaches

### 1. Greedy scan: match each character of s at its earliest possible position in t

**Complexity.** O(|t|) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Positions of each letter in t, then binary search for the next position

**Complexity.** O(|t|) preprocessing; O(|s| log |t|) per query.

**Choose it when** the follow-up is asked: many queries against one `t`.

<!-- code: index_lists_binary_search -->

## The general form

*Is one sequence embedded in another, in order?*

| Problem | Twist | Tool |
|---|---|---|
| 392 Is Subsequence | one query | greedy two pointers |
| 792 Number of Matching Subsequences | many words, one text | position lists, or buckets of waiting words |
| 524 Longest Word in Dictionary through Deleting | choose the best word | the same test per word |
| 1055 Shortest Way to Form String | repeat the source | next-position table |
| 115 Distinct Subsequences | count the embeddings | DP |
| 1143 Longest Common Subsequence | best common part | DP |

## Edge cases

- `s` empty (always a subsequence).
- `t` empty with a non-empty `s`.
- `s` longer than `t`.
- Repeated letters in `s` (each needs its own position in `t`).

## Related problems

- 792 Number of Matching Subsequences, 524, 115 Distinct Subsequences, 1143 Longest Common Subsequence.
