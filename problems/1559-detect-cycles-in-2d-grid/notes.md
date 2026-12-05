## The task

In a grid of letters, is there a cycle: a closed path of length at least 4 through neighbouring cells (up,
down, left, right) that all hold the same letter, without immediately stepping back to the previous cell?

## Background

**Treat equal neighbours as linked.** Every pair of side-by-side cells with the same letter is a link. A
cycle exists exactly when some link connects two cells that were **already** connected through other links.

**Union-find does this check.** Go through every link once (to the right and downward). Before joining the
two cells, check whether they are already in the same group. If they are, this link closes a loop.

**Why "length at least 4" takes care of itself.** In a grid, the smallest possible loop is a 2 × 2 square of
4 cells, so any loop found this way is long enough.

**Alternative:** DFS that remembers the cell it came from; reaching an already-visited cell other than the
previous one means a cycle.

**Related:** 684 (redundant connection: the same "already connected" check), 200, 1971.

## Approaches

### 1. Join each cell with its right and lower neighbour of the same letter; joining two cells that are already connected closes a cycle

**Complexity.** O(m · n · α) time, O(m · n) space.

<!-- code: union_find_cycle -->

## The general form

*Cycle in an undirected graph: union-find, a link inside one group closes a cycle.*

- 1559 Detect Cycles in 2D Grid.
- 684 Redundant Connection.
- 261 Graph Valid Tree.

## Edge cases

- A single cell.
- A 2 × 2 block of one letter (the smallest cycle).
- A long snake that never closes.

## Related problems

- 684, 261.
