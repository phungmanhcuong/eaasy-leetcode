## The task

Players A and B take turns on a 3 × 3 tic-tac-toe board (A first). Given the moves, return `"A"` or `"B"`
if someone has won, `"Draw"` if the board is full with no winner, and `"Pending"` otherwise.

## Background

**Track the lines, not the board.** A player wins by filling one of 8 lines: 3 rows, 3 columns, 2
diagonals. Give A's marks the value +1 and B's marks −1, and keep a sum for each line. A line belongs fully
to one player exactly when its sum is +3 or −3.

Each move updates its row, its column, and a diagonal when the cell is on one (`r == c` for the main
diagonal, `r + c == 2` for the other).

**After the moves:** if no line reached ±3, it is a draw when all 9 cells are used and pending otherwise.

**Why sums work.** A line with 3 cells can only reach +3 if all three are A's marks.

**Related:** 348 (design tic-tac-toe on an n × n board: the same counters give O(1) per move), 794 (valid
tic-tac-toe state), 1001 (line counters on a huge grid).

## Approaches

### 1. Add +1 for A and -1 for B to the row, column and diagonal counters of each move; a counter reaching +3 or -3 decides the game

**Complexity.** O(number of moves).

<!-- code: line_sums -->

## The general form

*Winning lines on a board: one counter per line, updated by each move.*

- 1275 Find Winner on a Tic Tac Toe Game.
- 348 Design Tic-Tac-Toe.
- 794 Valid Tic-Tac-Toe State.
- 1001 Grid Illumination.

## Edge cases

- A win with the 9th move (a win, not a draw).
- Fewer than 9 moves without a winner (pending).
- Wins on each kind of line.

## Related problems

- 348, 794, 1001.
