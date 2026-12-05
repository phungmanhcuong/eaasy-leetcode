## The task

The array has 0s and 1s. One operation flips 3 neighbouring numbers. Return the fewest operations to make everything 1, or −1.

## Background

**The first 0 decides.** Walking from the left, the first 0 can only be fixed by the window that starts at it (earlier windows are already
decided). So flip it. At the end, if one of the last two numbers is still 0, nothing can fix it.

## Approaches

### 1. Walk from the left; the first 0 can only be fixed by flipping the window that starts at it, so flip those 3; if a 0 is left in the last two places, it is impossible

**Complexity.** O(n).

<!-- code: flip_three -->

## The general form

*Fixed-length flips: fix the leftmost problem with the window that starts there.*

- 3191 Minimum Operations to Make Binary Array Elements Equal to One I.
- 995 Minimum Number of K Consecutive Bit Flips.

## Edge cases

- Already all 1 (0).

## Related problems

- 995.
