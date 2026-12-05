## The task

Same as [problem 3095](../3095-shortest-subarray-with-or-at-least-k-i/README.md), but with up to 2 · 10⁵ numbers: the shortest subarray
whose OR is at least `k`.

## Background

**OR only grows as the window grows.** So a sliding window works: grow on the right, shrink on the left while the OR is still big enough.

**Removing a number from an OR.** You cannot "undo" an OR directly. Instead, count for each bit how many numbers in the window have it.
A bit is in the OR while its count is above 0.

## Approaches

### 1. Slide a window; keep, for each bit, how many numbers in the window have it, so the window's OR is known even after removing a number; while the OR is at least k, record the length and shrink from the left

**Complexity.** O(30 n).

<!-- code: bit_count_window -->

## The general form

*Sliding window over OR: keep a count per bit so numbers can be removed.*

- 3097 Shortest Subarray With OR at Least K II.
- 3095 Shortest Subarray With OR at Least K I.

## Edge cases

- Impossible (−1).

## Related problems

- 3095.
