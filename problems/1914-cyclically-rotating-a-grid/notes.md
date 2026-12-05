## The task

A grid is made of rings (layers). Rotate every ring counter-clockwise by one step, `k` times. Return the grid.

## Background

**Each ring is just a loop of cells.** Read a ring's cells in counter-clockwise order into a list; rotating the
ring `k` times moves every value `k` steps along the list. Since a ring of length `L` comes back after `L` steps,
only `k mod L` matters (`k` can be 10⁹).

## Approaches

### 1. Read each layer as a list going around its edge, rotate the list by k mod its length, and write it back

**Complexity.** O(m · n).

<!-- code: rotate_layers -->

## The general form

*Rotate rings of a matrix: flatten each ring into a list, shift the list.*

- 1914 Cyclically Rotating a Grid.
- 54 Spiral Matrix.
- 48 Rotate Image.

## Edge cases

- `k` a multiple of the ring length (no change).

## Related problems

- 54, 48.
