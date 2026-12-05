## The task

For each subarray on its own, you may add 1 to any element, at most `k` times in total. Count the subarrays that can be made non-decreasing.

## Background

**The cost of one subarray.** Each element must be raised to the largest value before it (the running max). So the cost is the sum of
`running max − value`.

**Two pointers.** A longer subarray never costs less. So for each left end `l`, the right ends that work form a range `[l, r]`, and `r` only moves
left as `l` moves left.

**Keeping the cost up to date.** Group the window into blocks: each block is a run of elements that share the same running max (its *leader*).

- Adding `nums[l]` on the left: every block whose leader is at most `nums[l]` now has `nums[l]` as its running max. Merge them into one block and
  add `(nums[l] − old leader) × size` to the cost.
- Dropping `nums[r]` on the right: it sits in the last block, so the cost goes down by `leader − nums[r]`.

Each block is merged away once, so the total work is O(n).

## Approaches

### 1. The cost of a subarray is the sum of (running max - value); it only grows when the subarray grows, so use two pointers; move the left end leftwards and keep the window as blocks (leader value, size) in a deque, merging blocks the new left value dominates and shrinking from the right while the cost is above k

**Complexity.** O(n).

<!-- code: blocks_from_the_right -->

## The general form

*Count subarrays under a cost that only grows with length: two pointers, with a structure (here monotonic blocks) that updates the cost at both
ends.*

- 3420 Count Non-Decreasing Subarrays After K Operations.
- 2762 Continuous Subarrays.

## Edge cases

- `k = 0`.
- An already non-decreasing array (every subarray counts).

## Related problems

- 2762.
