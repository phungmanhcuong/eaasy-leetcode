## The task

The array is a circle. For each query index, return the shortest distance (either way round) to another index holding the same value, or −1.

## Background

**Only neighbours in the group matter.** List the positions of each value in order. The closest equal value is the previous or the next position
in that list, where the first and last also count as neighbours (going around the circle). The distance between `i` and `j` is `min(d, n − d)`
with `d = |i − j|`.

## Approaches

### 1. Group the positions of each value in order; for a position, the closest equal value is its neighbour in that list (the first and last wrap around); the distance on the circle is min(d, n - d)

**Complexity.** O(n + q).

<!-- code: neighbours_in_group -->

## The general form

*"Closest equal value": group positions by value; only neighbours in the group can be closest.*

- 3488 Closest Equal Element Queries.
- 2615 Sum of Distances.

## Edge cases

- A value that appears once (−1).
- The closest copy is reached by going around.

## Related problems

- 2615.
