## The task

Fill an `m × n` grid row by row with the numbers of `original`. Return `[]` if the sizes do not match.

## Background

**Element `i` goes to row `i / n`, column `i % n`**, if `m · n` equals the length.

## Approaches

### 1. If m * n differs from the length, return empty; otherwise element i goes to row i / n, column i % n

**Complexity.** O(m · n).

<!-- code: reshape -->

## The general form

*Reshape: index `i` ↔ (row `i / n`, column `i % n`).*

- 2022 Convert 1D Array Into 2D Array.
- 566 Reshape the Matrix.

## Edge cases

- Sizes that do not match.

## Related problems

- 566.
