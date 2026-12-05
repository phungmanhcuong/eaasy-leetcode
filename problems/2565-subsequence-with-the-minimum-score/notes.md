## The task

You may remove letters from `t`. The score is `right − left + 1`, where `left` and `right` are the first and last removed
positions (0 if nothing is removed). After removing, `t` must be a subsequence of `s`. Return the smallest score.

## Background

**Remove one stretch.** Only the first and last removed positions affect the score, so we may as well remove everything
between them too. What is left of `t` is a prefix `t[:i]` and a suffix `t[j:]`.

**When do they fit?** Match the prefix greedily from the left of `s` (as early as possible), and the suffix greedily from
the right (as late as possible). They fit together when the prefix's match ends before the suffix's match starts.

**Two pointers.** As the kept prefix grows, its match ends later, so the earliest suffix that still fits moves right too.
Walk both and keep the shortest removed stretch `j − i`.

## Approaches

### 1. Removing t[i..j-1] keeps a prefix and a suffix of t; match t's prefixes greedily from the left of s and its suffixes from the right; with two pointers, find the shortest removed stretch whose kept parts fit without overlapping

**Complexity.** O(n + m).

<!-- code: keep_prefix_and_suffix -->

## The general form

*Delete one stretch so the rest fits: match the prefix from the left, the suffix from the right, then two pointers.*

- 2565 Subsequence With the Minimum Score.
- 1574 Shortest Subarray to be Removed to Make Array Sorted.

## Edge cases

- `t` is already a subsequence (0).
- Nothing of `t` fits (remove everything).

## Related problems

- 1574.
