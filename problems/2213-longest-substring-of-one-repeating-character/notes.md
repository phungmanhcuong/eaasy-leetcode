## The task

A string gets a series of updates; each changes one letter. After each update, return the length of the longest
stretch of one repeated letter.

## Background

**A segment tree over the string.** Each node covers a range and stores three numbers:

- `pre`: the run of equal letters starting at its left end;
- `suf`: the run ending at its right end;
- `best`: the longest run anywhere inside.

**Joining two halves.** If the letters on both sides of the middle are equal, the left half's `suf` and the right half's
`pre` join into one run. `pre` of the whole can reach into the right half only if the left half is one single run (and
likewise for `suf`).

**An update** changes one letter, so only the O(log n) nodes above it need to be recomputed. The answer is `best` at the
root.

## Approaches

### 1. A segment tree where each node stores the longest run inside it, the run at its left end and the run at its right end; two halves merge in O(1) (joining the middle runs if the letters match); each update changes one letter and fixes O(log n) nodes

**Complexity.** O((n + q) log n).

<!-- code: segment_tree_runs -->

## The general form

*Longest run under updates: a segment tree storing prefix, suffix and best runs.*

- 2213 Longest Substring of One Repeating Character.
- 307 Range Sum Query - Mutable.

## Edge cases

- A string of one letter.
- An update that splits a long run.

## Related problems

- 307.
