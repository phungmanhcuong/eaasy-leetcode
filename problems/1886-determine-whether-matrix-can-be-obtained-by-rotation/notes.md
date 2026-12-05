## The task

Can the square binary matrix `mat` be turned into `target` by rotating it 90° some number of times?

## Background

**Only four rotations exist.** Compare, rotate, compare again: at most four times. Rotating clockwise sends
`(r, c)` to `(c, n − 1 − r)`.

## Approaches

### 1. Compare target with mat, then rotate mat 90 degrees and compare again, four times in total

**Complexity.** O(n²).

<!-- code: four_rotations -->

## The general form

*Few possible transformations: try them all.*

- 1886 Determine Whether Matrix Can Be Obtained By Rotation.
- 48 Rotate Image.

## Edge cases

- Already equal (0 rotations).

## Related problems

- 48.
