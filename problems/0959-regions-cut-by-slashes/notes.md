## The task

An `n × n` grid of unit squares; each square contains `/`, `\` or a blank. The slashes divide the big square
into regions. Return the number of regions.

## Background

The difficulty is representational: a cell cut by a diagonal is no longer one unit of area. Two ways to turn
the picture into a standard component-counting problem.

**1. Four triangles per cell + union-find.** Cut every cell along both diagonals into four triangles: top
(0), right (1), bottom (2), left (3).

```text
' '   joins all four
'/'   joins top with left, and bottom with right
'\'   joins top with right, and bottom with left
```

Between cells, the triangles on a shared edge are always joined: `bottom` of a cell with `top` of the cell
below; `right` with `left` of the cell to the right. The number of regions is the number of union-find
components among the `4n²` triangles.

**2. Upscaling + flood fill.** Draw each cell as a **3 × 3** block of pixels and mark the diagonal pixels of
a slash as walls. Then count 4-connected regions of free pixels, as in 200 (number of islands). Why 3 and not
2: with 2 × 2 blocks, two slashes meeting at a corner leave free pixels that touch only diagonally in some
configurations and regions are cut that should be connected (or leak where they should not); 3 × 3 is the
smallest scale at which a diagonal wall is 4-connected-tight and both sides keep a connected interior.

**3. Euler's formula / cycle counting** (alternative): treat grid points as nodes and slashes plus the border
as edges; every edge that closes a cycle in the union-find adds one region.

**Lesson.** *When the given grid is too coarse for the geometry, refine it:* subdivide cells or scale the
picture up until ordinary connectivity applies.

**JSON note.** In the case file a backslash is written `\\`.

## Approaches

### 1. Split every cell into four triangles; union them according to the character, and with the neighbouring cells; count components

**Complexity.** O(n²) unions.

**Choose it when** asked this question.

<!-- code: four_triangles_union_find -->

### 2. Draw each cell as 3 x 3 pixels with the slash as a wall, then count connected regions of free pixels

**Complexity.** O(9 n²) time and space.

**Choose it when** a flood fill is easier to write than the triangle bookkeeping.

<!-- code: upscale_and_flood_fill -->

## The general form

*Count regions of a subdivided plane: refine the grid, then count components.*

- 959 Regions Cut By Slashes.
- 200 Number of Islands, 695 Max Area of Island (plain flood fill).
- 1254 Number of Closed Islands, 1020 Number of Enclaves.
- 684 Redundant Connection (an edge that closes a cycle creates a face).
- 2812-style grid refinement.

## Edge cases

- A blank grid (1).
- A single slash (2).
- A diamond enclosing a region.
- Slashes meeting at grid points without closing a region.

## Related problems

- 200 Number of Islands, 684 Redundant Connection, 1254.
