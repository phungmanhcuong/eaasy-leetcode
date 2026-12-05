## The task

Blocks are stacked into a pyramid: each block rests on two adjacent blocks of the row below, and a triple
`"ABC"` in `allowed` means block `C` may be placed on top of `A` (left) and `B` (right). Given the bottom row,
decide whether the pyramid can be built up to a single block.

## Background

**The structure of the search.** A row of length `L` determines the possible rows of length `L − 1` above it:
position `i` of the next row can be any letter allowed on top of `row[i], row[i + 1]`. The choices at
neighbouring positions are independent **within one step**, but they interact later, because adjacent letters
of the new row must themselves have something allowed above them. Hence a search.

**Depth-first with two levels of recursion.**

- `solve(row)`: can a pyramid be completed on top of `row`? True for length 1.
- building the next row: choose the letter above each adjacent pair in turn (a small backtracking), and when
  the row is complete call `solve` on it.

**Memoise on the row.** Different lower rows can lead to the same upper row; remembering the result for each
row string (in particular the failures) avoids repeating whole subtrees.

**A tempting but wrong DP.** "The set of letters that can top the pyramid over `bottom[i … j]`" computed from
the two overlapping sub-intervals `[i, j−1]` and `[i+1, j]` is **not** correct: the two sub-pyramids share all
their blocks above `bottom[i+1 … j−1]` and must agree on them, which a per-interval set of tops cannot express.
(The last test case separates the two: both three-block sub-pyramids can be built, but only with
different blocks above `B, C`.) Recognising when sub-problems are *not* independent is the lesson.

**Breadth-first over whole rows.** Keep the set of all rows achievable at the current height; from each,
generate every row that can stand on it. If the set becomes empty, fail; reaching length 1 succeeds. With at
most 6 letters and rows of length ≤ 5 above the bottom, a level has at most 6⁵ rows.

**Preprocessing.** Index `allowed` by the base pair: `(left, right) → list of tops` (a list, a string, or a
bitmask of letters).

## Approaches

### 1. Build the next row letter by letter and recurse; remember rows already solved

**Complexity.** Exponential in the worst case; with the memo at most Σ 6^length distinct rows.

**Choose it when** asked this question.

<!-- code: dfs_with_row_memo -->

### 2. Level by level, compute the set of all rows that can stand on any row of the level below

**Complexity.** Bounded by the number of distinct rows per level times the branching.

**Choose it when** you prefer an iterative formulation.

<!-- code: all_rows_level_by_level -->

## The general form

*Search level by level where each level is derived from the one below:*

- 756 Pyramid Transition Matrix.
- 118 / 119 Pascal's Triangle (the deterministic version).
- 79 Word Search, 37 Sudoku Solver (backtracking with constraints between neighbouring choices).
- 464 Can I Win, 698 (memoising states of a search).
- 2221 Find Triangular Sum of an Array.

## Edge cases

- A base pair with no allowed top (immediate failure).
- Several tops for a pair where only some combinations continue.
- The order inside a triple matters (`ABC` is not `BAC`).
- A bottom of length 2 (one block to place).

## Related problems

- 79 Word Search, 37 Sudoku Solver, 118 Pascal's Triangle.
