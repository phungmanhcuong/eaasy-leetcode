## The task

Rotate an n × n matrix by 90° clockwise **in place**: no second matrix may be allocated.

## Background

**The mapping.** Under a clockwise quarter turn the cell `(r, c)` moves to `(c, n − 1 − r)`: the old column
becomes the new row, and the old row, counted from the other side, becomes the new column.

**Rotations are two reflections.** Reflections are easy in place (each is a set of independent swaps), and any
rotation of the square can be composed from two of them:

| Wanted | Compose |
|---|---|
| 90° clockwise | transpose, then reverse each row |
| 90° counter-clockwise | transpose, then reverse each column (or: reverse each row, then transpose) |
| 180° | reverse each row, then reverse the order of the rows |

Check on the mapping: transpose sends `(r, c)` to `(c, r)`; reversing rows sends `(c, r)` to `(c, n − 1 − r)`.

**Rotations are 4-cycles.** Applying the mapping four times returns to the start, so the cells fall into groups
of four that trade places (the centre of an odd square is alone). Each group can be rotated with one temporary
variable. This is the "follow the cycles of a permutation" idea from problem 189, in two dimensions.

## Approaches

### 1. Transpose, then reverse each row

**Complexity.** Each cell is touched a constant number of times: O(n²) time, O(1) space.

**Choose it when** asked this question: two simple loops, hard to get wrong.

> [!NOTE]
> In the transpose loop the inner index starts at `r + 1`. Starting at 0 would swap every pair twice and leave the
> matrix unchanged.

<!-- code: transpose_reverse -->

### 2. Rotate four cells at a time, ring by ring

For each ring (layer) and each position along its top edge, move the four corresponding cells one place round.

**Loop bounds.** Rings `r = 0 … n/2 − 1`; along a ring `c = r … n − 2 − r` (the last cell of the edge belongs to
the next side).

**Complexity.** O(n²) time, O(1) space; half as many writes as approach 1.

**Choose it when** writes are expensive, or the single-pass version is asked for.

<!-- code: four_way_swap -->

## The general form

*Apply a geometric transformation to a grid in place:* write the index mapping, then either factor it into
reflections or follow its cycles.

- 867 Transpose Matrix, 832 Flipping an Image: single reflections.
- 1886 Determine Whether Matrix Can Be Obtained By Rotation: apply this rotation up to four times.
- 54 / 59 Spiral Matrix: the same ring-by-ring indexing.
- 189 Rotate Array: the one-dimensional case (three reversals, or cycles).

## Edge cases

- 1 × 1.
- Odd sizes: the centre cell must stay.
- Even sizes: no centre.

## Related problems

- 54 Spiral Matrix, 73 Set Matrix Zeroes, 189 Rotate Array, 1886.
