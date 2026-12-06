## The task

A matrix gives the height of each cell of a terrain. Return the volume of rain water that stays trapped after
raining (water flows off the map over the border).

## Background

**Why the 1-D idea does not transfer.** In problem 42 the water above a bar is `min(highest bar to the left,
highest bar to the right) − height`. In two dimensions water can escape along **any winding path**, so "the
highest wall in each of the four directions" is wrong: a cell can be surrounded by tall walls in its row and
column and still drain through a diagonal corridor.

**The right quantity: a minimax path.** The water surface at a cell is

```text
level(cell) = min over all paths from the cell to the border of ( the highest cell on the path )
```

Water rises until it finds the path whose highest point is lowest, and spills there. The trapped amount is
`level − height` for every cell.

**Computing all levels at once: flood inwards from the border, lowest wall first.** Think of the sea rising
around the map. Keep the current **boundary** of the explored region in a min-heap keyed by level; initially
the outer border, with level = height.

```text
pop the lowest boundary cell (level L)
for each unexplored neighbour:
    its water level is max(L, its height)        →  it traps  max(0, L − height)
    push it with that level; mark it explored
```

*Why this is right:* the popped cell is the lowest point of the whole boundary. Any path from the neighbour to
the outside must cross the boundary somewhere, at a level ≥ L, so the neighbour's level is at least `L`; and
through the popped cell it is exactly `max(L, height)`. This is **Dijkstra's algorithm** with path cost
"maximum along the path" instead of "sum" (the same structure as 778 Swim in Rising Water and 1631 Path With
Minimum Effort).

**A slower formulation of the same fixed point.** Start with every inner cell "infinitely full" and repeatedly
lower each cell to `max(height, lowest neighbouring level)` until nothing changes (a Bellman-Ford-style
relaxation). Simple and correct; many sweeps may be needed.

## Approaches

### 1. Min-heap of the boundary: always process the lowest wall and flood inwards

**Complexity.** Every cell enters and leaves the heap once: O(mn log(mn)) time, O(mn) space.

**Choose it when** asked this question.

<!-- code: heap_from_border -->

### 2. Repeat until stable: level = max(height, lowest neighbouring level)

**Complexity.** Each sweep is O(mn); the number of sweeps can be O(mn). It is the reference for
the tests and states the definition directly.

**On LeetCode.** Accepted in both languages: 46 ms in Java, 1095 ms in Python.

<!-- code: relaxation -->

## The general form

*Best path where the cost of a path is its worst cell or edge (minimax / bottleneck paths):* Dijkstra with
`max` in place of `+`, or binary search on the threshold + BFS, or union-find over cells sorted by height.

- 407 Trapping Rain Water II (all cells, sources = the border).
- 778 Swim in Rising Water, 1631 Path With Minimum Effort (one source, one target).
- 1102 Path With Maximum Minimum Value (the maximin mirror image).
- 42 Trapping Rain Water (the 1-D case, where two pointers are the "heap" of size 2).
- 417 Pacific Atlantic Water Flow (reachability from the borders, no heap needed).

## Edge cases

- Maps with fewer than 3 rows or columns (no inner cell: 0).
- A pit whose lowest surrounding wall is on the border side.
- Water escaping through a chain of low inner cells.
- Inner peaks higher than the border.

## Related problems

- 42 Trapping Rain Water, 778 Swim in Rising Water, 1631 Path With Minimum Effort, 417 Pacific Atlantic Water
  Flow.
