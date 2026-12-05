## The task

Can you find the groups in `nums`, in the given order, as separate (non-overlapping) blocks of consecutive
numbers?

## Background

**Take the earliest match for each group.** Matching a group as early as possible leaves the most room for the
groups after it, so it is always safe. Then search for the next group after its end.

**Faster matching:** KMP for each group makes it O(n + total group length).

## Approaches

### 1. Find each group in nums, in order, starting right after the previous match; taking the earliest match is always safe

**Complexity.** O(n · total group length) in the worst case.

<!-- code: match_groups_in_order -->

## The general form

*Find several patterns in order: greedy earliest match, then continue after it.*

- 1764 Form Array by Concatenating Subarrays of Another Array.
- 392 Is Subsequence.

## Edge cases

- Groups in the wrong order.
- Overlapping matches (not allowed).

## Related problems

- 392.
