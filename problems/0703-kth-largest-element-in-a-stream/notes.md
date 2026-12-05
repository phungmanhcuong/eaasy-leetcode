## The task

Design a class that is given `k` and an initial list of numbers, and whose `add(val)` inserts a value and
returns the **k-th largest** element of everything seen so far (in sorted order, counting duplicates).

## Background

**Only the k largest values can ever matter.** Values are only added, never removed. A value that is not among
the `k` largest now will never be among them later (more values only push it further down). So everything
below the top `k` can be **forgotten**.

**A min-heap of size k.** Keep exactly the `k` largest values in a min-heap. The smallest of them, the heap's
top, is the k-th largest overall:

```text
add(val):   push val;   if the heap has more than k elements, pop the smallest;   return the top
```

O(log k) per operation and O(k) memory, no matter how long the stream is.

**Why a *min*-heap for the k *largest*.** The heap must expose the element that would be evicted next, the
weakest member of the top `k`. This inversion (min-heap for "largest", max-heap for "smallest") is the standard
source of confusion; think "the heap's top is the border of the kept set".

**Fewer than k elements at the start.** The initial list may hold `k − 1` values; the first `add` makes the
k-th largest exist. Building the heap by calling `add` for each initial value handles all sizes uniformly.

**Alternatives.** A fully sorted list with binary-search insertion answers any rank but pays O(n) per insert
for shifting; a balanced tree with subtree sizes (an order-statistic tree) gives O(log n) for any rank and
supports deletions. When `k` varies with the stream (median: problem 295) two heaps are used.

## Approaches

### 1. Keep the k largest values in a min-heap; its top is the k-th largest

**Complexity.** O(log k) per add, O(k) space.

**Choose it when** asked this question.

<!-- code: min_heap_of_size_k -->

### 2. Keep all values sorted; insert with binary search and read position k from the end

**Complexity.** O(log n) to locate, O(n) to insert; O(n) space.

**Choose it when** other ranks are queried too and the stream is short.

<!-- code: sorted_list_insert -->

## The general form

See the top-k table in [problem 347](../0347-top-k-frequent-elements/README.md).

*Order statistics of a growing stream:*

| Problem | Structure |
|---|---|
| 703 Kth Largest Element in a Stream | min-heap of size k |
| 215 Kth Largest Element in an Array | the same, or quickselect (static input) |
| 295 Find Median from Data Stream | two heaps balanced around the median |
| 480 Sliding Window Median | two heaps with lazy deletion / sorted container |
| 1845 Seat Reservation Manager, 2336 Smallest Number in Infinite Set | min-heap of available items |

## Edge cases

- The initial list has fewer than `k` elements.
- Duplicates (each copy counts).
- Values smaller than everything kept (the answer does not change).
- `k = 1` (the running maximum).

## Related problems

- 215 Kth Largest Element in an Array, 295 Find Median from Data Stream, 347, 1046 Last Stone Weight.
