## The task

In a grid of colours, take the connected component (4-directional, same colour) containing
`(row, col)`. Its **border** consists of the component's cells that lie on the edge of the grid or touch a
cell outside the component. Paint the border with `color` and return the grid.

## Background

**Flood fill plus a local test.** Explore the component with DFS/BFS. For each of its cells, look at the four
neighbours:

```text
neighbour outside the grid, or of a different colour  →  this cell is on the border
neighbour of the same colour                           →  part of the component: visit it
```

**Do not recolour while exploring.** If a border cell were repainted immediately, later tests "does this
neighbour have the original colour?" would give wrong answers: an interior cell next to it would look like a
border cell, and (when the new colour equals another region's colour) the fill could leak. Two safe designs:

- collect the border cells and paint them **after** the traversal (used here);
- or keep a separate `visited` structure and test membership in the component instead of colours.

**Same colours, different components.** A neighbour with the original colour is always in the same component
(it is adjacent), so comparing colours on the *unmodified* grid is a correct membership test.

**Relatives.** 733 (flood fill: paint the whole component), 463 (island perimeter: count the border edges),
130 (surrounded regions), 200.

## Approaches

### 1. Flood-fill the component; a cell is on its border if it touches the grid edge or a cell outside the component; recolour those afterwards

**Complexity.** O(rows · cols) time and space.

<!-- code: fill_then_colour_border -->

## The general form

*Flood fill with a per-cell classification (inside / border):*

- 1034 Coloring A Border.
- 733 Flood Fill (recolour everything).
- 463 Island Perimeter (count boundary edges).
- 130 Surrounded Regions, 1020 Number of Enclaves.
- 695 Max Area of Island.

## Edge cases

- The new colour equals the old one.
- The new colour equals a neighbouring region's colour.
- A component with interior cells (they keep their colour).
- A single-cell grid.

## Related problems

- 733 Flood Fill, 463 Island Perimeter, 200 Number of Islands.
