## The task

Changing `nums[i]` by 1 costs `cost[i]`. Make all numbers equal at the lowest total cost.

## Background

**Weighted distance.** Moving everything to a value `t` costs `Σ cost[i] · |nums[i] − t|`. Think of `nums[i]` as appearing
`cost[i]` times: then this is the plain "sum of distances", which is smallest at the **median**.

**The weighted median.** Sort by value and add up the costs; the value where that running total first reaches half of all
the costs is the target.

## Approaches

### 1. The total cost is a weighted sum of distances, which is smallest at the weighted median: sort by value and walk until the cost weight passed reaches half of the total weight

**Complexity.** O(n log n).

<!-- code: weighted_median -->

## The general form

See [problem 462](../0462-minimum-moves-to-equal-array-elements-ii/README.md): meet at the median; with weights, at the
weighted median.

- 2448 Minimum Cost to Make Array Equal.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- Already equal (0).
- Totals above 32 bits.

## Related problems

- 462.
