## The task

A mountain array strictly increases to a single peak and then strictly decreases. Return the index of the peak
in O(log n).

## Background

**Binary search does not need a sorted array: it needs a monotone predicate.** Here the predicate is "the
array is still rising at `i`":

```text
rising(i):  arr[i] < arr[i + 1]          true, true, …, true, false, false, …, false
```

It is true for every index before the peak and false from the peak on. The peak is the **first index where
`rising` is false**: a boundary search (template B of problem 704):

```text
lo = 0, hi = n − 1
while lo < hi:
    mid = (lo + hi) / 2
    rising(mid) → lo = mid + 1          the peak lies strictly to the right
    else        → hi = mid              mid may be the peak
```

`mid + 1` is always in range because `mid < hi`.

**The same search finds a peak in any array** whose neighbours are distinct (162 Find Peak Element): following
the upward slope must end at a peak, even when the array has several.

**Other optima of "one hump" (unimodal) functions.** Binary search on the sign of the slope works for discrete
unimodal sequences; for real-valued unimodal functions **ternary search** compares two interior points instead.

**Mountain arrays as a building block.** 1095 (find a target in a mountain array with few API calls): locate
the peak with this search, then run two ordinary binary searches on the rising and the falling side.

## Approaches

### 1. Binary search comparing arr[mid] with arr[mid + 1]: rising means the peak is to the right

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_slope -->

### 2. Walk up until the next element is smaller

**Complexity.** O(n) time.

**Choose it when** a check of the binary search is needed.

<!-- code: linear_scan -->

## The general form

See the predicate table in [problem 704](../0704-binary-search/README.md).

- 852 Peak Index in a Mountain Array (predicate: rising).
- 162 Find Peak Element, 1901 Find a Peak Element II.
- 1095 Find in Mountain Array (peak, then two searches).
- 153 Find Minimum in Rotated Sorted Array (predicate: greater than the last element).
- 845 Longest Mountain in Array (all mountains inside an arbitrary array: linear scan).

## Edge cases

- The peak at index 1 or at index n − 2.
- The smallest mountain (three elements).

## Related problems

- 162 Find Peak Element, 1095 Find in Mountain Array, 153, 704 Binary Search.
