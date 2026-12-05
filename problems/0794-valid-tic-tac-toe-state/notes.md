## The task

Decide whether a given tic-tac-toe position can occur in a legal game: X moves first, the players alternate,
and the game stops as soon as someone has three in a row or the board is full.

## Background

**Derive the rules a legal position must satisfy.**

1. **Counts.** X moves first and turns alternate: `#O ≤ #X ≤ #O + 1`.
2. **If X has a line**, the game ended on X's move: `#X = #O + 1`.
3. **If O has a line**, the game ended on O's move: `#X = #O`.

Rules 2 and 3 cannot both hold, so "both players have a line" is excluded automatically.

**Are these conditions sufficient?** Yes: any position that satisfies them can be reached by playing the
non-winning moves first and the winning line's last piece at the end. A player can legitimately complete **two
lines with one move** (`XOX / OXO / XOX`), which is why "X has two lines" must not be rejected.

**How to be sure: enumerate the game.** Tic-tac-toe is tiny. A depth-first search over actual play (place the
current player's mark in any empty cell, stop when someone has won) visits every reachable position: 5478 of
them. Looking the given board up in that set is a solution by brute force **and** an independent check of the
rule-based one; the tests include both.

*This is a useful general tactic:* when a rule set is error-prone, generate the ground truth exhaustively if
the state space allows, and compare.

**Winning lines.** Flatten the board to 9 cells and list the 8 index triples: 3 rows, 3 columns, 2 diagonals.
A table of lines is shorter and safer than eight hand-written conditions (also used in 348 and 1275).

## Approaches

### 1. Check the piece counts and who may have won, by the turn order

**Complexity.** O(1).

**Choose it when** asked this question.

<!-- code: count_and_win_rules -->

### 2. Generate every board reachable in a real game and look the given one up

**Complexity.** 5478 positions generated once; O(1) per query.

**Choose it when** you want certainty about the rules, or many queries.

<!-- code: enumerate_reachable_boards -->

## The general form

*Validate a game state: invariants of the rules, or membership in the reachable set.*

- 794 Valid Tic-Tac-Toe State.
- 1275 Find Winner on a Tic Tac Toe Game (replay the moves).
- 348 Design Tic-Tac-Toe (O(1) win detection with row / column / diagonal counters).
- 36 Valid Sudoku (constraint validation without solving).
- 773 Sliding Puzzle (reachability by BFS; parity as the invariant).

## Edge cases

- The empty board (valid).
- O has more pieces than X, or X leads by two.
- A winner followed by another move.
- Both players with a line.
- One player with two lines created by a single move (valid).

## Related problems

- 1275 Find Winner on a Tic Tac Toe Game, 348 Design Tic-Tac-Toe, 36 Valid Sudoku.
