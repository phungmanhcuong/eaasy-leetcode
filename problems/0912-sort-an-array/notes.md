## The task

Sort an array in ascending order **without the built-in sort**, in O(n log n) time and with as little extra
space as possible.

## Background

The moment to know the standard sorting algorithms and their trade-offs.

| Algorithm | Time (worst) | Extra space | Stable | Notes |
|---|---|---|---|---|
| merge sort | O(n log n) | O(n) | yes | predictable; good for linked lists and external sorting |
| heap sort | O(n log n) | O(1) | no | in place; poor cache behaviour |
| quick sort | O(n²) (O(n log n) expected) | O(log n) | no | fastest in practice with random pivots; adversarial inputs exist |
| counting sort | O(n + range) | O(range) | yes | only for small integer ranges (here −5·10⁴ … 5·10⁴ would qualify) |
| insertion sort | O(n²) | O(1) | yes | best for tiny or nearly sorted inputs |

**Merge sort: divide, conquer, merge.** Split in half, sort each half recursively, merge two sorted halves
with two pointers. `T(n) = 2T(n/2) + O(n) = O(n log n)` always. Taking from the left half on ties (`≤`) makes
it **stable**. One auxiliary buffer for the whole sort avoids allocating at every level.

**Heap sort: selection sort with a heap.** View the array as a binary heap (children of `i` at `2i + 1` and
`2i + 2`).

1. **Build a max-heap** in O(n) by sifting down from the last parent to the root.
2. Repeatedly swap the root (the maximum) with the last element of the heap, shrink the heap by one, and sift
   the new root down: O(log n) each.

Everything happens inside the array: O(1) extra memory.

**Why not plain quicksort here.** Without randomisation (or a three-way partition for many equal keys) there
are inputs that drive it to O(n²): sorted arrays with a first-element pivot, or arrays of equal values. The
library sorts are hybrids for this reason (Timsort in Python and for Java objects, dual-pivot quicksort for
Java primitives, introsort in C++).

**Lower bound.** Any comparison sort needs Ω(n log n) comparisons in the worst case (`n!` orderings must be
distinguished by binary decisions). Counting and radix sort escape the bound by not comparing.

## Approaches

### 1. Top-down merge sort with one auxiliary array

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** stability or a guaranteed bound is wanted.

<!-- code: merge_sort -->

### 2. Heap sort: build a max-heap in place, then repeatedly move the maximum to the end

**Complexity.** O(n log n) time, O(1) extra space.

**Choose it when** the smallest space complexity is asked for.

<!-- code: heap_sort -->

## The general form

*Sorting algorithms and where their building blocks reappear:*

- 912 Sort an Array.
- 148 Sort List (merge sort on a linked list), 23 Merge k Sorted Lists.
- 215 Kth Largest Element in an Array (quickselect; heap).
- 315 Count of Smaller Numbers After Self, 493 Reverse Pairs (counting inside the merge step).
- 75 Sort Colors (counting / three-way partition), 164 Maximum Gap (buckets).

## Edge cases

- One element; two elements.
- Already sorted and reverse sorted inputs.
- Many equal values.
- Negative numbers.

## Related problems

- 148 Sort List, 215 Kth Largest Element in an Array, 75 Sort Colors, 493 Reverse Pairs.
