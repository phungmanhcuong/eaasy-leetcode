## The task

Decide whether an array is a *mountain*: at least three elements, strictly increasing up to a peak that is
neither the first nor the last element, then strictly decreasing.

## Background

**Simulate the walk.** Climb while the next element is larger; the stopping index is the candidate peak. It
must not be index 0 (no ascent) nor the last index (no descent). Then descend while the next element is
smaller; the array is a mountain exactly when the descent reaches the last index.

A plateau (equal neighbours) stops both loops and the walk ends early: false.

**Two climbers.** One climbs from the left, one from the right (each as long as the terrain rises in its
direction). In a mountain they stop on the same inner index.

**The checks that are easy to forget:** `i == 0` (strictly decreasing array) and `i == n − 1` (strictly
increasing array); both also cover arrays shorter than 3.

**Related scans.** 845 (longest mountain subarray: the same up-then-down walk restarted), 852 (peak index by
binary search when a mountain is guaranteed), 896 (monotonic array), 1095.

## Approaches

### 1. Walk up while strictly increasing, then down while strictly decreasing; the peak must be inside and the walk must reach the end

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: climb_then_descend -->

### 2. One climber from each end; they must meet on the same inner peak

**Complexity.** O(n) time, O(1) space.

<!-- code: two_climbers -->

## The general form

See [problem 845](../0845-longest-mountain-in-array/README.md).

- 941 Valid Mountain Array (the whole array).
- 845 Longest Mountain in Array (best subarray).
- 852 Peak Index in a Mountain Array, 162 Find Peak Element (binary search).
- 896 Monotonic Array.
- 1671 Minimum Number of Removals to Make Mountain Array (LIS from both sides).

## Edge cases

- Fewer than three elements.
- Strictly increasing or strictly decreasing arrays.
- Plateaus anywhere.
- More than one peak.

## Related problems

- 845 Longest Mountain in Array, 852, 896 Monotonic Array.
