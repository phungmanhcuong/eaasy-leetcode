## The task

Flip a binary image horizontally (reverse every row) and then invert it (0 ↔ 1). Return the result.

## Background

**Two elementary operations composed.**

- *Reverse a row*: position `c` receives the value from `n − 1 − c`.
- *Invert a bit*: `1 − b`, or `b ^ 1`.

So `result[r][c] = 1 − image[r][n − 1 − c]`: one expression per cell.

**In place with two pointers, and a small observation.** Take a mirrored pair `(lo, hi)` of a row:

| The two bits | After swap + invert |
|---|---|
| different (0, 1) | swap gives (1, 0), invert gives (0, 1): **unchanged** |
| equal (b, b) | swap changes nothing, invert gives (1−b, 1−b): **both flip** |

So only pairs with **equal** bits need touching, and the middle element of an odd-length row is simply
inverted. The loop `lo < hi` plus a final `lo == hi` check (or `lo <= hi` with care not to flip the middle
twice) covers both parities.

**Toggle idioms.** `b ^= 1` flips a 0/1 value in place; `1 − b` does the same arithmetically; for booleans
`!b`.

The converging two-pointer loop is the one from reversing a string (344) and checking a palindrome (125).

## Approaches

### 1. Build each row reversed with every bit flipped

**Complexity.** O(n²) time, a new matrix.

**Choose it when** asked this question.

<!-- code: reverse_then_invert -->

### 2. In place: only positions whose mirror holds the same bit change

**Complexity.** O(n²) time, O(1) extra space.

**Choose it when** the input may be modified.

<!-- code: two_pointers_in_place -->

## The general form

*Row-wise or mirror transformations of a matrix:*

- 832 Flipping an Image (reverse rows, invert).
- 48 Rotate Image (transpose + reverse rows).
- 867 Transpose Matrix, 566 Reshape the Matrix.
- 344 Reverse String (the two-pointer swap).
- 861 Score After Flipping Matrix (choosing which rows / columns to toggle).

## Edge cases

- A 1 × 1 image.
- Odd width (the middle column is inverted once).
- Rows whose mirrored bits all differ (unchanged).

## Related problems

- 48 Rotate Image, 344 Reverse String, 867 Transpose Matrix.
