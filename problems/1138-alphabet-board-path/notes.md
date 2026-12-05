## The task

The letters are laid out on a board

```text
a b c d e
f g h i j
k l m n o
p q r s t
u v w x y
z
```

Starting at `a`, produce a shortest sequence of moves `U D L R` and `!` (type the current letter) that
types the target. Moves may not leave the board.

## Background

**Coordinates from the letter.** Letter number `k` (a = 0) sits at `row = k / 5`, `column = k % 5`. The
shortest way between two cells is any monotone path: `|Δrow| + |Δcolumn|` moves.

**The only obstacle: the last row has a single cell.** `z` is at `(5, 0)`; the cells `(5, 1) … (5, 4)` do
not exist. A path may therefore never move sideways while in row 5:

- **into `z`**: first go **left** to column 0, then down;
- **out of `z`**: first go **up**, then right.

**One fixed order that is always safe: U, L, D, R.** A segment between two letters needs at most one
vertical and one horizontal direction.

- If the vertical move is **up**, doing it first leaves row 5 (if the walk started there) before any
  sideways move.
- If the vertical move is **down** and ends in row 5, the destination is `z` in column 0, so the horizontal
  part can only be leftward, and doing it first reaches column 0 before descending.

"Up and left before down and right" covers both.

**Repeating a letter** needs no move: just `!`.

**Checking.** Several shortest paths exist: the tests replay the moves on the board, reject any step off
the board, and compare the typed text and the length.

## Approaches

### 1. Move between letter cells with the moves ordered up, left, down, right, so that the row containing only z is never crossed sideways

**Complexity.** O(length · board size) characters produced.

<!-- code: up_left_before_down_right -->

## The general form

*Typing or walking on a keyboard grid: positions from indices, Manhattan paths, and missing cells.*

- 1138 Alphabet Board Path.
- 1320 Minimum Distance to Type a Word Using Two Fingers (DP over finger positions).
- 2069 / 874 robot walks on grids.
- 6 Zigzag Conversion, 54 Spiral Matrix (index arithmetic on layouts).

## Edge cases

- Moving to `z` from a column other than 0.
- Moving from `z` to another column.
- Repeated letters (`!` only).
- The first letter `a` (no move).

## Related problems

- 1320, 874 Walking Robot Simulation, 657.
