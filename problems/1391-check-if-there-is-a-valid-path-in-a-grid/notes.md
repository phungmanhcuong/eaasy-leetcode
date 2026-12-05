## The task

Each cell holds a street piece (numbered 1–6) that connects two of its sides: e.g. piece 1 connects left and
right, piece 2 connects up and down, piece 3 connects left and down, and so on. Can you travel from the
top-left cell to the bottom-right cell along the streets?

## Background

**A connection needs both sides.** You can go from a cell to its neighbour only if the current piece opens
toward the neighbour **and** the neighbour's piece opens back toward you. Otherwise the streets do not meet.

**Write each piece as a set of open sides** (up, right, down, left). Then "opens back" means the neighbour's
set contains the opposite direction (`(dir + 2) mod 4`).

**Then it is a normal reachability search** (BFS or DFS) from the start cell.

**Related:** 200 (islands), 1559, 959 (regions cut by slashes).

## Approaches

### 1. BFS from the top-left; move to a neighbour only if the current piece opens toward it and the neighbour opens back

**Complexity.** O(m · n) time and space.

<!-- code: follow_connections -->

## The general form

*Grid searches where moves depend on what is in the cells: encode each cell's allowed directions.*

- 1391 Check if There is a Valid Path in a Grid.
- 959 Regions Cut By Slashes.
- 1368 Minimum Cost to Make at Least One Valid Path.

## Edge cases

- A single cell.
- Pieces next to each other that do not face each other.
- A straight row or column.

## Related problems

- 959, 1368.
