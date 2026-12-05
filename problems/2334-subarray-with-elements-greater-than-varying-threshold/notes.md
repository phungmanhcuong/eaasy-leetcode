## The task

Find any `k` such that some subarray of length `k` has every number greater than `threshold / k`. Return `k`, or −1.

## Background

**Look at the smallest number in the window.** The window works when its smallest number is greater than
`threshold / k`. For a fixed smallest number, a **wider** window is better (bigger `k`, smaller `threshold / k`).

**The widest window for each number.** If `nums[i]` is the smallest, the window can stretch until a smaller number on
each side. A monotonic stack finds those neighbours for every index, as in
[problem 84](../0084-largest-rectangle-in-histogram/README.md). Then check each window.

**Checking.** Any valid size is accepted.

## Approaches

### 1. For each number as the smallest of its window, a monotonic stack finds the widest window around it; that window of length L works if the number is greater than threshold / L

**Complexity.** O(n).

<!-- code: each_as_minimum -->

## The general form

See [problem 84](../0084-largest-rectangle-in-histogram/README.md): the widest window where each element is the minimum.

- 2334 Subarray With Elements Greater Than Varying Threshold.
- 84 Largest Rectangle in Histogram.

## Edge cases

- No window works (−1).

## Related problems

- 84.
