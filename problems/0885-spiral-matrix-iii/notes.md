## The task

Starting at `(rStart, cStart)` facing east, walk in a clockwise spiral that grows outwards, passing outside
the grid when necessary, until every cell of the `rows × cols` grid has been visited. Return the grid cells in
the order visited.

## Background

**An outward spiral has a fixed rhythm of side lengths:**

```text
1 east, 1 south, 2 west, 2 north, 3 east, 3 south, 4 west, 4 north, …
```

The length increases by one after every **two** turns. So the walk is three nested loops: side length; twice
per length; step by step. The direction cycles through east → south → west → north with a direction array and
`dir = (dir + 1) mod 4`.

**Leaving the grid.** Unlike the inward spirals of problems 54 and 59 (where the walls of the remaining
rectangle decide the turns), this walk ignores the grid's borders: it simply continues along its geometric
path, and **only positions inside the grid are recorded**. The loop ends when `rows · cols` cells have been
collected.

**Cost.** The spiral must grow until it covers the farthest corner, so its side reaches about
`2 · max(rows, cols)`: O(max(rows, cols)²) steps: up to four times the size of the output, still tiny.

**Design note.** Simulating the simple unbounded process and filtering is far easier than computing, for each
ring, which part of it lies inside the grid. *Prefer the simulation whose rule has no special cases, when its
cost is within a constant factor of the output.*

## Approaches

### 1. Walk a spiral with side lengths 1, 1, 2, 2, 3, 3, ...; record the positions that lie inside the grid

**Complexity.** O(max(rows, cols)²) time, O(1) extra space.

<!-- code: growing_spiral -->

## The general form

*Walks driven by a direction array and a turning rule:*

- 885 Spiral Matrix III (outward; side lengths 1, 1, 2, 2, …).
- 54 Spiral Matrix, 59 Spiral Matrix II (inward; turn at the boundary of the unvisited area).
- 2326 Spiral Matrix IV (fill from a linked list).
- 874 Walking Robot Simulation, 1041 Robot Bounded In Circle.
- 498 Diagonal Traverse (zig-zag with boundary bounces).

## Edge cases

- A single row or a single column (most of the walk is outside the grid).
- Starting in a corner.
- A 1 × 1 grid.

## Related problems

- 54 Spiral Matrix, 59 Spiral Matrix II, 2326, 874.
