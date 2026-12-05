## The task

A text was written into a grid with a fixed number of rows, going down the diagonals (from each column of the top row,
moving down and right), with spaces in the unused cells. The grid was then read row by row into `encodedText`.
Recover the original text (it has no trailing spaces).

## Background

**Rebuild the grid from the index.** With `cols = length / rows`, cell `(r, c)` is character `r · cols + c`.

**Read the diagonals in order:** for each starting column, step down and right until leaving the grid. Then remove
the spaces at the end (they are padding). Spaces at the start or in the middle are real.

## Approaches

### 1. The text fills a grid with rows rows, row by row; the original was written down the diagonals starting at each column of the top row; read them in that order and drop trailing spaces

**Complexity.** O(n).

<!-- code: read_diagonals -->

## The general form

*Grid ciphers: map index ↔ (row, column), then read in the writing order.*

- 2075 Decode the Slanted Ciphertext.
- 6 Zigzag Conversion.

## Edge cases

- One row (the text itself).
- A leading space.

## Related problems

- 6.
