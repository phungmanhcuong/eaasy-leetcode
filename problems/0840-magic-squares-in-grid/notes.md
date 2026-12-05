## The task

A 3 × 3 *magic square* contains the numbers **1 to 9 exactly once**, and all rows, columns and both diagonals
have the same sum. Count the 3 × 3 subgrids of the given grid that are magic squares.

## Background

**Slide a fixed window and validate.** There are `(m − 2)(n − 2)` windows and each check costs a constant: no
cleverness needed beyond a correct validator.

**What must be checked.**

1. **The numbers are exactly 1 … 9.** Equal sums alone are not enough: nine 5s have equal sums; so do
   arrangements with numbers above 9 (grid values go up to 15). A boolean array of ten entries (or sorting the
   nine values) checks range and distinctness together.
2. **The sums.** The numbers 1 … 9 add up to 45, so each of the three rows sums to **15**; the common sum is a
   known constant.
3. Rows, columns and both diagonals: eight sums.

**A necessary condition that filters almost everything: the centre is 5.** Adding the four lines through the
centre (middle row, middle column, two diagonals) counts every cell once and the centre four times:
`4 · 15 = 45 + 3 · centre`, hence `centre = 5`. Testing it first rejects most windows in one comparison. With
the centre fixed at 5, each diagonal check becomes "opposite corners add up to 10".

**All 3 × 3 magic squares are known.** There is essentially one (the *Lo Shu* square); its 8 rotations and
reflections are the only solutions. One could compare each window with those 8 patterns, or check that the
border, read clockwise, is a rotation of `4 3 8 1 6 7 2 9` or its reverse.

**Pattern.** *Fixed-size window + constant-time validator*, as in 36 (valid sudoku boxes), 2373 (largest local
values), 661 (image smoother).

## Approaches

### 1. Test every 3 x 3 window: centre 5, the digits 1..9 once each, all eight sums equal to 15

**Complexity.** O(m·n) time, O(1) space.

<!-- code: check_every_window -->

## The general form

*Validate every fixed-size window of a grid:*

- 840 Magic Squares In Grid.
- 36 Valid Sudoku (rows, columns, boxes without repeats).
- 1895 Largest Magic Square (any size: prefix sums of rows, columns and diagonals).
- 2373 Largest Local Values in a Matrix, 661 Image Smoother.
- 2319 Check if Matrix Is X-Matrix.

## Edge cases

- Grids smaller than 3 × 3 (0).
- Windows with equal sums but repeated numbers or numbers outside 1 … 9 (including 0).
- Overlapping windows.

## Related problems

- 36 Valid Sudoku, 1895 Largest Magic Square, 2373.
