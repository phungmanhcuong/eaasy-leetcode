## The task

Return the transpose of a matrix: rows become columns and columns become rows.

## Background

**The definition is an index swap.** `result[c][r] = matrix[r][c]`. An `m × n` matrix becomes `n × m`: the
result must be allocated with the dimensions exchanged, which is why a non-square matrix cannot be transposed
in place.

**Square matrices can be transposed in place**: swap `matrix[r][c]` with `matrix[c][r]` for every pair with
`r < c` (only the upper triangle, otherwise every pair is swapped back). That is the first half of rotating an
image by 90° (48: transpose, then reverse each row).

**`zip(*matrix)` in Python.** Unpacking the rows as arguments to `zip` pairs up the first elements, the second
elements, …: the columns. The idiom is worth knowing for any column-wise computation (807, 840, 1380).

**Geometric meaning.** Transposition is a reflection across the main diagonal. Combined with reversals it
yields all rotations and flips of a grid:

| Operation | As a composition |
|---|---|
| rotate 90° clockwise | transpose, then reverse each row |
| rotate 90° counter-clockwise | transpose, then reverse the row order |
| rotate 180° | reverse the row order and each row |

## Approaches

### 1. Build an n x m matrix with result[c][r] = matrix[r][c]

**Complexity.** O(m·n) time, O(1) extra space besides the output.

<!-- code: swap_indices -->

## The general form

*Index mappings on a matrix:*

- 867 Transpose Matrix (`(r, c) → (c, r)`).
- 48 Rotate Image, 1886 Determine Whether Matrix Can Be Obtained By Rotation.
- 832 Flipping an Image, 566 Reshape the Matrix.
- 54 Spiral Matrix, 498 Diagonal Traverse (other traversal orders).
- 766 Toeplitz Matrix.

## Edge cases

- Non-square matrices (the shape changes).
- A single row or a single column.

## Related problems

- 48 Rotate Image, 566 Reshape the Matrix, 832 Flipping an Image.
