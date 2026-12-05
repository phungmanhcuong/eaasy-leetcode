## The task

Find two indexes at least `x` apart whose values are as close as possible. Return the smallest difference.

## Background

**Look left from each `j`.** All indexes `i ≤ j − x` are allowed partners. As `j` moves right, one more index (`j − x`)
becomes allowed. Keep their values in a sorted set, and look up the closest value just above and just below `nums[j]`.

(The Python version uses a sorted list with `insort`. That is O(n) per insert in theory, but it is a fast memory move in
practice.)

## Approaches

### 1. Walk j from x upwards; add nums[j - x] to a sorted set (all indexes far enough left of j), then look up the closest values above and below nums[j]

**Complexity.** O(n log n) with a balanced tree.

<!-- code: sorted_window -->

## The general form

*Closest value among the allowed earlier items: a sorted set plus floor and ceiling lookups.*

- 2817 Minimum Absolute Difference Between Elements With Constraint.
- 220 Contains Duplicate III.

## Edge cases

- `x = 0` (an index may pair with itself: 0).

## Related problems

- 220.
