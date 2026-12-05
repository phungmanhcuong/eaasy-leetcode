## The task

A board holds `'X'` and `'O'`. A region of `'O'`s (connected up, down, left, right) is *surrounded* when none of
its cells lies on the border of the board. Flip every surrounded region to `'X'`, in place.

## Background

**Solve the complement.** Deciding directly whether a region is surrounded means exploring it and remembering
whether the border was touched, then going over it again to flip it. The opposite question is easier: **which
`'O'`s are *not* surrounded?** Exactly those connected to an `'O'` on the border. They can all be found by one
search that starts from the border cells. Everything else is surrounded.

"Start from the cells whose status is known, and spread" is a standard reversal for grid problems: 417 Pacific
Atlantic Water Flow (start from the oceans), 1020 Number of Enclaves, 542 01 Matrix (start from all zeros), 994
Rotting Oranges (start from all rotten ones).

**Flood fill with a temporary mark.** A search over connected cells (DFS or BFS; the order is irrelevant for
reachability) needs a "visited" mark. Writing a third symbol into the board (`'S'` for safe) uses the input as
the visited set. A final pass decodes: `'S'` → `'O'`, remaining `'O'` → `'X'`.

**Recursion depth.** The board can be 200 × 200; a recursive flood fill may nest 40 000 calls, beyond Python's
default limit and risky in Java. The versions here use an explicit stack.

**Union-find view.** Add one virtual node meaning "the outside". Union every border `'O'` with it and every `'O'`
with its `'O'` neighbours; a cell is safe exactly when it is in the outside's group. The virtual node is the
trick worth remembering: it turns "connected to any of many special cells" into "connected to one node".

## Approaches

### 1. Flood fill from the border, then flip the rest

**Complexity.** Every cell is pushed at most once: O(m·n) time; the stack can hold O(m·n) cells in the worst
case.

**Choose it when** asked this question.

<!-- code: border_flood_fill -->

### 2. Union-find with one node for "connected to the border"

**Complexity.** O(m·n·α) time, O(m·n) space.

**Choose it when** connectivity must be maintained while cells change over time (305 Number of Islands II), or to
practise the virtual-node technique.

<!-- code: union_find -->

## The general form

*Classify the cells of a grid by what they are connected to:*

| Problem | Start the search from | Then |
|---|---|---|
| 130 Surrounded Regions | border `'O'`s | flip what was not reached |
| 1020 Number of Enclaves, 1254 Number of Closed Islands | border land | count what was not reached |
| 417 Pacific Atlantic Water Flow | each ocean's border | intersect the two reachable sets |
| 200 Number of Islands | every unvisited land cell | count the searches |
| 733 Flood Fill | one given cell | recolour |

## Edge cases

- Boards with one row or one column (every cell is on the border).
- A region that reaches the border through a thin corridor.
- Diagonal contact does not connect.
- No `'O'` at all; all `'O'`.

## Related problems

- 200 Number of Islands, 417 Pacific Atlantic Water Flow, 1020 Number of Enclaves, 733 Flood Fill.
