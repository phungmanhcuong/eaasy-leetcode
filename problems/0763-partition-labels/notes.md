## The task

Split a string into **as many parts as possible** so that each letter appears in at most one part. Return the
lengths of the parts in order.

## Background

**The constraint, restated.** If a part contains a letter, it must contain **all** occurrences of that letter:
in particular the last one. So a part that starts at `start` and contains position `i` must extend at least to
`last[s[i]]`.

**Greedy: cut as early as allowed.** Scan from `start`, keeping

```text
end = max over the letters seen in this part of last[letter]
```

When the scan index reaches `end`, every letter seen so far lies entirely inside `[start, end]`: this is the
earliest legal cut, and cutting there is optimal (a part cannot be shorter, and what follows is an independent
copy of the same problem). Record the length and start the next part.

One pass computes `last`, one pass partitions: O(n) with a 26-entry table.

**It is Jump Game in disguise.** `end` is the "furthest position that must be reached", extended by each
element passed; a part closes exactly where the reach is exhausted: the same loop as problem 55 / 45, with a
cut instead of a failure.

**It is also Merge Intervals.** Each letter defines an interval `[first, last]`. Letters whose intervals
overlap must share a part; the parts are precisely the **merged** intervals (problem 56). Since the string is
fully covered by letters, the merged intervals tile it. With at most 26 intervals, sorting is trivial.

## Approaches

### 1. Scan while extending the current part to the last occurrence of every letter seen; cut when the scan reaches that end

**Complexity.** O(n) time, O(1) space (26 letters).

**Choose it when** asked this question.

<!-- code: last_occurrence_greedy -->

### 2. One interval [first, last] per letter; merge overlapping intervals

**Complexity.** O(n) to find the intervals, O(26 log 26) to merge.

**Choose it when** you recognise the interval-merging structure.

<!-- code: merge_letter_intervals -->

## The general form

*Extend a boundary to the furthest obligation created by what has been seen; act when the scan catches up.*

- 763 Partition Labels (last occurrence of each letter).
- 55 Jump Game, 45 Jump Game II (furthest reach).
- 56 Merge Intervals (the same boundary on sorted intervals).
- 1024 Video Stitching, 1326 Minimum Number of Taps.
- 2405 Optimal Partition of String (the opposite constraint: no repeated letter inside a part).

## Edge cases

- All letters distinct (every part has length 1).
- One letter spanning the whole string (a single part).
- Chains of overlaps (`abcabdcd`: one part).
- A single character.

## Related problems

- 56 Merge Intervals, 55 Jump Game, 2405 Optimal Partition of String, 697.
