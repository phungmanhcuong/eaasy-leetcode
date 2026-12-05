## The task

Count pairs `i < j` with `nums[i] < nums[j]` such that no number between them is smaller than `nums[i]`.

## Background

**Stop at the next smaller number.** For a fixed `i`, let `end` be the first index after `i` with a smaller number. A partner `j` must come before
`end`, and everything strictly between `i` and `end` is at least `nums[i]`. So the partners are all those positions except the ones equal to
`nums[i]`.

**Counting.** A monotonic stack gives every "next smaller" index. Each value's sorted position list, with binary search, counts its copies inside
`(i, end)`.

## Approaches

### 1. For each i, a partner j must come before the first smaller number after i; everything up to there is at least nums[i], so count those positions minus the copies equal to nums[i] (binary search in that value's position list)

**Complexity.** O(n log n).

<!-- code: until_next_smaller -->

## The general form

*"No smaller element in between": the next smaller element bounds the partners.*

- 4054 Count Shadow Pairs I.
- 907 Sum of Subarray Minimums.

## Edge cases

- Equal numbers (not a pair, but they do not block either).

## Related problems

- 907, 4055.
