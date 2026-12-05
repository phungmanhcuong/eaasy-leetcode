## The task

On a 10⁶ × 10⁶ grid with at most 200 blocked cells, decide whether `target` can be reached from `source`
with 4-directional moves.

## Background

**The grid is far too large to search (10¹² cells), but the obstacle is tiny.** The only way a path can fail
is that the blockers **enclose** the source or the target. How much can 200 cells enclose?

**The area bound.** With `B` blocked cells, the largest region they can cut off is obtained by placing them
on a diagonal across a corner of the grid, using the two edges as free walls: a triangle with

```text
1 + 2 + … + (B − 1) = B (B − 1) / 2        cells   (19,900 for B = 200)
```

(Without the help of the edges a closed curve of `B` cells encloses less.)

**Bounded BFS.** Search from the source. One of three things happens:

- the target is found → reachable;
- the search runs out of cells → the source is enclosed (and the target is not inside): unreachable;
- the search has visited **more than `B(B−1)/2` cells** → the source is not enclosed; stop.

**Both ends are needed.** The source being free does not help if the **target** is enclosed. Run the same
bounded search from the target. If both are in the open, they are connected (the unbounded region is one
component); if the two are inside the same enclosure, the first search finds the target directly.

**Hash set for coordinates.** Visited cells and blockers are stored by coordinate (a tuple, or
`r · 10⁶ + c` as a 64-bit key).

**The idea** *"an obstacle of size B can only hide O(B²) cells, so explore just beyond that"* also appears
in coordinate-compressed alternatives (compress to at most `3B` distinct rows and columns and flood-fill the
small compressed grid).

## Approaches

### 1. BFS from the source and from the target, each stopped once it has visited more cells than the blockers could possibly enclose

**Complexity.** O(B²) cells per search.

<!-- code: bounded_bfs_both_ends -->

## The general form

*Search on an implicit huge grid with few obstacles: bound the search by what the obstacles can enclose, or
compress coordinates.*

- 1036 Escape a Large Maze.
- 2258 / 1293-style bounded searches; 815 (implicit graphs).
- 850 Rectangle Area II, 1001 Grid Illumination (never materialise the grid).
- 127 Word Ladder (bidirectional search).

## Edge cases

- No blockers.
- Source or target enclosed against a corner or an edge of the grid.
- Source and target inside the same enclosure (reachable).
- A wall with a gap.

## Related problems

- 1001 Grid Illumination, 200 Number of Islands, 127 Word Ladder.
