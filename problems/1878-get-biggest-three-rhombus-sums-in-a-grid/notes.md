## The task

A *rhombus sum* is the sum of the cells on the border of a square turned 45° (a single cell counts too). Return the
three largest **different** rhombus sums, from largest to smallest (fewer if there are not three).

## Background

**Try every rhombus.** Pick a centre and a size `k` (the distance from the centre to each corner) that stays inside
the grid, then walk the four sides. Each side has `k` cells when counted from one corner up to (not including) the
next. The grid is at most 50 × 50, so this is fast enough.

**Faster:** prefix sums along both diagonals give each side in O(1).

**Keep the top three different values** (a sorted set of size 3).

## Approaches

### 1. For every centre and every size that fits, walk the rhombus border and add it up; keep the three largest different sums

**Complexity.** O(m · n · min(m, n)²).

<!-- code: walk_each_border -->

## The general form

*Shapes in a grid: enumerate them; diagonal prefix sums speed up the borders.*

- 1878 Get Biggest Three Rhombus Sums in a Grid.
- 1895 Largest Magic Square.

## Edge cases

- Fewer than three different sums.
- A one-row grid (only single cells).

## Related problems

- 1895.
