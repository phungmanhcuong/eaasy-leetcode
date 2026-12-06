## The task

Fill the empty cells of a 9 × 9 Sudoku in place so that every row, column and 3 × 3 box holds the digits 1–9
once. The puzzle has exactly one solution.

## Background

**Constraint satisfaction by backtracking.** Sudoku is the model example of a *constraint satisfaction problem*:
variables (cells), domains (digits 1–9), constraints (all different in each group). The general solving scheme:

```text
solve():
    pick an empty cell               <- which one? (heuristic)
    for each digit still allowed:    <- how is "allowed" known? (bookkeeping)
        place it
        if solve(): return True      <- stop at the first full solution
        remove it                    <- undo
    return False                     <- nothing fits: the caller made a wrong choice
```

Two differences from the enumeration problems (17, 22, 39): the search **stops at the first solution** (the
function returns a boolean that is passed up), and most branches die early.

**Two ideas make it fast.**

1. **Cheap bookkeeping.** Keep for every row, column and box the set of used digits as a bitmask (problem 36).
   The digits allowed in a cell are `~(row | col | box)`: one expression instead of scanning 27 cells. Placing
   and removing a digit flip the same three bits, so one helper serves both.
2. **Most-constrained cell first.** Choosing the empty cell with the fewest allowed digits keeps the tree narrow:
   a cell with one candidate is a forced move, and a cell with none exposes a dead end immediately. This
   heuristic ("minimum remaining values") is the single most effective one for such problems.

General Sudoku (n² × n² boards) is NP-complete; the 9 × 9 case is small enough that good ordering solves any
puzzle in well under a millisecond in Java.

## Approaches

### 1. Backtracking with bitmasks, fewest-candidates cell first

**Complexity.** Exponential in the worst case, as for any known exact method; in practice a few hundred nodes for
hard puzzles. Space: the three mask arrays and a recursion depth of at most 81.

**Choose it when** speed matters or the puzzles are hard.

> [!NOTE]
> Bit tricks used: `mask & (mask − 1)` clears the lowest set bit; `mask & −mask` isolates it;
> `Integer.numberOfTrailingZeros` / `bit_length() − 1` gives its position.

<!-- code: bitmask_most_constrained -->

### 2. Backtracking cell by cell with a rule check

Go through the cells in reading order. For an empty cell try 1–9, testing each digit against its row, column and
box by scanning them.

**Complexity.** Exponential worst case with a much larger tree than approach 1. On LeetCode the Java version is accepted (394 ms), but the Python version runs out of time (6 of 10 tests): use approach 1 in Python.

**Choose it when** writing it for the first time or explaining the scheme: every line maps to a Sudoku rule.

<!-- code: simple_backtracking -->

## The general form

*Find one assignment that satisfies all constraints:* the scheme above with a problem-specific "allowed" test.

- 51 / 52 N-Queens: one queen per row; masks for columns and both diagonals.
- 79 Word Search: the grid cell must match the next letter and be unused.
- 698 Partition to K Equal Sum Subsets, 473 Matchsticks to Square: place items into buckets.
- 1723 Find Minimum Time to Finish All Jobs: the same with an optimisation target.
- Exact cover / Dancing Links: the general machinery behind Sudoku, pentomino tilings and N-Queens.

## Edge cases

- A board that is already complete.
- A single empty cell (forced move).
- Hard puzzles with few clues: only a time issue for approach 2.

## Related problems

- 36 Valid Sudoku, 51 N-Queens, 79 Word Search, 980 Unique Paths III.
