## The task

Two arrays are each sorted in ascending order. Return the median of all their values together. The required running
time is O(log(m + n)), so the arrays may not be merged.

## Background

**What a median is.** The median splits the values into a left half and a right half of equal size (the left half
gets one more when the total is odd) with every left value ≤ every right value. With such a split in hand, the
median is read off its border: the largest left value (odd total), or the mean of the largest left and the smallest
right value (even total).

**From "find a value" to "find a cut".** Take `i` values from the front of the first array and `j` from the front
of the second for the left half. The size is fixed, `i + j = half`, so choosing `i` decides `j`: there is **one
unknown**. Each array is sorted inside, so the split is valid exactly when the two cross conditions hold:

```text
nums1:  ... left1 | right1 ...        left1 <= right2
nums2:  ... left2 | right2 ...        left2 <= right1
```

**Why binary search applies.** Move `i` to the right: `left1` grows and `right2` shrinks (because `j` moves left).
So "`left1 > right2`" is false for small `i` and true for large `i`: a monotone yes/no question, which is what
binary search needs. That is the general lesson of this problem: *binary search works on any monotone predicate, not
only on "is this value in a sorted array".*

## Approaches

### 1. Binary search on the cut of the shorter array

Search `i` in `[0, m]` where `m` is the length of the shorter array. For each `i`, set `j = half - i` and look at
the four border values. `left1 > right2` means too many values came from the first array: go left. `left2 > right1`
means too few: go right. Otherwise the cut is valid and the median is at the border.

**Why the shorter array.** With `m ≤ n`, `j = half - i` always lies in `[0, n]`, so no index check is needed; and
the search is over the smaller range.

**Borders.** A side with no values acts as −∞ (left) or +∞ (right), so a cut at the very start or end of an array
needs no special code.

**Complexity.** Time O(log min(m, n)), space O(1).

**Choose it when** asked for the median: the shortest correct code with the best bound.

<!-- code: partition_binary_search -->

### 2. k-th element, dropping k/2 values per step

Solve the more general question "what is the k-th smallest of both arrays?" and ask it for the middle position(s).
Compare the value `k/2` steps ahead in each array. The smaller of the two, and everything before it in its array,
has at most `k/2 + k/2 − 1 = k − 1` values below it, so none of them can be the k-th: drop them and reduce `k`.

**Complexity.** `k` halves each step: O(log k) = O(log(m + n)) time, O(1) space.

**Choose it when** a rank other than the middle is wanted (a percentile, the k-th smallest pair of two sorted
arrays) or when the cut argument of approach 1 is hard to recall under time pressure.

<!-- code: kth_element -->

### 3. Merge until the middle

Walk both arrays as a merge would, without storing the result, and stop at the middle position. Remember the last
two values taken.

**Complexity.** Time O(m + n), space O(1). It does not meet the required bound (with m + n ≤ 2000 it is still tiny work), and it is
the reference to test the other two against.

**Choose it when** the inputs are small or as the reference version in a random-input test.

<!-- code: merge_to_middle -->

## The general form

*The k-th smallest of several sorted sequences.*

- **Two sorted arrays:** approach 2 as it is; the median is `k = (m + n) / 2`.
- **Many sorted arrays, or a sorted matrix (378):** binary search on the *value*: "how many values are ≤ x?" is
  monotone in `x` and is counted with one binary search per row.
- **A stream:** two heaps, a max-heap for the left half and a min-heap for the right half (295 Find Median from
  Data Stream): the same "left half | right half" picture kept up to date.
- **Unsorted data:** quickselect, expected O(n) (215 Kth Largest Element in an Array).

## Edge cases

- One array empty.
- All values of one array below all values of the other.
- Equal values across the cut.
- Even total: the mean of two integers can end in .5; in Java convert to `double` before adding to stay clear of
  overflow.

## Related problems

- 215 Kth Largest Element in an Array, 295 Find Median from Data Stream, 378 Kth Smallest Element in a Sorted Matrix.
- 35 Search Insert Position: binary search on a monotone predicate in its simplest form.
