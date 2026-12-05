## The task

A grid has empty cells (0) and occupied cells (1). You have unlimited `h × w` stamps. Stamps must fit inside the grid,
must not cover any occupied cell, and may overlap each other. Can every empty cell be covered?

## Background

**Stamp everywhere you can.** Overlaps are allowed, so placing a stamp never hurts. Place one at every spot where the
whole `h × w` area is empty. Then check whether every empty cell got covered.

**Two fast tools:**

- **2D prefix sums** count the occupied cells in any rectangle in O(1), to test whether an area is empty.
- **A 2D difference array** records each stamp with 4 updates at its corners. One more prefix-sum pass then gives how
  many stamps cover each cell.

## Approaches

### 1. With 2D prefix sums, test in O(1) whether each h x w area is completely empty; place a stamp there if so (stamps may overlap), recording it in a 2D difference array; then check that every empty cell is covered by some stamp

**Complexity.** O(m · n).

<!-- code: prefix_and_difference -->

## The general form

See [problem 304](../0304-range-sum-query-2d-immutable/README.md): rectangle sums in O(1); a difference array adds a
value to many rectangles cheaply.

- 2132 Stamping the Grid.
- 304 Range Sum Query 2D - Immutable.
- 1109 Corporate Flight Bookings.

## Edge cases

- No empty cells (true).
- A stamp bigger than the grid.

## Related problems

- 304, 1109.
