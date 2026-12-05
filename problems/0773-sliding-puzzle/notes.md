## The task

A 2 × 3 board holds the tiles 1-5 and one blank (0). A move slides a tile adjacent to the blank into it. Return
the minimum number of moves to reach `[[1, 2, 3], [4, 5, 0]]`, or −1 if it is impossible.

## Background

**State-space search.** Each arrangement of the six cells is a state; there are `6! = 720`. A move connects
two states. The minimum number of moves is the shortest path in this graph: **BFS** (as in problem 752).

**Encoding the state.** Flatten the board row by row into a string of six characters (`"123450"` is the goal).
Strings are hashable, compact and easy to compare. An integer encoding works equally well.

**Moves on the flattened board.** The blank at flat index `i` can swap with its grid neighbours. Converting
back and forth between `(row, column)` and the flat index is avoidable: precompute the adjacency of the six
positions once.

```text
positions:  0 1 2        neighbours: 0:(1,3)  1:(0,2,4)  2:(1,5)
            3 4 5                    3:(0,4)  4:(1,3,5)  5:(2,4)
```

Note that indices 2 and 3 are **not** adjacent (end of the first row, start of the second): the table encodes
this, where naive `±1` arithmetic would not.

**Unsolvable boards.** Exactly half of the arrangements cannot be solved (a parity invariant of sliding
puzzles: for a board of odd width, the parity of the number of inversions among the tiles never changes). BFS
discovers this by exhausting the reachable states; the invariant decides it in O(1).

**Search from the goal once.** Moves are reversible, so distances *to* the goal equal distances *from* it. A
single BFS from the solved board labels all 360 solvable states; any number of queries are then lookups. For
bigger puzzles (3 × 3 has 181 440 solvable states, 4 × 4 about 10¹³) one turns to bidirectional search, A*
with the Manhattan-distance heuristic, or IDA*.

## Approaches

### 1. Breadth-first search from the given board over the 720 arrangements

**Complexity.** At most 720 states × 3 moves.

**Choose it when** asked this question.

<!-- code: bfs_from_start -->

### 2. One BFS from the solved board gives the distance of every arrangement; look the start up

**Complexity.** The same once; O(1) per query afterwards.

**Choose it when** many boards are queried.

<!-- code: distances_from_goal -->

## The general form

See the table in [problem 752](../0752-open-the-lock/README.md): BFS over configurations.

- 773 Sliding Puzzle (permutations of a board).
- 752 Open the Lock, 127 Word Ladder (strings with single-position changes).
- 1263 Minimum Moves to Move a Box to Their Target Location (box and player positions).
- 847 Shortest Path Visiting All Nodes (node + visited mask).
- 864 Shortest Path to Get All Keys (cell + key mask).

## Edge cases

- Already solved (0).
- Unsolvable arrangements (−1).
- The blank in a corner (two moves available) or in the middle (three).
- Positions 2 and 3 of the flattened board are not neighbours.

## Related problems

- 752 Open the Lock, 127 Word Ladder, 1263, 864 Shortest Path to Get All Keys.
