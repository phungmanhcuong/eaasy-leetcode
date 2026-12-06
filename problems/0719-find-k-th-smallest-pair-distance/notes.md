## The task

The distance of a pair is the absolute difference of its two values. Among all `n(n − 1)/2` pairs of the
array, return the k-th smallest distance.

## Background

With `n = 10⁴` there are 5 · 10⁷ pairs: listing and sorting them is too slow. As in
[problem 668](../0668-kth-smallest-number-in-multiplication-table/README.md), **binary search on the value**
replaces "find the k-th" by "count how many are ≤ x".

**The monotone predicate.** `count(d)` = number of pairs with distance ≤ `d` never decreases with `d`. The
answer is the smallest `d` with `count(d) ≥ k`. (It is automatically a distance that occurs: if no pair had
distance exactly `d`, then `count(d − 1) = count(d)` and `d` would not be the smallest.)

**Counting pairs within `d` in O(n).** Sort the array. For each right end `j`, the valid partners
`i < j` with `a[j] − a[i] ≤ d` form a contiguous block ending at `j − 1`, and its left border only moves right
as `j` advances: a sliding window.

```text
for right in 0 … n−1:
    while a[right] − a[left] > d:  left += 1
    count += right − left
```

**Cost.** Sorting O(n log n), then about log₂(10⁶) = 20 counting passes of O(n).

**The search space is the value range**, `[0, max − min]`, not the indices. The pattern "sort, then binary
search a threshold with a two-pointer count" also solves 1508-style range sums, 2824 (count pairs with sum
below a target), 2071 and 1648.

**The counting-array alternative** tallies every pair's distance (O(n²)) and walks the tally: quadratic, but
exact and simple; the reference for the tests.

## Approaches

### 1. Sort; binary search on the distance, counting pairs within it with a sliding window

**Complexity.** O(n log n + n log W) time for a value range `W`, O(n) extra space for the sorted copy.

**Choose it when** asked this question.

<!-- code: binary_search_count_pairs -->

### 2. Tally every pair's distance in a counting array, then walk to the k-th

**Complexity.** O(n² + W) time, O(W) space. LeetCode accepts it, but slowly: 0.3 s in Java, 9.4 s in Python.

**Choose it when** `n` is small.

<!-- code: count_every_distance -->

## The general form

See the table in [problem 668](../0668-kth-smallest-number-in-multiplication-table/README.md): k-th smallest of
an implicit collection = binary search on the value + a fast count.

- 719 Find K-th Smallest Pair Distance (count with a sliding window on the sorted array).
- 668 Kth Smallest Number in Multiplication Table (count row by row).
- 378 Kth Smallest Element in a Sorted Matrix (staircase count).
- 786 K-th Smallest Prime Fraction (two pointers over fractions).
- 2040 Kth Smallest Product of Two Sorted Arrays.

## Edge cases

- Many equal values (many distances of 0).
- `k = 1` (the smallest gap between sorted neighbours) and `k = n(n − 1)/2` (max − min).
- Two elements.

## Related problems

- 668 Kth Smallest Number in Multiplication Table, 378, 786 K-th Smallest Prime Fraction, 532 K-diff Pairs.
