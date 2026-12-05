## The task

On an 8 × 8 board with several black queens and one white king, return the queens that can attack the king
directly (a queen cannot attack through another queen).

## Background

**Search from the king, not from the queens.** A queen attacks along rows, columns and diagonals: eight
directions. Seen from the king, at most **one queen per direction** can attack: the nearest one; any queen
behind it is blocked. So cast eight rays from the king and take the first queen on each.

Checking each queen instead requires, for every queen in line with the king, a scan for blockers in
between: more code and more work.

**Direction pairs.** `(dr, dc)` over `{−1, 0, 1}²` without `(0, 0)` enumerates the eight directions; the
ray continues by repeatedly adding the pair. A set (or an 8 × 8 boolean table) answers "is there a queen
here?" in O(1).

**The same ray casting** (see [problem 999](../0999-available-captures-for-rook/README.md), four
directions): 51 / 52 (N-queens attack tests), 2257 (guards and walls), 1958 (legal move in Reversi-like
game), 529 (minesweeper neighbours).

## Approaches

### 1. Walk outward from the king in each of the eight directions; the first queen met on a ray attacks

**Complexity.** At most 8 · 7 cells examined.

<!-- code: rays_from_the_king -->

## The general form

See [problem 999](../0999-available-captures-for-rook/README.md): scan outward along fixed directions.

- 1222 Queens That Can Attack the King (eight rays).
- 999 Available Captures for Rook (four rays).
- 51 N-Queens.
- 2257 Count Unguarded Cells in the Grid.
- 1958 Check if Move is Legal.

## Edge cases

- Two queens on the same ray (only the nearer one).
- The king on the border or in a corner.
- Queens a knight's move away (no attack).
- No attacking queen.

## Related problems

- 999, 51 N-Queens, 2257.
