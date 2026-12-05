## The task

Count the strictly increasing paths in a grid (moving up, down, left or right). A single cell is a path. Two paths are
different if their cells differ. Return the count modulo 10⁹ + 7.

## Background

**Count paths by where they end.** A path ending at a cell is either the cell alone, or a path ending at a **smaller**
neighbour, extended by one step. So `paths[cell] = 1 + Σ paths[smaller neighbour]`.

**Order.** Handle cells from small to large values; then every smaller neighbour is already done. (A memoised DFS works
too, as in [problem 329](../0329-longest-increasing-path-in-a-matrix/README.md).)

## Approaches

### 1. paths[cell] = increasing paths that end at that cell = 1 + the paths ending at each smaller neighbour; handle cells from small to large values so neighbours are ready; add everything up

**Complexity.** O(m · n · log(m · n)).

<!-- code: paths_by_value -->

## The general form

See [problem 329](../0329-longest-increasing-path-in-a-matrix/README.md): increasing paths in a grid: DP in value
order (or memoised DFS).

- 2328 Number of Increasing Paths in a Grid.
- 329 Longest Increasing Path in a Matrix.

## Edge cases

- All values equal (only single cells).

## Related problems

- 329.
