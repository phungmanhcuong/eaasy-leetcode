## The task

Walk from the top-left to the bottom-right cell, moving only right or down. The cost is the XOR of all values on the path. Return the smallest cost.

## Background

**XOR does not work with "keep the best".** A path with a bigger XOR so far can still end smaller. So keep every XOR a path can have at each cell.

**Small value range.** Values are below 1,024, so XORs are too: each cell has at most 1,024 reachable values. A cell's set is the union of its top and
left neighbours' sets, each XORed with the cell's value. The grid has at most 1,000 cells.

## Approaches

### 1. Values are below 1024, so keep for every cell the set of XORs that some path can have when it reaches it (1,024 flags); a cell's set is its top and left neighbours' sets combined and XORed with its own value

**Complexity.** O(m · n · 1024).

<!-- code: reachable_xors -->

## The general form

*Path problems where the cost is not "add and minimise": keep the set of reachable values when that set is small.*

- 3882 Minimum XOR Path in a Grid.
- 2435 Paths in Matrix Whose Sum Is Divisible by K.

## Edge cases

- One row or one column (a single path).

## Related problems

- 2435.
