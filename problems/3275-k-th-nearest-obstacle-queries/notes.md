## The task

Obstacles are added one at a time. After each one, return the `k`-th smallest distance `|x| + |y|` among the obstacles so far, or −1 if there
are fewer than `k`.

## Background

**Keep only the `k` nearest.** A max-heap of size `k` holds the `k` smallest distances; its top is the `k`-th smallest. A new distance goes in;
if the heap grows past `k`, the biggest is thrown away.

## Approaches

### 1. Keep the k smallest distances in a max-heap; each new obstacle goes in, and if there are more than k the biggest is dropped; the top of the heap is the k-th nearest

**Complexity.** O(q log k).

<!-- code: k_closest_heap -->

## The general form

*k-th smallest in a stream: a max-heap of size k.*

- 3275 K-th Nearest Obstacle Queries.
- 703 Kth Largest Element in a Stream.

## Edge cases

- Fewer than `k` obstacles (−1).

## Related problems

- 703.
