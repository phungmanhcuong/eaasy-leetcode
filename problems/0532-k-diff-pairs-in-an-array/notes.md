## The task

Count the **unique** pairs of values `(a, b)` taken from two different positions of the array with
`|a − b| = k`. Pairs are compared by value: `(1, 3)` counts once however many 1s and 3s there are.

## Background

Two-sum's lookup (problem 1) with a difference instead of a sum, plus a **uniqueness** requirement that is
where the errors come from.

**Count values, then iterate over distinct values.** Build a frequency map. For each **distinct** value `x`:

- `k > 0`: the pair `{x, x + k}` exists if `x + k` is a key. Looking only upwards (`x + k`, never `x − k`)
  counts each pair once, from its smaller member.
- `k = 0`: the pair is `(x, x)`, which needs **two different positions**: the count of `x` must be at least 2.

Treating `k = 0` like the general case ("is `x + 0` in the map?") is always true and counts every value: the
standard bug. Iterating over array elements instead of distinct keys counts duplicates repeatedly: the other
standard bug.

**Sorted two pointers.** After sorting, keep two indices and compare the gap `a[hi] − a[lo]` with `k`: widen
when it is too small, narrow when too large. On a hit, count once and **skip all copies** of the smaller value.
The pointers must never coincide (a pair needs two positions), which also makes `k = 0` work: equal neighbours
form the pair. After the skip the left pointer may have passed the right one; the loop then moves the right
pointer to just behind it before comparing again, and stops when either pointer leaves the array.

This "two pointers moving in the same direction on a sorted array with a target difference" is the difference
analogue of the opposite-ends technique for a target sum (problem 167).

## Approaches

### 1. Count the values; for each distinct value look up value + k (or a second copy when k = 0)

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: count_map -->

### 2. Sort, then two pointers that keep a gap of k, skipping duplicates

**Complexity.** O(n log n) time; O(1) extra besides the sorted copy.

**Choose it when** memory matters or the data is already sorted.

<!-- code: sort_two_pointers -->

## The general form

*Pairs with a given sum or difference:*

| Problem | Condition | Counts | Tool |
|---|---|---|---|
| 1 Two Sum | a + b = target | one pair of indices | hash map |
| 532 K-diff Pairs in an Array | |a − b| = k | distinct value pairs | frequency map, or sorted two pointers |
| 2006 Count Number of Pairs With Absolute Difference K | |a − b| = k | index pairs | frequency map, multiply counts |
| 1679 Max Number of K-Sum Pairs | a + b = k | disjoint pairs | frequency map, min of counts |
| 167 Two Sum II | a + b = target, sorted | one pair | opposite-end pointers |
| 719 Find K-th Smallest Pair Distance | distances ≤ d | number of pairs | sorted two pointers + binary search |

## Edge cases

- `k = 0` (needs a repeated value; each repeated value counts once).
- Duplicates on either side of a pair.
- Negative values.
- A single element.

## Related problems

- 1 Two Sum, 2006, 1679 Max Number of K-Sum Pairs, 167 Two Sum II.
