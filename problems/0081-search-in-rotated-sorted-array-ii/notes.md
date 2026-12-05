## The task

A sorted array that **may contain duplicates** was rotated at an unknown point. Decide whether a target is
present.

## Background

In [problem 33](../0033-search-in-rotated-sorted-array/README.md) the values were distinct, and the test
`nums[lo] <= nums[mid]` told with certainty that the left half was sorted. With duplicates that inference
breaks:

```text
[1, 0, 1, 1, 1]      lo = 1, mid = 1, hi = 1      the break is on the left
[1, 1, 1, 0, 1]      lo = 1, mid = 1, hi = 1      the break is on the right
```

The three values a binary search step can look at are identical in both arrays, yet the target 0 lies on
opposite sides. **No comparison of these three values can decide.** This is an information argument, not a
weakness of the code: any algorithm needs Ω(n) steps on inputs like `[1, 1, …, 1, 0, 1, …, 1]`, because the single
different value can hide anywhere.

What can still be done: when `nums[lo] == nums[mid] == nums[hi]` and that value is not the target, the two end
cells cannot be the answer, so drop them (`lo++`, `hi--`) and try again. In every other situation the reasoning
of problem 33 is valid and the range halves. The result: O(log n) on ordinary inputs, degrading smoothly to O(n)
when the array is nearly constant.

The lesson reaches beyond this problem: **binary search needs a test that discards half the range for certain;
when equal keys erase that certainty, the worst case becomes linear.**

## Approaches

### 1. Binary search; shrink both ends when they equal the middle

**Complexity.** O(log n) when the ambiguous case is rare, O(n) in the worst case. Space O(1).

**Choose it when** asked this question; state the worst case, it is the point of the follow-up.

<!-- code: binary_search_shrink -->

### 2. Linear scan

**Complexity.** O(n) time. It has the same worst-case bound as approach 1, which is why the follow-up question
("does the bound change, and why?") is the real content here.

**Choose it when** the array is small, or as the reference version.

<!-- code: linear_scan -->

## The general form

See the table in problem 33. The pair 153 / 154 (find the minimum, without and with duplicates) shows the same
effect: there the ambiguous case is `nums[mid] == nums[hi]`, resolved by `hi--`.

## Edge cases

- All values equal, with and without the target.
- Ends and middle equal, target on either side.
- Duplicates on both sides of the rotation point.
- Not rotated.

## Related problems

- 33 Search in Rotated Sorted Array, 153 / 154 Find Minimum in Rotated Sorted Array, 162 Find Peak Element.
