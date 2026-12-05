## The task

Count pairs `i < j` with `nums[i] < nums[j]` such that no number strictly between them (by position) has a value strictly between `nums[i]` and
`nums[j]`.

## Background

**Empty boxes.** Draw each element as a point (position, value). A pair is valid when the box between its two points has no point strictly inside.

**Split in half.** Pairs inside each half are counted by recursion. For a pair crossing the middle (`i` on the left, `j` on the right):

- Points on the left after `i` must not land inside the box. So `v_j` must be at most `cap_i`, the smallest value bigger than `v_i` after `i` in the
  left half.
- Points on the right before `j` must not land inside either. So `v_i` must be at least `floor_j`, the largest value smaller than `v_j` before `j` in
  the right half.

So we count pairs with `floor_j ≤ v_i < v_j ≤ cap_i`. Sort the right side by `v_j` (largest first). Add left points to a Fenwick tree once their
`cap_i ≥ v_j`, then count the added values in `[floor_j, v_j)`. Equal values are fine on the box edges, which is why some comparisons are not strict.

## Approaches

### 1. A pair is valid when the box between its two points (positions and values) has no point strictly inside; split the array in half; for i on the left, the partner's value must not exceed the smallest bigger value after i in the left half, and for j on the right, the partner's value must be at least the largest smaller value before j in the right half; count the crossing pairs with a Fenwick tree, and recurse on each half

**Complexity.** O(n log² n).

<!-- code: split_and_count -->

## The general form

*Count pairs whose "box" holds no other point: divide and conquer, with a bound from each side and a Fenwick tree for the crossing pairs.*

- 4055 Count Shadow Pairs II.
- 4054 Count Shadow Pairs I.

## Edge cases

- Equal values (they do not block, and are not pairs themselves).
- A rising array (only neighbours count).

## Related problems

- 4054, 315.
