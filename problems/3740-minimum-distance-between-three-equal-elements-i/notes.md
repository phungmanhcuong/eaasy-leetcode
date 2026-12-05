## The task

Pick three different indexes `i`, `j`, `k` holding the same value. Their distance is `|i − j| + |j − k| + |k − i|`. Return the smallest distance, or
−1.

## Background

**The distance is `2 · (largest − smallest)`.** The middle index cancels out. So for each value, only three positions that are next to each other in
its sorted position list can be best.

## Approaches

### 1. For three equal values at i < j < k the distance is 2 * (k - i); so for each value, look at its positions in order and take the smallest gap between a position and the one two places later

**Complexity.** O(n).

<!-- code: closest_triples -->

## The general form

*Closest group of equal values: list positions per value; only neighbours in the list matter.*

- 3740 Minimum Distance Between Three Equal Elements I.
- 3741 Minimum Distance Between Three Equal Elements II.

## Edge cases

- No value appears three times (−1).

## Related problems

- 3741, 3488.
