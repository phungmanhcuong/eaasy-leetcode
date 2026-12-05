## The task

Paint an `m × n` grid (`m ≤ 5`, `n ≤ 1000`) with three colours so that no two neighbouring cells (up, down, left,
right) share a colour. Count the ways, modulo 10⁹ + 7.

## Background

**Go column by column.** A column has at most 5 cells, so it has at most `3 · 2⁴ = 48` valid colourings (each cell
differs from the one above). A colouring of the next column fits if it differs from the previous column in every
row.

**Count with a DP over columns.** `ways[b]` = colourings of the columns so far that end with pattern `b`. Each new
column adds up the ways of every pattern that fits next to it.

This is [problem 1411](../1411-number-of-ways-to-paint-n-3-grid/README.md) for any small height.

## Approaches

### 1. List every valid colouring of one column (no equal neighbours); for each pair, check they can sit side by side; then count column by column

**Complexity.** O(n · S²) for `S ≤ 48` patterns.

<!-- code: column_states -->

## The general form

See [problem 1411](../1411-number-of-ways-to-paint-n-3-grid/README.md): count grid colourings by column patterns.

- 1931 Painting a Grid With Three Different Colors.
- 1411 Number of Ways to Paint N × 3 Grid.

## Edge cases

- One row.
- One column.

## Related problems

- 1411.
