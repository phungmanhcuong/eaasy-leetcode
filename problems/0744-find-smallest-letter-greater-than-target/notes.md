## The task

Given a sorted list of letters and a target letter, return the smallest letter in the list that is **strictly
greater** than the target; if there is none, return the first letter of the list.

## Background

**Upper bound.** "The first element strictly greater than `x`" in a sorted array is the *upper bound* of `x`
(`bisect_right` in Python, `upper_bound` in C++). It is the half-open binary search of
[problem 704](../0704-binary-search/README.md) with the predicate `letters[i] > target`:

```text
lo = 0, hi = n
while lo < hi:
    mid = (lo + hi) / 2
    letters[mid] <= target → lo = mid + 1        (mid and everything before it are not greater)
    else                   → hi = mid            (mid might be the first greater one)
```

**Lower bound versus upper bound** differ in one character:

| Wanted | Go right when |
|---|---|
| first element `≥ x` (lower bound) | `a[mid] < x` |
| first element `> x` (upper bound) | `a[mid] ≤ x` |

With duplicates this matters: for `e e e k` and target `e`, the lower bound is index 0, the upper bound
index 3.

**"None" is a valid result of the search.** The search range is `[0, n]`, and `lo == n` means no element is
greater. The wrap-around rule of this problem turns that into index 0: `letters[lo % n]`.

**Linear scan** is the O(n) fallback and makes a good oracle.

## Approaches

### 1. Binary search for the first letter greater than the target; wrap to the first letter if there is none

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: upper_bound -->

### 2. Scan for the first greater letter

**Complexity.** O(n) time.

<!-- code: linear_scan -->

## The general form

See the predicate table in [problem 704](../0704-binary-search/README.md).

- 744 Find Smallest Letter Greater Than Target (upper bound, wrap).
- 35 Search Insert Position (lower bound).
- 34 Find First and Last Position (lower bound and upper bound − 1).
- 2089 Find Target Indices After Sorting Array.
- 1351 Count Negative Numbers in a Sorted Matrix (a boundary per row).

## Edge cases

- The target is greater than or equal to every letter (wrap to the first).
- The target is smaller than every letter (the first).
- Duplicates of the target and of the answer.

## Related problems

- 704 Binary Search, 35 Search Insert Position, 34 Find First and Last Position of Element in Sorted Array.
