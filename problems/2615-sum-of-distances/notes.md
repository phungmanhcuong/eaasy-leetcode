## The task

For each index `i`, add up `|i − j|` over all other indexes `j` with the same value.

## Background

**This is [problem 2121](../2121-intervals-between-identical-elements/README.md) again.** Group the indexes by value. In a
group, the indexes to the left of `i` contribute `count · i − their sum`, and those to the right `their sum − count · i`.
A running sum makes each step O(1).

## Approaches

### 1. Group the indexes of each value; walking a group in order, the distances to the earlier indexes are count * i - their sum, and to the later ones their sum - count * i

**Complexity.** O(n).

<!-- code: group_prefix_sums -->

## The general form

See [problem 2121](../2121-intervals-between-identical-elements/README.md): sums of distances within groups.

- 2615 Sum of Distances.
- 2121 Intervals Between Identical Elements.

## Edge cases

- Values that appear once (0).

## Related problems

- 2121.
