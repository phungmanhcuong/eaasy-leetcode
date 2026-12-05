## The task

`nums1` has length `m + n`: its first `m` cells hold a sorted array, the last `n` cells are free space. `nums2`
holds `n` sorted values. Merge everything into `nums1`, sorted.

## Background

**Merging** two sorted sequences (problem 21) takes the smaller front element each time. Doing that into `nums1`
from the front fails here: writing to cell 0 may destroy a value of `nums1` that has not been read yet.

**Fill from the end.** The free space is at the *back*. So merge **backwards**: take the *larger* of the two last
elements and write it to the last free cell.

**Why nothing is overwritten.** When `i` values of `nums1` and `j` values of `nums2` remain unplaced, exactly
`i + j` cells in front remain unfilled, and the write position is cell `i + j − 1`. The unread values of `nums1`
occupy cells `0 … i − 1`. Since `i + j − 1 ≥ i − 1`, the write position never moves in front of the unread part;
it reaches it only when `j = 0`, and then the remaining values are already where they belong.

That last observation also simplifies the loop: it runs while `nums2` has values. Leftover values of `nums1`
need no copying.

Choosing the direction of a scan so that reads stay ahead of writes is the general rule for in-place work on
overlapping regions (it is the reason `memmove` copies backwards when the destination is above the source).

## Approaches

### 1. Merge from the back into the free space

**Complexity.** Time O(m + n), extra space O(1).

**Choose it when** asked this question.

<!-- code: merge_from_back -->

### 2. Copy the first part aside, merge forwards

Copy the `m` real values of `nums1` to a temporary array, then run the ordinary forward merge into `nums1`.

**Complexity.** Time O(m + n), space O(m).

**Choose it when** clarity matters more than memory; it is the merge step of a textbook merge sort.

<!-- code: copy_then_merge -->

## The general form

*In-place operations where the output overlaps the input: process from the end that keeps reads ahead of
writes.*

- 88 Merge Sorted Array: from the back.
- 1089 Duplicate Zeros, "replace spaces with %20": count first, then write from the back.
- 26 / 27 / 283 compaction: the output shrinks, so write from the front.
- 977 Squares of a Sorted Array: the largest values are at the two ends: fill the result from the back.

## Edge cases

- `n = 0` (nothing to do) and `m = 0` (copy `nums2`).
- All values of one array smaller than all of the other.
- Zeros that are real data, not free space (only `m` says how many values count).

## Related problems

- 21 Merge Two Sorted Lists, 977 Squares of a Sorted Array, 1089 Duplicate Zeros, 986 Interval List
  Intersections.
