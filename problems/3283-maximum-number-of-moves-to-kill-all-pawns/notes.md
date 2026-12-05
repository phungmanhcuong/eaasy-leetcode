## The task

A knight and up to 15 pawns stand on a 50 × 50 board. Alice and Bob take turns, Alice first. On a turn, the player picks any pawn, and the
knight captures it using the fewest moves possible. Alice wants the total number of knight moves to be as large as possible, Bob as small as
possible. Return the total when both play well.

## Background

**Only distances matter.** A BFS from the knight's start and from each pawn gives the knight distance between every pair of these points.

**A game DP.** The state is (which pawns are left, where the knight stands). The player to move tries every remaining pawn: Alice keeps the
biggest total, Bob the smallest. Whose turn it is follows from how many pawns are gone.

## Approaches

### 1. BFS on the board gives the knight distance between every pair of interesting squares (start and pawns); then a game DP over (pawns left, where the knight is): Alice takes the max over the next pawn, Bob the min; whose turn it is follows from how many pawns are gone

**Complexity.** O(2ᵖ · p² + p · 50²).

<!-- code: knight_game -->

## The general form

*Two-player games on few items: DP over (remaining set, current position) with max/min by turn.*

- 3283 Maximum Number of Moves to Kill All Pawns.
- 877 Stone Game.

## Edge cases

- One pawn (just the distance to it).

## Related problems

- 877.
