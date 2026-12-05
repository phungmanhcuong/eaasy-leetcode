## The task

For each query `[l, r, threshold]`, find the value that appears most often in `nums[l..r]` (the smaller value on a tie). Return it if it appears at
least `threshold` times, otherwise −1.

## Background

**Mo's algorithm.** Sort the queries so that moving from one range to the next only moves the ends a little (block of `l`, then `r`). Each move
adds or removes one number.

**Most frequent value under changes.** A segment tree over the values (by rank) stores each value's count. Each node keeps the largest count in its
range and the smallest value with that count. After a change, update one leaf and its parents; the root holds the answer.

## Approaches

### 1. Answer the range queries in Mo's order (moving the range ends a little at a time); keep each value's count in a segment tree over value ranks whose nodes store the largest count and the smallest value having it; the root gives the most frequent value, then compare with the threshold

**Complexity.** O((n + q) √n log n).

<!-- code: mo_with_segment_tree -->

## The general form

*Many range questions about counts, answered offline: Mo's algorithm plus a structure that keeps the counts.*

- 3636 Threshold Majority Queries.
- 1157 Online Majority Element In Subarray.

## Edge cases

- A tie between two values (the smaller wins).
- A one-element range.

## Related problems

- 1157.
