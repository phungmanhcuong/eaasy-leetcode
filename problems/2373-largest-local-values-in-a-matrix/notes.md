## The task

For every 3 × 3 block of an `n × n` grid, write its largest value into an `(n − 2) × (n − 2)` result.

## Background

**Check each block.** There are `(n − 2)²` blocks of 9 cells each.

## Approaches

### 1. For each 3 x 3 block, write its largest value into the smaller output grid

**Complexity.** O(n² · 9).

<!-- code: max_of_blocks -->

## The general form

*Fixed-size windows over a grid: loop over the top-left corner.*

- 2373 Largest Local Values in a Matrix.
- 661 Image Smoother.

## Edge cases

- A 3 × 3 grid (one block).

## Related problems

- 661.
