## The task

`grid[i][j]` unit cubes are stacked on cell `(i, j)`, glued to each other and to the neighbouring towers.
Return the total surface area of the resulting shapes (the bottom faces count).

## Background

The three-dimensional version of [problem 463](../0463-island-perimeter/README.md) (island perimeter), with
the same two ways of counting.

**1. Count everything, subtract what is hidden.** A free-standing tower of height `h > 0` has `4h` side faces
plus a top and a bottom: `4h + 2`. Where two adjacent towers of heights `a` and `b` touch, `min(a, b)` unit
squares are glued together, and each glued square hides **two** faces (one on each tower):

```text
area = Σ over non-empty towers (4h + 2)  −  2 · Σ over adjacent pairs min(a, b)
```

Counting each adjacent pair once is done by looking only at the neighbours **below and to the right**.

**2. Count what is exposed, tower by tower.** For each tower: 2 for top and bottom, and for each of its four
sides the part that sticks out above the neighbour, `max(0, h − neighbour)` (a neighbour outside the grid has
height 0).

Both are O(n²) with O(1) memory. The first is "inclusion-exclusion on contacts", the second "local exposure";
knowing both lets one be checked against the other.

**What the projections do not capture.** The projection area (883) counts only what is visible from three
directions; the surface area also includes faces inside holes and under overhangs of the outline, e.g. the
inner walls of a ring.

## Approaches

### 1. Each tower contributes 4h + 2 faces; subtract twice the overlap with each neighbour

**Complexity.** O(n²) time, O(1) space.

**Choose it when** asked this question.

<!-- code: towers_minus_contacts -->

### 2. For each tower add top, bottom and the part of each side that rises above the neighbour

**Complexity.** O(n²) time, O(1) space.

<!-- code: exposed_sides_per_tower -->

## The general form

*Boundary of a union of cells: total faces minus shared faces, or exposed faces per cell.*

- 892 Surface Area of 3D Shapes.
- 463 Island Perimeter (2-D: 4 per cell minus 2 per adjacent pair).
- 883 Projection Area of 3D Shapes.
- 695 Max Area of Island, 200 Number of Islands (cells instead of borders).
- 2658-style grid aggregates.

## Edge cases

- Empty cells (no top or bottom face).
- A hole surrounded by towers (its inner walls count).
- Towers touching only at a corner (nothing hidden).
- A single cube (6).

## Related problems

- 463 Island Perimeter, 883 Projection Area of 3D Shapes, 807.
