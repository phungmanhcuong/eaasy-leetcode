## The task

Return the median of every window of size `k` as it slides over an array.

## Background

[Problem 295](../0295-find-median-from-data-stream/README.md) keeps a running median with two heaps: a max-heap
for the lower half, a min-heap for the upper half, sizes balanced. A sliding window adds one requirement that
heaps do not support: **removing an arbitrary element** (the one that leaves the window).

**Lazy deletion.** A binary heap can only remove its top efficiently. So do not remove the leaving element at
once; **record that it is to be deleted** (a hash map value → pending count) and physically discard it only
when it surfaces at the top of its heap (*prune*). Until then it sits harmlessly below the top. Two points make
this correct:

1. **Sizes must count only live elements.** The balance invariant (`small` has as many elements as `large`, or
   one more) is stated in terms of *valid* elements, so two counters replace `heap.size()`.
2. **The tops must always be live.** After every operation that can expose a stale element (a pending deletion
   that hits the top, or a transfer between the heaps), prune that heap. Then the median can be read from the
   tops at any time.

Which half does the leaving element belong to? Compare it with the top of the lower heap: `x ≤ small.top` means
the lower half. (Equal values are interchangeable, so it does not matter which copy is considered removed.)

Each element is pushed once and popped at most once: O(n log n) overall.

**The simple alternative: a sorted window.** Keep the `k` window elements in a sorted array; binary search finds
where to insert the new element and where the old one sits; each update shifts up to `k` elements. O(n·k) in
the worst case, but the shifts are block moves, and for moderate `k` this is fast and hard to get wrong. With a
balanced tree / order-statistics structure (Java `TreeMap` pairs, C++ multiset with an iterator to the middle,
Python `SortedList`) the same idea becomes O(n log k).

**Overflow.** The median of an even window is the mean of two ints; their sum can exceed 32 bits. Convert to
`double` (or `long`) before adding.

## Approaches

### 1. Two heaps as in problem 295, with deletions postponed until an element reaches a top

**Complexity.** O(n log n) time, O(n) space (stale elements may linger in the heaps).

**Choose it when** asked this question at full scale.

<!-- code: two_heaps_lazy_deletion -->

### 2. Keep the window as a sorted array: binary search to insert and remove

**Complexity.** O(n·k) element moves in the worst case, O(k) space. Measured in Python: n = 10⁵, k = 50,000 takes 1.4 s, close to LeetCode's limit; approach 1 is safer.

**Choose it when** `k` is moderate, or a short and robust solution is preferred.

<!-- code: sorted_window -->

## The general form

*An order statistic of a sliding window:*

| Problem | Statistic | Structure |
|---|---|---|
| 239 Sliding Window Maximum | maximum | monotonic deque |
| 480 Sliding Window Median | median | two heaps + lazy deletion, or a sorted container |
| 1438 Longest Subarray with Limited Difference | max − min | two monotonic deques |
| 2653 Sliding Subarray Beauty | k-th smallest, small value range | counting array |
| 3013 / 1825 (MK Average) | sums of the k smallest | two or three balanced multisets |

Lazy deletion from heaps is a general tool: 218 The Skyline Problem, 2034 Stock Price Fluctuation, Dijkstra with
outdated queue entries.

## Edge cases

- `k = 1` (each element is its own median) and `k = n`.
- Even `k` (a mean; watch the overflow).
- Duplicates entering and leaving.
- The leaving element being exactly at the top of a heap.

## Related problems

- 295 Find Median from Data Stream, 239 Sliding Window Maximum, 218 The Skyline Problem, 1825.
