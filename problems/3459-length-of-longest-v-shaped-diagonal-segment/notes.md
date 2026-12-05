## The task

A *V-shaped diagonal segment* starts at a cell with value 1, then follows the values 2, 0, 2, 0, … moving diagonally. It may make at most one
90-degree clockwise turn onto another diagonal. Return the length of the longest one, or 0 if there is none.

## Background

**The next value is fixed.** After a 1 or a 0 comes a 2; after a 2 comes a 0. So the rest of a segment only depends on the cell and the direction.

**Two tables per direction.**

- `straight[d][cell]`: how many cells the pattern lasts going straight in direction `d` from this cell.
- `turn[d][cell]`: the same, but one clockwise turn is still allowed: either keep going (`turn[d]` of the next cell) or turn now (`straight` of the
  clockwise direction, from the cell that way).

Each table is filled row by row, starting from the side the direction moves towards, so the next cell is always ready. The answer is the best
`turn` value at a cell holding 1.

## Approaches

### 1. For each cell and diagonal direction, first compute how far the 2, 0, 2, 0 pattern runs straight from there; then the best length with one clockwise turn still allowed is either going straight (same table, one cell on) or turning now (the straight table of the next direction); start from every 1

**Complexity.** O(4 · m · n).

<!-- code: straight_then_turn -->

## The general form

*Paths in a grid with a fixed pattern and a limited number of turns: one table per (direction, turns left).*

- 3459 Length of Longest V-Shaped Diagonal Segment.
- 2245 Maximum Trailing Zeros in a Cornered Path.

## Edge cases

- No 1 in the grid (0).
- A single 1 (length 1).

## Related problems

- 2245.
