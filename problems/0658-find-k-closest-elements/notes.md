## The task

From a **sorted** array return the `k` elements closest to `x`, in ascending order. `a` is closer than `b` when
`|a − x| < |b − x|`, or the distances are equal and `a < b`.

## Background

**The answer is a contiguous window.** If an element is chosen and a nearer one (between it and `x`) were not,
swapping them would improve the selection. So the task is to find the **left end** of a window of length `k`.

**Shrinking from both ends (O(n)).** Start with the whole array; while it has more than `k` elements, remove
whichever end is farther from `x` (on a tie the right end, because the smaller value is preferred).

**Binary search on the left end (O(log(n − k))).** Compare two neighbouring windows, starting at `mid` and at
`mid + 1`. They differ in one element: the first contains `arr[mid]`, the second `arr[mid + k]`.

```text
x − arr[mid]  >  arr[mid + k] − x      → arr[mid + k] is strictly closer: the best window starts right of mid
otherwise                               → the best window starts at mid or left of it
```

This predicate is monotone in `mid` (once moving right stops paying, it never pays again), so the usual
"find the first position where the condition fails" search applies on the range `[0, n − k]`.

**Why the comparison has no absolute values.** `x − arr[mid]` and `arr[mid + k] − x` are signed. If `x` lies
left of both elements the first is negative and the test fails (stay left); if `x` lies right of both the
second is negative and the test succeeds (move right); between them both are the true distances. Using
`abs` breaks arrays with duplicates (`[1, 1, 2, 2, 2, 2, 2, 3, 3]`, x = 3, k = 3).

**Other routes:** binary-search the position of `x` and expand two pointers outwards (O(log n + k)); or sort by
`(|a − x|, a)` and take k (O(n log n), ignores the sortedness).

## Approaches

### 1. Binary search for the left end of the window of k elements

**Complexity.** O(log(n − k)) to locate, O(k) to copy.

**Choose it when** asked this question; the comparison of the leaving and entering elements is the key idea.

<!-- code: binary_search_window -->

### 2. Start with the whole array and drop the farther end until k remain

**Complexity.** O(n − k) steps.

**Choose it when** simplicity matters more than the logarithm.

<!-- code: shrink_from_both_ends -->

## The general form

*Binary search over the position of a fixed-size window, comparing what leaves with what enters:*

- 658 Find K Closest Elements.
- 162 Find Peak Element (compare `a[mid]` with `a[mid + 1]`).
- 4 Median of Two Sorted Arrays (binary search on a partition, comparing the border elements).
- 1901 Find a Peak Element II, 852 Peak Index in a Mountain Array.
- 973 K Closest Points to Origin (unsorted input: heap or quickselect instead).

## Edge cases

- `x` smaller than every element, or larger than every element.
- Ties in distance (the smaller value wins).
- `k = n` and `k = 1`.
- Duplicates.

## Related problems

- 162 Find Peak Element, 973 K Closest Points to Origin, 704 Binary Search, 4 Median of Two Sorted Arrays.
