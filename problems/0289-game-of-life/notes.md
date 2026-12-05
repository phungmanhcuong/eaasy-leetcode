## The task

Compute the next generation of Conway's Game of Life on a board of 0 (dead) and 1 (live) cells, **in place**.
Each cell looks at its eight neighbours:

- a live cell with 2 or 3 live neighbours stays alive, otherwise it dies;
- a dead cell with exactly 3 live neighbours becomes alive.

All cells change **at the same moment**.

## Background

**Simultaneous update is the whole problem.** Every new value depends on *old* values of the neighbours. If a
cell is overwritten as soon as its new value is known, the cells processed later read a mixture of old and new
states and the result is wrong. This is the read-before-write hazard of problem 73 (set matrix zeroes).

**The simple cure: a copy.** Keep the old board, write the new one. O(m·n) extra memory.

**The in-place cure: let each cell hold both states.** A cell needs one bit for the old state and one for the
new. The board stores integers, so there is room:

```text
bit 0 = state in the current generation        bit 1 = state in the next generation
value 0 (00): dead → dead      value 1 (01): live → dead
value 2 (10): dead → live      value 3 (11): live → live
```

Pass 1: for every cell, count live neighbours by reading **bit 0 only** (`value & 1`), which still holds the old
state everywhere, and set bit 1 if the cell lives next. Pass 2: shift every cell right by one. Nothing outside
the board is allocated.

Encoding "before and after" in spare bits or spare values of the same cell is the general technique for
in-place cellular updates (it is the cell-level version of "use the input as scratch space").

**Simplify the rules before coding.** The four rules collapse into one line:

```text
alive next  ⟺  neighbours == 3  or  (alive now and neighbours == 2)
```

**Neighbour loops.** Eight neighbours with bounds checks: either two nested loops over `−1 … 1` skipping the
cell itself, or loop ranges clamped to the board.

**The follow-up** (an infinite board): store only the coordinates of live cells in a set, and for each
generation count, in a hash map, how many live neighbours every cell adjacent to a live cell has. Work is
proportional to the number of live cells, not to the board.

## Approaches

### 1. In place: keep the old state in bit 0, write the new state into bit 1

**Complexity.** O(m·n) time (each cell inspects 8 neighbours), O(1) extra space.

**Choose it when** the in-place requirement is taken seriously.

<!-- code: two_bits -->

### 2. Compute the next generation from a copy

**Complexity.** O(m·n) time and space.

**Choose it when** clarity wins; it is the reference version.

<!-- code: copy_board -->

## The general form

See [problem 73](../0073-set-matrix-zeroes/README.md): *update every cell from the original values of other
cells, in place.* Grid simulations with simultaneous updates:

- 289 Game of Life (two bits per cell).
- 661 Image Smoother (pack the new value in the upper bits).
- 994 Rotting Oranges, 1162 As Far from Land as Possible: updates spread in rounds: BFS levels instead of
  repeated whole-board passes.
- 2257 / 1958-style rule checks on neighbours.

## Edge cases

- A 1 × 1 board; single rows and columns (fewer than eight neighbours).
- Stable patterns (the block) and oscillators (the blinker).
- Cells on the border and in the corners.

## Related problems

- 73 Set Matrix Zeroes, 661 Image Smoother, 994 Rotting Oranges, 48 Rotate Image.
