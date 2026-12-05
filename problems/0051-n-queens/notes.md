## The task

Place `n` queens on an n × n chessboard so that no two attack each other (no shared row, column or diagonal).
Return all distinct placements, each as a list of strings with `Q` and `.`.

## Background

**Shrink the search space with the structure.** There are (n² choose n) ways to put n queens on the board. Since
each row holds exactly one queen, a placement is a list "column of the queen in row r": nⁿ candidates. Since
columns are all different too, it is a permutation: n!. The diagonals then prune most of those during the search.
Building the row constraint *into the representation* instead of checking it is the first lesson of this problem.

**O(1) attack tests by indexing the lines.** Every square lies on one line of each kind, and each line has a
number:

| Line | Constant along it | Count |
|---|---|---|
| column | `col` | n |
| "\\" diagonal | `row − col` | 2n − 1 |
| "/" diagonal | `row + col` | 2n − 1 |

Three "occupied" flags per square replace a scan of the board. This `row ± col` indexing of diagonals returns in
many grid problems.

**The scheme** is the constraint-satisfaction backtracking of problem 37: place a queen in the next row on a
square that is free in all three line sets, recurse, undo.

## Approaches

### 1. Row by row with column and diagonal flags

**Complexity.** At most n choices in the first row, fewer in each following one: bounded by O(n!), in practice far
less (n = 9: 352 solutions, a few tens of thousands of nodes). Extra space O(n).

**Choose it when** asked this question: readable, and fast enough for n ≤ 9.

<!-- code: backtracking_sets -->

### 2. Row by row with three bitmasks

Describe the current row by three masks of attacked columns: `cols`, and the two diagonal masks. When the search
moves down one row, a "\\" diagonal attack moves one column to the right and a "/" attack one column to the left,
which is one shift each. The free squares of a row are `~(cols | diag | anti)`, and `free & −free` picks one.
Nothing has to be undone: the masks are passed by value.

**Complexity.** The same tree, with a constant number of machine operations per node.

**Choose it when** speed matters (counting solutions for n up to 15 or so is done this way).

> [!NOTE]
> Python integers are unbounded, so the left-shifted mask is cut back to `n` bits with `& full`; in Java the
> final `& ((1 << n) - 1)` when computing `free` does the same job.

<!-- code: bitmask -->

## The general form

*Place items one per row (or per variable) under "all different" constraints along several families of lines:*
keep one occupied-set per family and index it by the line number.

- 52 N-Queens II: count only.
- 37 Sudoku Solver: families are rows, columns and boxes.
- 1001 Grid Illumination: the same four families with counters.
- 498 Diagonal Traverse, 1329 Sort the Matrix Diagonally: `row − col` / `row + col` as bucket keys.

## Edge cases

- n = 1 (one solution), n = 2 and n = 3 (none).
- The number of solutions: 2, 10, 4, 40, 92, 352 for n = 4 … 9.

## Related problems

- 52 N-Queens II, 37 Sudoku Solver, 46 Permutations, 1222 Queens That Can Attack the King.
