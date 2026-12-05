## The task

An 8 × 8 board holds one white rook `'R'`, white bishops `'B'`, black pawns `'p'` and empty squares `'.'`.
Return the number of pawns the rook can capture in one move (it slides horizontally or vertically until it
meets a piece or the border; a bishop blocks it).

## Background

**Ray casting.** Locate the rook; from its square walk in each of the four directions while the squares are
empty. The first non-empty square decides: a pawn counts, a bishop (or the border) does not. Each direction
contributes at most one capture.

**A direction table** `[(1,0), (−1,0), (0,1), (0,−1)]` replaces four copies of the same loop; the same table
with eight entries handles queens (1222: queens that can attack the king; 51 / 52 N-queens checks).

**"First piece in each direction"** is the essence of sliding-piece move generation in chess programs; with
many queries one would precompute, for every square and direction, the nearest occupied square.

## Approaches

### 1. Find the rook, then walk in each of the four directions until a piece or the border is met

**Complexity.** O(n) per direction on an n × n board; constant for a chess board.

<!-- code: four_rays -->

## The general form

*Scan outward from a cell along fixed directions until something is hit:*

- 999 Available Captures for Rook.
- 1222 Queens That Can Attack the King.
- 36 Valid Sudoku, 51 N-Queens (row / column / diagonal checks).
- 2257 Count Unguarded Cells in the Grid (rays from guards until a wall).
- 289 Game of Life (the eight neighbours only).

## Edge cases

- A bishop between the rook and a pawn (blocked).
- Two pawns in one line (only the nearer counts).
- The rook on the border or in a corner.
- No pawns in line (0).

## Related problems

- 1222, 2257, 51 N-Queens.
