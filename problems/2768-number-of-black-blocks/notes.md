## The task

An `m × n` grid has some black cells. For each `k` from 0 to 4, count the 2 × 2 blocks that contain exactly `k` black
cells.

## Background

**The grid is huge, the black cells are few.** Each black cell lies in at most four 2 × 2 blocks (named by their top-left
corner). Count black cells per block in a map. Every block not in the map has 0 black cells, and there are
`(m − 1)(n − 1)` blocks in total.

## Approaches

### 1. Each black cell lies in up to four 2x2 blocks; count black cells per block in a map; the blocks never touched have 0 black cells

**Complexity.** O(k) for `k` black cells.

<!-- code: touched_blocks -->

## The general form

*Huge grid, few marked cells: only count what the marks touch; the rest is "total minus touched".*

- 2768 Number of Black Blocks.
- 1001 Grid Illumination.

## Edge cases

- Counts above 32 bits.

## Related problems

- 1001.
