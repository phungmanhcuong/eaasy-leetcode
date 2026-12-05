## The task

An *increasing path* is a list of points where both `x` and `y` strictly increase. Return the longest increasing path that contains the point
`coordinates[k]`.

## Background

**Split at the given point.** Points before it on the path must be below-left of it (both coordinates smaller); points after it must be
above-right. So the answer is (longest chain among the below-left points) + 1 + (longest chain among the above-right points).

**A 2D chain is a LIS.** Sort by `x`. For equal `x`, put the bigger `y` first, so two points with the same `x` can never both be picked. Then
the longest strictly increasing sequence of `y` values is the longest chain.

## Approaches

### 1. A path through the given point uses only points below-left of it before it and above-right after it; find the longest increasing chain ending at it (from the points below-left) and starting from it (from the points above-right), each with a sorted LIS

**Complexity.** O(n log n).

<!-- code: lis_both_sides -->

## The general form

*Chains in two dimensions: sort by one coordinate (ties reversed), then LIS on the other.*

- 3288 Length of the Longest Increasing Path.
- 354 Russian Doll Envelopes.

## Edge cases

- No point below-left or above-right.

## Related problems

- 354.
