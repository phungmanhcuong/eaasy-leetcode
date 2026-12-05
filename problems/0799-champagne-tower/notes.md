## The task

Glasses are stacked in a pyramid (row `r` has `r + 1` glasses), each holding one cup. Champagne is poured into
the top glass; when a glass is full, the excess flows equally into the two glasses below it. After pouring
`poured` cups, how full is glass `query_glass` of row `query_row`?

## Background

**Track what *arrives*, not what stays.** Let `arrived[r][c]` be the total amount that ever flows **into**
glass `(r, c)`. Then

```text
the glass holds        min(1, arrived[r][c])
it passes on           max(0, arrived[r][c] − 1), half to (r+1, c) and half to (r+1, c+1)
```

Because the flow only goes downwards, the rows can be processed top to bottom: a "push" DP in the shape of
Pascal's triangle (each glass feeds the two below it), with a threshold instead of plain addition.

**Why time does not matter.** The final state is independent of the order in which the liquid arrives: every
glass forwards everything beyond its first cup, regardless of when. So the whole amount can be poured "at
once" and propagated row by row.

**Why it is not symmetric by eye.** Middle glasses receive from two parents, edge glasses from one: with 4
cups, the third row holds `0.25, 0.5, 0.25`.

**Clamp only at the end.** Keep the full `arrived` values during the simulation (they can be large) and apply
`min(1, …)` when answering.

**Space.** Each row depends only on the previous one: two rows suffice, or one row updated **from right to
left** (so that a parent's value is still intact when it is read): the same in-place trick as Pascal's
triangle II (119) and the 0/1 knapsack.

**Cost.** At most 100 rows: 5050 glasses.

## Approaches

### 1. Track the amount that arrives at every glass; what exceeds one cup is split between the two glasses below

**Complexity.** O(row²) time and space.

**Choose it when** asked this question.

<!-- code: simulate_rows -->

### 2. The same with a single row updated from right to left

**Complexity.** O(row²) time, O(row) space.

**Choose it when** memory should be minimal.

<!-- code: one_row_in_place -->

## The general form

*Push a quantity down a triangle / grid, each cell passing part of it to its successors:*

- 799 Champagne Tower (excess split in two).
- 118 / 119 Pascal's Triangle (sum of the two parents).
- 120 Triangle (minimum path: pull instead of push).
- 688 Knight Probability in Chessboard (probability mass spread over 8 moves).
- 62 Unique Paths (counts pushed right and down).

## Edge cases

- Nothing poured; exactly one cup (only the top glass is full).
- A row the champagne never reaches (0).
- Far more champagne than the tower needs (clamped to 1).
- Edge glasses versus middle glasses of the same row.

## Related problems

- 118 Pascal's Triangle, 120 Triangle, 688 Knight Probability in Chessboard.
