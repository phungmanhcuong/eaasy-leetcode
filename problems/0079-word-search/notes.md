## The task

Decide whether a word can be spelled on a grid of letters by a path of horizontally or vertically adjacent cells
that uses no cell twice.

## Background

**Backtracking on a grid.** The path is built one cell at a time: the next cell must be a neighbour, hold the
next letter, and not be on the path already. This is the scheme of problem 37 ("place, recurse, undo") where the
"placement" is stepping onto a cell.

**Why "visited" must be undone.** In a flood fill (200 Number of Islands) a cell is marked once and for all: the
question is reachability. Here the question is about one **simple path**: a cell blocked for the current path may
be needed by a different path. So the mark is set on the way in and removed on the way out. Forgetting the undo
makes the third example pass and the "turn back on a wrong first branch" case fail.

**Marking in place.** Overwriting the cell with a character that cannot match (`#`) serves two purposes with one
comparison: the cell is recognised as used because it no longer equals the wanted letter. The original value is
restored afterwards, so the caller's board is unchanged.

**Why no memo.** The answer for "(cell, position in the word)" depends on which cells the path has used so far.
The state is the whole path, so there is nothing small to memoise; the problem is NP-hard in general, and
pruning is the only lever.

**Cost.** From each of `m·n` start cells, the first step has 4 directions and every later step at most 3 (not
back): O(m · n · 3^L) for a word of length L, with early exit on the first mismatch.

## Approaches

### 1. Depth-first search from every cell, marking the path in the grid

**Complexity.** Time O(m · n · 3^L) worst case; space O(L) for the recursion.

**Choose it when** asked this question.

<!-- code: dfs_backtracking -->

### 2. The same search with two cheap pre-checks

- **Letter counts.** If the board has fewer copies of some letter than the word needs, the answer is no without
  any search.
- **Start from the rarer end.** A path spelled backwards is the same path. Searching the reversed word when its
  first letter is rarer on the board reduces the number of start cells and the early branching.

**Complexity.** The same worst case; on adversarial tests (a board of one letter and a word that ends in a
different one) it changes seconds into microseconds.

**Choose it when** time limits are tight, especially in Python.

<!-- code: dfs_with_pruning -->

## The general form

*Search for a simple path in a grid or graph under a constraint:* DFS with mark / unmark.

- 212 Word Search II: many words at once: walk a **trie** of the words together with the grid.
- 980 Unique Paths III: visit every free cell exactly once.
- 1219 Path with Maximum Gold, 1306 Jump Game III: optimise or test along simple paths.
- 200 Number of Islands, 733 Flood Fill: the reachability relatives, where marks stay.

## Edge cases

- A cell that would have to be reused.
- A wrong first branch that must be abandoned.
- A word longer than the number of cells.
- Boards full of one letter (worst case for the search).

## Related problems

- 212 Word Search II, 200 Number of Islands, 980 Unique Paths III, 37 Sudoku Solver.
