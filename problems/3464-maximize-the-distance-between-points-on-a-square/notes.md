## The task

All points lie on the border of a square with corners `(0, 0)` and `(side, side)`. Pick `k` of them (`k ≥ 4`) so that the smallest Manhattan
distance between two picked points is as large as possible. Return that distance.

## Background

**Unroll the border.** Walk around the border once and give each point its position on that walk, from 0 to `4 · side`. Now the points sit on a
circle of length `4 · side`.

**The answer is at most `side`.** With 4 or more points around a border of length `4 · side`, two of them are at most `side` apart along it.

**For distances up to `side`, the border distance is what counts.** Two points at least `d ≤ side` apart along the border (both ways round) are at
least `d` apart in Manhattan distance too.

**Binary search `d`.** For a given `d`, try each point as the first pick, then greedily jump to the next point at least `d` further along (binary
search), until `k` are picked. The last pick must also be at least `d` before the first one, going around.

## Approaches

### 1. Unroll the square's border into one line of length 4 * side; binary search the distance d; for each start point, jump greedily to the next point at least d further along (binary search) k - 1 times and check the last one is still at least d before the start, going around

**Complexity.** O(n · k · log n · log side).

<!-- code: walk_the_border -->

## The general form

*Spread `k` points as far apart as possible on a circle: binary search the gap, then greedy jumps from each possible start.*

- 3464 Maximize the Distance Between Points on a Square.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- Only the four corners.

## Related problems

- 1552.
