## The task

A classroom has rows of seats, some broken (`#`). Seat as many students as possible so that nobody can copy:
no student may have another student directly to the **left**, **right**, **upper-left** or **upper-right**.
(Students directly in front or behind are fine.)

## Background

**Rows are small: describe each row by a bitmask.** At most 8 seats per row, so a row's seating is one of
2⁸ = 256 patterns.

**What can be checked inside one row:**

- only good seats are used: `mask & ~good == 0`;
- no two neighbours side by side: `mask & (mask << 1) == 0`.

**What links a row to the row above:** the diagonals. The pattern `mask` is compatible with the pattern
`above` when `mask & (above << 1) == 0` and `mask & (above >> 1) == 0`.

**DP row by row.** Keep, for each pattern of the last row, the most students seated so far. For the next
row, try every valid pattern against every pattern above. O(m · 4ⁿ) = 8 · 65,536 checks.

**Bitmask row DP** also solves 1411 (paint a grid), 1659 (grid happiness), 1931, and tiling problems.

## Approaches

### 1. Each row's seating is a bitmask; DP over rows keeps the best total for each mask, checking seats, neighbours in the row, and the diagonals to the row above

**Complexity.** O(m · 4ⁿ) time, O(2ⁿ) space.

<!-- code: row_masks_dp -->

## The general form

*Grids with few columns and rules between neighbouring rows: DP over rows with bitmask states.*

- 1349 Maximum Students Taking Exam.
- 1411 Number of Ways to Paint N × 3 Grid.
- 1659 Maximize Grid Happiness.

## Edge cases

- All seats broken (0).
- One row (every other seat).
- Students in front of each other are allowed.

## Related problems

- 1411, 1659.
