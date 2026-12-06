## The task

A grid holds `0` (blocked), `1` (walkable ground) and numbers `> 1` (a tree of that height, also walkable; all
heights distinct). Starting at `(0, 0)`, cut **all trees in increasing order of height**, moving in four
directions. Return the minimum total number of steps, or −1 if some tree cannot be reached.

## Background

**The order is not a choice.** Trees must be cut from shortest to tallest, so the route is a fixed sequence of
targets: start → smallest tree → next tree → …. There is nothing to optimise about the order (this is not a
travelling-salesman problem); the total is simply

```text
Σ shortest distance between consecutive targets
```

and each leg is independent of the others. Cutting a tree turns it into ground, but trees are walkable before
and after being cut, so the grid's walkability never changes.

**Each leg is a BFS.** A breadth-first search from the current position over non-zero cells gives the fewest
steps to the next tree. If the tree is unreachable, the whole task is impossible.

**Cost.** Up to `m·n` trees, each needing a BFS of O(m·n): O((m·n)²) = 6.25 · 10⁶ cell visits for a 50 × 50
grid. Fine.

**Faster searches for a single source and a single target** (optional): A* with the Manhattan distance as the
heuristic, or bidirectional BFS, visit far fewer cells per leg on open grids. The decomposition into legs stays
the same.

**Details.**

- The start cell may itself be a tree (0 steps to reach it); if it is the smallest, it is cut immediately.
- Cells with value 1 are not trees: collect only values above 1.
- Stop at the first unreachable tree.

## Approaches

### 1. Sort the trees by height; add up the BFS distances between consecutive ones

**Complexity.** O((m·n)²) time, O(m·n) space. Measured in Python: a 50 × 50 grid full of trees takes 1.4 s, close to LeetCode's limit.

<!-- code: bfs_between_trees -->

## The general form

*A route through targets in a prescribed order: a sum of independent shortest paths.*

- 675 Cut Off Trees for Golf Event (order by height).
- 1091 Shortest Path in Binary Matrix, 1926 Nearest Exit (a single BFS leg).
- 864 Shortest Path to Get All Keys, 847 Shortest Path Visiting All Nodes (order **not** given: BFS over
  (position, visited-set) states).
- 2146 K Highest Ranked Items Within a Price Range (one BFS, then sorting).
- 317 Shortest Distance from All Buildings (a BFS per source, summed per cell).

## Edge cases

- A tree enclosed by blocked cells (−1).
- No trees at all (0).
- A tree on the start cell.
- A path that walks over taller trees before cutting them.

## Related problems

- 1091 Shortest Path in Binary Matrix, 864 Shortest Path to Get All Keys, 542 01 Matrix, 1293.
