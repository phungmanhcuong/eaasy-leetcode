## The task

One operation adds some positive `x` to every number in a chosen subarray, and costs `x`. Return the least total cost that makes the array
non-decreasing.

## Background

**Look at the gaps between neighbours.** Raising a block `nums[l..r]` by `x` widens the gap just before `l` by `x` and narrows the gap just after `r`
by `x` (if `r` is not the last index). Every gap must end up 0 or more.

**Lower bound.** Each drop (a gap below 0) needs to be widened by its size, and one operation widens only one gap by `x`. So the cost is at least the
sum of all drops.

**It is enough.** For each drop at `i`, raise `nums[i + 1 ..]` all the way to the end by the drop's size. That widens only that gap and narrows none.

## Approaches

### 1. Each drop nums[i] > nums[i + 1] must be closed by raising a block that starts at i + 1, which costs at least the drop; raising nums[i + 1 ..] to the end closes it without opening a new one, so the answer is the sum of all drops

**Complexity.** O(n).

<!-- code: add_up_drops -->

## The general form

*Range-add operations: look at differences between neighbours, where a range touches only its two ends.*

- 3914 Minimum Operations to Make Array Non-decreasing.
- 1526 Minimum Number of Increments on Subarrays to Form a Target Array.

## Edge cases

- Already non-decreasing (0).

## Related problems

- 1526.
