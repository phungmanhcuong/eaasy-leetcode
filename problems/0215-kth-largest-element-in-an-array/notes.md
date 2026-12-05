## The task

Return the k-th largest element of an unsorted array (duplicates count: it is the element at position k in
descending sorted order). The statement asks whether it can be done without sorting.

## Background

Sorting gives the answer in O(n log n). The problem is the standard introduction to **selection**: finding one
order statistic needs less work than a full sort.

**1. A heap of size k.** Keep the `k` largest values seen so far in a **min-heap**. Its top is the smallest of
them, i.e. the current k-th largest. A new value larger than the top replaces it. After the pass the top is the
answer.

It is a *min*-heap for the k *largest*: the heap must expose the element that would be thrown out next. O(n log
k) time, O(k) memory, and it works on a **stream** whose length is unknown (703 Kth Largest Element in a
Stream).

**2. Quickselect.** Take the partition step of quicksort: choose a pivot and rearrange the range into
`smaller | equal | larger` (the three-way partition of problem 75). The pivot's final position is now known, so
it is known in **which part** the wanted index lies. Continue in that part only. Unlike quicksort, one side is
discarded each time: the expected work is `n + n/2 + n/4 + … = O(n)`.

Two details decide whether it is fast in practice:

- **Random pivot.** With a fixed pivot (first or last element), sorted input makes every step remove one
  element: O(n²). A random pivot makes the expected time linear for every input.
- **Three-way partition.** With a two-way partition, an array of many equal values (LeetCode has such a test of
  10⁵ equal numbers) also degrades to O(n²). Putting all pivot-equal values in the middle makes that case finish
  in one step.

Deterministic linear selection exists (median of medians), with a larger constant; `nth_element` in C++ is
introselect, quickselect with a fallback.

**3. Counting.** The values lie in [−10⁴, 10⁴]: count the occurrences of each value and walk from the top until
`k` elements have been passed. O(n + range), no comparisons at all. When the key range is small, counting beats
every comparison method (problem 164).

## Approaches

### 1. Min-heap of the k largest seen so far

**Complexity.** O(n log k) time, O(k) space.

**Choose it when** k is small against n, or the data arrives as a stream.

<!-- code: min_heap_k -->

### 2. Quickselect with a random pivot and a three-way partition

**Complexity.** O(n) expected time (O(n²) with vanishing probability), O(1) extra space; the array is reordered.

**Choose it when** asked for the "without sorting" solution.

<!-- code: quickselect -->

### 3. Count the values (the range is small)

**Complexity.** O(n + range) time, O(range) space.

**Choose it when** the value range is known and small, as in this problem's constraints.

<!-- code: counting -->

## The general form

*Find the k-th or the top k without a full sort:*

| Problem | Tool |
|---|---|
| 215 Kth Largest Element | heap of size k, or quickselect |
| 347 Top K Frequent Elements | count, then heap / quickselect / buckets by frequency |
| 973 K Closest Points to Origin | the same on distances |
| 703 Kth Largest Element in a Stream | heap of size k, kept alive |
| 295 Find Median from Data Stream | two heaps |
| 324 Wiggle Sort II, 462 Minimum Moves to Equal Array Elements II | the median by quickselect |
| 378 Kth Smallest in a Sorted Matrix, 719 Find K-th Smallest Pair Distance | binary search on the value |

## Edge cases

- `k = 1` (maximum) and `k = n` (minimum).
- Many equal values, including all equal.
- Already sorted and reverse sorted input (pivot choice).

## Related problems

- 347 Top K Frequent Elements, 973 K Closest Points to Origin, 703 Kth Largest Element in a Stream, 75 Sort
  Colors, 912 Sort an Array.
