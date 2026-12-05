## The task

A sorted array of distinct values was rotated between 1 and n times. Return its minimum in O(log n).

## Background

A rotated sorted array is two rising runs, the first entirely above the second (problem 33). The minimum is the
first element of the second run: the **rotation point**.

**A monotone predicate.** Compare any element with the **last** element of the array:

```text
nums:               4  5  6  7  0  1  2
nums[i] <= last?    F  F  F  F  T  T  T
```

False on the whole upper run, true on the whole lower run. The minimum is the first `true`: exactly the
"first true" binary search of problem 34. Inside the loop the comparison can use the current `hi` instead of the
fixed last element, because `hi` always stays inside the lower run (or the range is already sorted).

**Why compare with the right end and not the left.** `nums[mid] >= nums[lo]` cannot separate "mid is in the upper
run" from "the range is not rotated at all" (`[1, 2, 3]`: mid ≥ left, yet the minimum is on the left). The right
end has no such ambiguity: in a rotated range it belongs to the lower run, and in a sorted range it is the
maximum, so `nums[mid] > nums[hi]` is true exactly when the minimum lies strictly to the right of `mid`.

**Template details.** The search keeps the answer inside `[lo, hi]`: `hi = mid` (mid may be the minimum),
`lo = mid + 1` (mid cannot be). The loop runs while `lo < hi` and ends with one candidate. With the lower middle
and `hi = mid`, the range shrinks on every step.

## Approaches

### 1. Binary search: compare the middle with the right end

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: compare_with_right_end -->

### 2. Linear scan for the drop

There is exactly one index where a value is smaller than its predecessor (none if the array is not rotated).

**Complexity.** O(n): the reference version, and what remains when duplicates make the binary search ambiguous
(problem 154).

<!-- code: linear_scan -->

## The general form

See the table in [problem 33](../0033-search-in-rotated-sorted-array/README.md): *binary search on data sorted in
pieces, by a test on the middle that tells which side to drop.* Knowing the rotation point reduces the other
rotated-array questions to ordinary ones: 33 (search), 1752 (was this array sorted and rotated?), 189 in reverse.

## Edge cases

- Not rotated (rotated n times).
- One or two elements.
- The minimum at the first or last index.

## Related problems

- 154 Find Minimum in Rotated Sorted Array II, 33 Search in Rotated Sorted Array, 162 Find Peak Element,
  34 Find First and Last Position.
