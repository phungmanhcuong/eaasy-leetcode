## The task

Routes start on any open cell of the bottom row and end on the top row. Each move goes to an open cell in the same row or the row just above, at most
distance `d` away (straight-line distance). Two sideways moves in a row are not allowed. Count the routes, modulo 10⁹ + 7.

## Background

**Work row by row, from the bottom.** For a row, `arrive[c]` counts routes that just reached cell `c` (from below, or by starting there).

- At most one sideways move can follow an arrival. A sideways move reaches cells up to `d` columns away, so `ready[c]` = `arrive[c]` plus the
  arrivals within `d` columns (not `c` itself).
- Moving up one row allows a column shift of at most `⌊√(d² − 1)⌋`. So the next row's `arrive[c]` is the sum of `ready` within that shift.
- In the top row, every `ready` route may stop.

**Fast window sums.** Prefix sums give each "within distance" sum in O(1), so a row costs O(m).

## Approaches

### 1. Count routes row by row from the bottom: 'arrive' counts routes that just reached a cell from below; one sideways move inside the row adds the arrivals within distance d; moving up reaches cells within the column distance allowed by d; prefix sums turn each 'within distance' sum into O(1)

**Complexity.** O(n · m).

<!-- code: rows_with_window_sums -->

## The general form

*Counting paths where each step reaches a window of cells: DP with prefix sums over the window.*

- 3797 Count Routes to Climb a Rectangular Grid.
- 1269 Number of Ways to Stay in the Same Place After Some Steps.

## Edge cases

- A single row (routes are one cell, or one sideways move).
- No open cell in the bottom row (0).

## Related problems

- 3665.
