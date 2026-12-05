## The task

Can a knight go from `start` to `target` on a chessboard in an even number of moves?

## Background

**Colours.** A knight move changes `x + y` by 1 or 3, an odd amount, so it always lands on the other colour. After an even number of moves the knight is
on the starting colour again.

**Everything is reachable.** On an 8 × 8 board a knight can reach every square, and it can waste moves in pairs (there and back). So an even-length
route exists exactly when the two squares have the same colour (0 moves if they are the same square).

## Approaches

### 1. Every knight move switches the square's colour (x + y changes parity), and on an 8 x 8 board a knight can reach every square; so an even number of moves works exactly when start and target have the same colour

**Complexity.** O(1).

<!-- code: same_colour -->

## The general form

*Parity of path lengths: colour the board so every move switches colour.*

- 3996 Even Number of Knight Moves.
- 1197 Minimum Knight Moves (paid; not in this repo).

## Edge cases

- Start equals target (0 moves: even).

## Related problems

- 688.
