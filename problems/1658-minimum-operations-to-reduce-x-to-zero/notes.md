## The task

Each operation removes the leftmost or the rightmost number and subtracts it from `x`. Return the fewest
operations that bring `x` to exactly 0, or −1. (All numbers are positive.)

## Background

**Look at what is left instead.** Whatever you remove comes from the two ends, so what stays is one block in
the middle. Its sum must be `total − x`. Fewest removals means the **longest** such middle block.

**A sliding window finds it.** All numbers are positive, so a window's sum grows when it grows and shrinks
when it shrinks: grow it on the right, shrink it from the left while the sum is too big, and record its
length whenever the sum is exactly right.

This is the same "two ends = one middle" idea as
[problem 1423](../1423-maximum-points-you-can-obtain-from-cards/README.md).

## Approaches

### 1. Removing x from the two ends leaves a middle block with sum total - x; find the longest such block with a sliding window (all numbers are positive)

**Complexity.** O(n) time, O(1) space.

<!-- code: longest_middle -->

## The general form

See [problem 1423](../1423-maximum-points-you-can-obtain-from-cards/README.md): taking from both ends is
keeping a middle window.

- 1658 Minimum Operations to Reduce X to Zero.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- `x` bigger than the total (−1).
- `x` equal to the total (remove everything).

## Related problems

- 1423.
