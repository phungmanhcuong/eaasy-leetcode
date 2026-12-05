## The task

In a grid, infected cells (1) spread every night to their four healthy neighbours unless a wall stands on the
shared side. Each day you may wall off **one** region (a connected group of infected cells): the region that
threatens the **most healthy cells**. Then the other regions spread. Repeat until nothing can spread; return
the total number of walls built.

## Background

The strategy is **given** by the statement (always contain the most threatening region), so nothing is
optimised: the task is a careful **simulation**. The work is in getting the three quantities per region right.

**Per round, for every active region compute:**

| Quantity | Definition | Used for |
|---|---|---|
| cells | the infected cells of the region | marking them as quarantined |
| frontier | the **set** of distinct healthy cells adjacent to the region | choosing the region (its size), and spreading |
| walls | the **number of (infected cell, healthy neighbour) sides** | the cost of containing it |

*Frontier size and wall count differ.* A healthy cell touched by two cells of the region is **one** threatened
cell but needs **two** walls. Choosing by walls instead of by frontier size, or counting walls as the frontier
size, are the two classic mistakes.

**One round.**

1. Flood-fill every active region (DFS/BFS over cells with value 1), collecting the three quantities.
2. Pick the region with the largest frontier. If there is none, or its frontier is empty, stop.
3. Add its wall count to the answer; mark its cells with a third state (−1): **quarantined** cells stay
   infected, never spread, and are not healthy (they are ignored by later flood fills and frontiers).
4. Every other region infects its frontier cells.

Regions may **merge** when they spread; recomputing the components from scratch each round handles that
automatically.

**Termination and cost.** Each round quarantines at least one region or ends the process; a round costs
O(m·n). With a 50 × 50 grid the loop is far below the worst-case bound in practice.

**Three cell states** (healthy / active / contained) is the modelling decision that keeps the code simple:
without the third state, a walled region would be rediscovered as active.

## Approaches

### 1. Each round: find the regions, wall off the one that threatens the most cells, let the others spread

**Complexity.** O(rounds · m · n).

<!-- code: simulate_rounds -->

## The general form

*Round-based grid simulations built on connected components:*

- 749 Contain Virus (components with frontiers; one removed per round).
- 994 Rotting Oranges (simultaneous spread: multi-source BFS by layers).
- 289 Game of Life (simultaneous update of every cell).
- 1162 As Far from Land as Possible, 542 01 Matrix (distance to the nearest source).
- 1263 Minimum Moves to Move a Box (state search rather than simulation).

## Edge cases

- No infected cell, or no healthy cell (0 walls).
- A healthy cell threatened from several sides (one frontier cell, several walls).
- Regions that merge after spreading.
- A region whose frontier is empty (already enclosed by the border and other infected cells).

## Related problems

- 994 Rotting Oranges, 200 Number of Islands, 695 Max Area of Island, 463 Island Perimeter.
