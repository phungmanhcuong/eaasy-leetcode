## The task

Bus stops `0 … n − 1` form a circle; `distance[i]` is the distance from stop `i` to stop `(i + 1) mod n`.
The bus can travel in both directions. Return the shortest distance between two stops.

## Background

**A circle offers exactly two routes.** Between two stops there is one arc in each direction, and the two
arcs together make up the whole circle:

```text
one arc   = distance[lo] + … + distance[hi − 1]        (lo = smaller index, hi = larger index)
other arc = total − one arc
answer    = min of the two
```

**Normalise the order.** The distance is symmetric, so swap the stops if `start > destination`; then the
"between" arc is a plain subarray and no modular index arithmetic is needed.

**Circular structures: "linear case, or the complement".** The same split solves 918 (maximum circular
subarray: best linear subarray or total minus the worst), 213 (house robber II), 2515 (shortest distance to
a word in a circular array), 1560.

**Many queries.** With prefix sums each query is O(1).

## Approaches

### 1. Sum the clockwise stretch between the two stops; the other direction is the total minus that

**Complexity.** O(n) time, O(1) space.

<!-- code: clockwise_or_total_minus -->

## The general form

See [problem 918](../0918-maximum-sum-circular-subarray/README.md): on a circle, the answer is the linear
case or its complement.

- 1184 Distance Between Bus Stops.
- 2515 Shortest Distance to Target String in a Circular Array.
- 918 Maximum Sum Circular Subarray, 213 House Robber II.
- 134 Gas Station.

## Edge cases

- `start == destination` (0).
- `start > destination`.
- Two stops (the two arcs are the two segments).
- The shorter route goes "backwards".

## Related problems

- 918, 2515, 134 Gas Station.
