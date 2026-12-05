## The task

Return the length of the shortest subarray whose different values (each counted once) add up to at least `k`, or −1.

## Background

**Growing never hurts.** Adding a number to a window can only add a new value, so the sum of distinct values never drops. That makes a sliding window
work: move the right end, and shrink from the left while the window still reaches `k`. Value counts tell when a value's last copy leaves.

## Approaches

### 1. The sum of distinct values never drops when a window grows; slide the right end, keep value counts and the distinct sum, and shrink from the left while the sum is still at least k, recording the shortest window

**Complexity.** O(n).

<!-- code: shrink_while_enough -->

## The general form

*Shortest window meeting a threshold that only grows with the window: two pointers.*

- 3795 Minimum Subarray Length With Distinct Sum At Least K.
- 209 Minimum Size Subarray Sum.

## Edge cases

- No window reaches `k` (−1).

## Related problems

- 209.
