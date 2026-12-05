## The task

Same as [problem 3740](../3740-minimum-distance-between-three-equal-elements-i/README.md), with up to 10⁵ numbers.

## Background

The method of 3740 is already linear: group positions by value and check each run of three neighbouring positions.

## Approaches

### 1. Same as part I: the distance of three equal values is 2 * (last - first), so check every three neighbouring positions of each value; it is already linear, so it handles 10^5 numbers

**Complexity.** O(n).

<!-- code: closest_triples -->

## The general form

*Closest group of equal values: list positions per value; only neighbours in the list matter.*

- 3741 Minimum Distance Between Three Equal Elements II.
- 3740 Minimum Distance Between Three Equal Elements I.

## Edge cases

- No value appears three times (−1).

## Related problems

- 3740.
