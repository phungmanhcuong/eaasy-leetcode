## The task

A knight walks from the top-left to the bottom-right cell of a grid, moving only right or down. Each room adds
its value to his health (negative: a demon; positive: an orb). His health must stay **at least 1 at every
moment**. Return the smallest starting health with which he can make it.

## Background

**Why the forward DP of problem 64 fails.** In "minimum path sum" the state at a cell was one number, the best
sum so far. Here two quantities matter at a cell: the current health and the lowest point reached on the way
(which fixes the starting health needed). A path with a larger current health may have needed a larger start,
and neither dominates the other: `[[1, −3, 3], [0, −2, 0], [−3, −3, −3]]` has a path with the best total that is
not the best answer. A forward DP would have to keep a set of trade-offs per cell.

**Reverse the direction: ask about the future instead of the past.** Define

```text
need[r][c] = the minimum health required when ENTERING cell (r, c) in order to reach the princess alive
```

This depends only on what lies **ahead**, and it is a single number. The knight leaves the cell with
`health + dungeon[r][c]`, and that must cover the cheaper of the two continuations:

```text
need[r][c] = max(1, min(need[r+1][c], need[r][c+1]) − dungeon[r][c])
```

The `max(1, …)` is the constraint itself: even if the room holds a large orb, the knight must be alive when he
steps in. The table is filled from the princess' room backwards; the answer is `need[0][0]`.

"When a forward state would need extra information about the past, define the state as a requirement on the
future and fill the table from the goal" is the lesson; problem 120 hinted at it (compute towards the narrow
end), and games and "minimum initial resource" problems use it all the time.

**The other tool: binary search on the answer.** "Is a starting health of `H` enough?" is easy forwards: carry
the *largest* health achievable at each cell, treating a cell as unreachable when health would drop below 1. The
predicate is monotone in `H`, so binary search finds the smallest `H` (problem 69's recipe). Here the direct DP
is better; the pattern is worth seeing because for many problems only the search version exists.

## Approaches

### 1. Health needed to enter each cell, filled from the princess backwards

**Complexity.** O(m·n) time; one row kept: O(n) memory.

**Choose it when** asked this question.

<!-- code: dp_from_the_end -->

### 2. Binary search on the starting health with a forward feasibility check

**Complexity.** O(m·n) per check × log S checks, where S is the total damage (the search starts with S + 1 as the upper end).

**Choose it when** you cannot see the backward state; it is correct and passes.

<!-- code: binary_search_health -->

## The general form

*Minimum initial resource so that a running total never drops below a bound:*

- 174 Dungeon Game: grid paths; backward DP.
- 1413 Minimum Value to Get Positive Step by Step Sum: one fixed path: `1 − (minimum prefix sum)`.
- 134 Gas Station: a circle; start after the minimum prefix.
- 1631 Path With Minimum Effort, 778 Swim in Rising Water: minimise the worst step of a path: binary search +
  reachability, or Dijkstra with `max` instead of `+`.
- 2087 / 64 / 120: when only the total matters, the forward and backward DPs are both fine.

## Edge cases

- A single room: with a demon (`1 − value`), with an orb or empty (1).
- An orb after a demon cannot repay the demon's damage in advance.
- A large orb must not push the requirement below 1.
- The path with the best total is not always the path with the smallest requirement.

## Related problems

- 64 Minimum Path Sum, 62 Unique Paths, 1413 Minimum Value to Get Positive Step by Step Sum,
  1631 Path With Minimum Effort.
