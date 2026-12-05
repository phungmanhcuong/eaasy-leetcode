## The task

A sorted array that **may contain duplicates** was rotated. Return its minimum, with as few steps as possible.

## Background

[Problem 153](../0153-find-minimum-in-rotated-sorted-array/README.md) compared the middle with the right end:
greater → the minimum is to the right; smaller or equal → it is at `mid` or to the left. With duplicates the
"equal" case splits off and becomes undecidable:

```text
[3, 3, 3, 1, 3]      nums[mid] == nums[hi] == 3,  minimum to the RIGHT of mid
[3, 1, 3, 3, 3]      nums[mid] == nums[hi] == 3,  minimum to the LEFT of mid
```

The same values are seen in both situations, so no rule can pick a half. This is the effect described in problem
81: **equal keys can erase the information binary search relies on**, and the worst case becomes linear.

**The safe step.** When `nums[mid] == nums[hi]`, the element at `hi` is not needed: an equal value remains in
the range at `mid`, so even if `nums[hi]` is the minimum, a copy survives. Shrink by one (`hi--`) and continue.
In the other two cases the range halves as before.

The same trick appears whenever a tie blocks the decision: remove one element that is provably redundant, and
accept a linear worst case (an array of all-equal values needs `n − 1` such steps).

**Is O(n) unavoidable?** Yes: on `[1, 1, …, 1, 0, 1, …, 1]` the single 0 can be at any position, and every
position must be inspected to rule it out.

## Approaches

### 1. Binary search; when the middle equals the right end, drop the right end

**Complexity.** O(log n) when ties are rare; O(n) in the worst case. Space O(1).

**Choose it when** asked this question; state the worst case, it is what the follow-up asks.

<!-- code: binary_search_shrink -->

### 2. Linear scan for the drop

**Complexity.** O(n). The same worst-case bound as approach 1, which is the point of this problem.

<!-- code: linear_scan -->

## The general form

See problems 33 and 81. The pair (153, 154) and the pair (33, 81) are the same story: distinct values give a
clean halving test, duplicates force a "shrink by one" branch.

## Edge cases

- All values equal.
- Equal ends with the minimum on either side of the middle.
- Several copies of the minimum.
- Not rotated.

## Related problems

- 153 Find Minimum in Rotated Sorted Array, 81 Search in Rotated Sorted Array II, 33 Search in Rotated Sorted
  Array.
