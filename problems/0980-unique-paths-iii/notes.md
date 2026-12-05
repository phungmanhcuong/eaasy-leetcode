## The task

In a grid with one start (1), one end (2), free cells (0) and obstacles (−1), count the 4-directional walks
from start to end that visit **every non-obstacle cell exactly once**.

## Background

**Counting Hamiltonian paths**: no polynomial algorithm is known in general, and the limits say so
(`rows · cols ≤ 20`). Exhaustive search with pruning is the intended solution.

**Backtracking.**

1. Count the cells to visit (everything except obstacles).
2. DFS from the start: mark the current cell as used, try the four neighbours, **unmark** on return.
3. On reaching the end: it counts only if all other cells have been used (`remaining == 1`). Either way the
   walk stops there, because the end may be visited only once, as the last cell.

The mark / unmark pair is the backtracking template (choose, explore, un-choose) seen in 79 (word search), 51
(N-queens), 46 (permutations).

**How big is the search.** Each step has at most 3 onward moves: a crude bound of `3^18`, but paths block
themselves quickly; real inputs finish instantly.

**Memoised alternative.** The number of completions depends only on *(current cell, set of visited cells)*:
at most `20 · 2^20` states, most of them unreachable. This is the Held-Karp DP over subsets (see 943, 847)
and gives a guaranteed bound; it also shares work between different orders of visiting the same set.

**Compare with 62 / 63** (unique paths with only right / down moves): there the grid is a DAG and a
polynomial DP counts paths; here revisiting constraints make the state exponential.

## Approaches

### 1. DFS from the start marking cells; count the arrivals at the end that have used every free cell

**Complexity.** Exponential in the number of cells; fast for ≤ 20 cells.

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. Memoise on (current cell, set of visited cells)

**Complexity.** O(cells · 2^cells) states in the worst case.

**Choose it when** a provable bound is wanted.

<!-- code: bitmask_memo -->

## The general form

*Paths that must cover everything: backtracking, or DP over (position, visited set).*

- 980 Unique Paths III (count Hamiltonian paths in a grid).
- 847 Shortest Path Visiting All Nodes, 943 Find the Shortest Superstring (subset DP).
- 79 Word Search, 212 Word Search II (backtracking on a grid).
- 62 / 63 Unique Paths (monotone moves: polynomial DP).
- 996 Number of Squareful Arrays (Hamiltonian paths in a small graph).

## Edge cases

- The end reached before all cells are visited (not counted, and the walk may not continue through it).
- A free cell that is unreachable or a dead end (0).
- Start adjacent to the end with nothing else to visit (1).
- Obstacles splitting the grid.

## Related problems

- 62 Unique Paths, 63 Unique Paths II, 79 Word Search, 847.
