## The task

Find the shortest subarray whose OR is at least `k`. Return its length, or −1.

## Background

**The array is tiny** (at most 50 numbers). From each start, grow the subarray until its OR reaches `k`. For the big version, see
[problem 3097](../3097-shortest-subarray-with-or-at-least-k-ii/README.md).

## Approaches

### 1. The array is tiny: from each start, grow the subarray and keep its OR until it reaches k

**Complexity.** O(n²).

<!-- code: grow_each_start -->

## The general form

*Small input: grow from each start.*

- 3095 Shortest Subarray With OR at Least K I.
- 3097 Shortest Subarray With OR at Least K II.

## Edge cases

- `k = 0` (any single number works).

## Related problems

- 3097.
