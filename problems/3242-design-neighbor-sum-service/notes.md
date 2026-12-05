## The task

An `n × n` grid holds the numbers 0 to `n² − 1` once each. Design a class that returns, for a given value, the sum of its side neighbours
(`adjacentSum`) or of its diagonal neighbours (`diagonalSum`).

## Background

**Remember each value's position** when the class is built. Each question then looks at 4 cells, skipping those outside the grid.

## Approaches

### 1. Values are all different, so remember where each value sits; each question then adds up the 4 side neighbours or the 4 diagonal neighbours that are inside the grid

**Complexity.** O(n²) to build, O(1) per call.

<!-- code: value_positions -->

## The general form

*Questions by value about positions: store a value → position map once.*

- 3242 Design Neighbor Sum Service.
- 3248 Snake in Matrix.

## Edge cases

- Values on the edge or in a corner.

## Related problems

- 3248.
