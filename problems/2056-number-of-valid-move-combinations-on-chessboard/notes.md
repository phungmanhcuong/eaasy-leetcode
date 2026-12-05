## The task

Up to 4 chess pieces (rooks, queens, bishops) stand on an 8×8 board. Each piece picks a target square it can move to
in a straight line (or stays where it is). All pieces then move at the same time, one square per second, and stop at
their targets. A combination is invalid if two pieces are ever on the same square at the same second. Count the valid
combinations.

## Background

**The numbers are tiny.** A queen has at most 28 targets plus staying, so 4 pieces give at most about 29⁴ ≈ 700,000
combinations. That is small enough to try them all.

**Simulate each combination.** A piece moving `s` squares in direction `(dr, dc)` is at
`start + (dr, dc) · min(t, s)` after `t` seconds. Check seconds 1 to 7 (no move is longer than 7 squares): if two pieces
are on one square at the same time, reject the combination.

**Pieces may pass each other.** Two pieces swapping places between seconds are never on the same square at a whole
second, so that is allowed. A piece that has already stopped still blocks its square.

## Approaches

### 1. List every move of each piece (a direction and a distance, or staying); try every combination (at most 4 pieces); simulate second by second and reject it if two pieces stand on the same square at the same time

**Complexity.** O(moves^pieces · 8 · pieces²).

<!-- code: simulate_combinations -->

## The general form

*Few objects with few choices each: try every combination and simulate it.*

- 2056 Number of Valid Move Combinations On Chessboard.
- 1222 Queens That Can Attack the King.

## Edge cases

- One piece (every target is valid).
- A piece stopping in another piece's path.

## Related problems

- 1222.
