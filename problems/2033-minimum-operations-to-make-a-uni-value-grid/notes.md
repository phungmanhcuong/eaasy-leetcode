## The task

In one operation you add or subtract `x` from any cell. Make every cell equal with the fewest operations, or
return −1.

## Background

**Steps of `x` keep the remainder mod `x`.** If two cells have different remainders, they can never be equal: −1.

**Meet at the median.** Moving every value to one target costs the sum of distances (divided by `x`), and the sum of
distances is smallest at the **median** (see [problem 462](../0462-minimum-moves-to-equal-array-elements-ii/README.md)).

## Approaches

### 1. All values must share the same remainder mod x (else -1); then move everything to the median, each step being x

**Complexity.** O(mn log(mn)).

<!-- code: median_steps -->

## The general form

See [problem 462](../0462-minimum-moves-to-equal-array-elements-ii/README.md): meet at the median.

- 2033 Minimum Operations to Make a Uni-Value Grid.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- Different remainders (−1).

## Related problems

- 462.
