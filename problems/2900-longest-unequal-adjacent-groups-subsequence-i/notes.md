## The task

Each word has a group, 0 or 1. Pick the longest list of words, in their original order, where every two neighbours in the
list have different groups.

## Background

**Look at runs.** The groups form runs, like `0 0 1 1 1 0`. You can take at most one word from each run, because two words from
the same run have the same group. Taking the first word of each run reaches that limit.

**Checking.** Any longest valid list is accepted.

## Approaches

### 1. Take the first word, then every word whose group differs from the last word taken; this keeps one word from each run of equal groups, which is the most possible

**Complexity.** O(n).

<!-- code: take_on_change -->

## The general form

*Longest alternating subsequence of two kinds: one item per run.*

- 2900 Longest Unequal Adjacent Groups Subsequence I.
- 2901 Longest Unequal Adjacent Groups Subsequence II.

## Edge cases

- All words in one group (one word).

## Related problems

- 2901.
