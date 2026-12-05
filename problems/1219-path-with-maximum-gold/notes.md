## The task

Each cell of a grid holds some gold (0 = none). Start at any gold cell, walk up / down / left / right,
never enter a cell with 0 gold and never visit a cell twice. Return the maximum gold that can be collected.

## Background

**A longest simple path: exhaustive search.** No polynomial algorithm is known for the longest path in a
general graph; the statement keeps the instance tiny (at most **25 cells contain gold**), so backtracking
is the intended solution.

**Backtracking on a grid.**

```text
collect(r, c):
    if outside or no gold or already on the path: return 0
    take the gold;  mark the cell (set it to 0)
    best = max over the four neighbours of collect(neighbour)
    unmark the cell (restore the gold)
    return gold + best
```

Marking by temporarily writing 0 into the cell makes "no gold" and "already used" the same test. Try every
gold cell as the starting point.

**Why memoisation does not apply.** The best continuation from a cell depends on **which cells are already
on the path**, not just on the cell: the state is exponential. (With at most 25 gold cells a bitmask state
is possible but rarely pays off.)

**Cost.** After the first step each cell has at most 3 onward neighbours: a crude bound of
`25 · 3²⁴`, far from reached in practice because paths block themselves.

**Template.** Choose, explore, un-choose: 79 (word search), 980 (unique paths III), 2596, 51 (N-queens), 37
(sudoku).

## Approaches

### 1. From every gold cell, DFS that marks the cell while it is on the path and unmarks it on the way back

**Complexity.** Exponential in the number of gold cells; fast for the given limit.

<!-- code: dfs_backtracking -->

## The general form

See [problem 980](../0980-unique-paths-iii/README.md): paths without repeated cells.

- 1219 Path with Maximum Gold (best weighted simple path).
- 980 Unique Paths III (count Hamiltonian paths).
- 79 Word Search, 212 Word Search II.
- 329 Longest Increasing Path in a Matrix (acyclic: memoisation works).

## Edge cases

- No gold at all (0).
- Isolated gold cells (the largest one).
- Branching shapes where one arm must be skipped.
- A region that can be walked completely.

## Related problems

- 980, 79 Word Search, 329.
