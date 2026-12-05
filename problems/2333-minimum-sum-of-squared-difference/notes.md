## The task

You may add or subtract 1 from numbers of `nums1` up to `k1` times and of `nums2` up to `k2` times. Minimise
`Σ (nums1[i] − nums2[i])²`.

## Background

**Only the gaps matter.** Each change to either array shrinks one gap `|nums1[i] − nums2[i]|` by 1 (or grows it, which
never helps). So pool the budgets: `k = k1 + k2` steps, each shrinking one gap by 1.

**Shrink the largest gap.** Lowering a gap from `x` to `x − 1` saves `2x − 1`, which is most for the biggest gap. So the
best plan cuts the tallest gaps down to a common level `L`, like mowing a lawn.

**Finding the level.** Binary search the smallest `L` where cutting every gap above `L` down to `L` fits in the budget.
Spend the remaining steps lowering some of the gaps at level `L` to `L − 1` (there are enough of them, since `L − 1`
was too expensive). If everything fits in the budget, the answer is 0.

## Approaches

### 1. Only the differences matter, and the two budgets can be pooled; always shrink the largest differences: binary search the level L that the budget can cut every difference down to, then spend what is left lowering some L's to L - 1

**Complexity.** O(n log max).

<!-- code: lower_to_a_level -->

## The general form

*Spend unit steps to minimise a sum of squares: always cut the largest; find the final level with binary search.*

- 2333 Minimum Sum of Squared Difference.
- 1648 Sell Diminishing-Valued Colored Balls.

## Edge cases

- The budget covers every gap (0).
- Steps left over after reaching the level.

## Related problems

- 1648.
