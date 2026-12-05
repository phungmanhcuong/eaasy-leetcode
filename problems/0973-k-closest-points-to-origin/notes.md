## The task

Return the `k` points closest to the origin (Euclidean distance), in any order.

## Background

**Compare squared distances.** `√` is monotone, so `x² + y²` orders the points exactly as the distance does,
without floating point.

**Three standard answers to "the k smallest by a key".**

| Method | Time | Space | When |
|---|---|---|---|
| sort, take the first k | O(n log n) | O(n) | simplest; fine unless n is huge |
| max-heap of size k | O(n log k) | O(k) | streaming input, k ≪ n |
| quickselect (partition around a pivot) | O(n) average, O(n²) worst | O(1) | all data in memory, order within the k irrelevant |

**Why a *max*-heap for the *smallest* k.** The heap holds the current k best; the element that must be
compared with each newcomer, and evicted if beaten, is the **worst** of them: the maximum. (Python's `heapq`
is a min-heap: store negated keys.)

**Quickselect in one paragraph.** Partition the array around a pivot's distance as in quicksort; if the left
part has exactly `k` elements, done; otherwise continue in the side that contains the k-th position only.
The work shrinks geometrically on average: `n + n/2 + n/4 + … = O(n)`.

## Approaches

### 1. Sort by squared distance and take the first k

**Complexity.** O(n log n) time.

**Choose it when** simplicity matters most.

<!-- code: sort_by_distance -->

### 2. Keep a max-heap of the k closest points seen so far

**Complexity.** O(n log k) time, O(k) space.

**Choose it when** `k` is small or the points arrive as a stream.

<!-- code: max_heap_of_k -->

## The general form

*Top-k selection:*

- 973 K Closest Points to Origin.
- 215 Kth Largest Element in an Array (quickselect / heap).
- 347 Top K Frequent Elements (heap or bucket sort).
- 658 Find K Closest Elements (sorted input: binary search for a window).
- 703 Kth Largest Element in a Stream.

## Edge cases

- `k = n` (all points).
- The origin among the points.
- Negative coordinates.
- Large coordinates (squares up to 2 · 10⁸ fit in 32 bits).

## Related problems

- 215 Kth Largest Element in an Array, 347 Top K Frequent Elements, 658.
