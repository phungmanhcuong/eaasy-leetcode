## The task

A grid of 0 (water) and 1 (land) contains exactly one island (connected horizontally and vertically, without
lakes). Each cell is a unit square. Return the island's perimeter.

## Background

**The perimeter is a sum of local contributions.** It is made of unit edges, and an edge of a land cell belongs
to the perimeter exactly when the other side is **not land** (water, or outside the grid). So no traversal of
the island's outline is needed: look at every land cell on its own and count such sides.

**Equivalent counting by subtraction.** Every land cell starts with 4 sides. Each pair of adjacent land cells
shares one edge that belongs to neither perimeter, removing **2** sides in total (one from each cell):

```text
perimeter = 4 · (land cells) − 2 · (adjacent land pairs)
```

Counting each adjacency once is done by looking only **up** and **left** from each land cell.

**The principle.** *A global quantity that decomposes into independent per-cell (or per-edge) contributions can
be computed in a single scan, without knowing the shape.* The same thinking counts battleships by their first
cell (419), the surface area of stacked cubes (892), and sides of regions.

A flood fill (DFS/BFS from one land cell, adding 1 whenever a step would leave the island) gives the same
number and is the natural approach when there are several islands and only one is wanted; here it is more code
for the same O(m·n).

The promises "one island" and "no lakes" are not used by either formula: both count all land-to-non-land edges,
which is the total perimeter of whatever is there, including the shores of lakes.

## Approaches

### 1. For each land cell count the sides that face water or the border

**Complexity.** O(m·n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_exposed_sides -->

### 2. 4 per land cell, minus 2 for every pair of adjacent land cells

**Complexity.** O(m·n) time, O(1) space.

**Choose it when** you want the formula; two neighbour checks per cell instead of four.

<!-- code: four_minus_shared -->

## The general form

*Measure a region of a grid by summing local contributions:*

- 463 Island Perimeter (exposed sides).
- 892 Surface Area of 3D Shapes, 883 Projection Area of 3D Shapes (the same per column of cubes).
- 419 Battleships in a Board (one canonical cell per object).
- 695 Max Area of Island, 200 Number of Islands (need connectivity: flood fill).
- 2658 / 1254 (properties of each region: traversal required).

## Edge cases

- A single land cell.
- Land on the grid's border (the outside counts as water).
- A full rectangle of land.
- Thin shapes (bars, L shapes).

## Related problems

- 200 Number of Islands, 695 Max Area of Island, 892 Surface Area of 3D Shapes, 733 Flood Fill.
