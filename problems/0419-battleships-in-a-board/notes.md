## The task

A board contains battleships: straight lines of `'X'` cells, 1 cell wide, placed horizontally or vertically,
with at least one empty cell between any two ships. Count the ships. The follow-up: one pass, O(1) extra
memory, without modifying the board.

## Background

**The general tool: count connected components.** Problem 200 (Number of Islands) does it with a flood fill
that marks every cell of a component, either in a visited array (extra memory) or by overwriting the board
(modification). Both are ruled out by the follow-up.

**Count one representative per component.** If every component has exactly one cell that can be recognised
**locally**, counting those cells counts the components, with no marking at all. Ships are straight lines, so
each has a well-defined **first cell**: the top one of a vertical ship, the left one of a horizontal ship. A
cell is a first cell exactly when

```text
it is 'X',   the cell above is not 'X',   and the cell to the left is not 'X'
```

One scan, two neighbour checks per cell, no memory, board untouched.

**Why this works here and not for islands.** For arbitrary shapes no local test identifies a unique
representative (a U-shaped island has two "top-left" cells). The guarantee that ships are straight and
separated is what makes the canonical cell unique. The idea, *count a canonical element of each object instead
of traversing the objects*, appears whenever objects have a rigid shape: counting runs by their first element
(228, 485-style scans), words by their first letter (434), and rectangles by their top-left corner.

## Approaches

### 1. Count only the top-left cell of every ship

**Complexity.** O(m·n) time, O(1) space, read-only.

**Choose it when** asked this question with the follow-up.

<!-- code: count_heads -->

### 2. Find a ship cell, sink the whole ship, count

**Complexity.** O(m·n) time; modifies the board.

**Choose it when** the shapes are not guaranteed to be straight lines: this is the flood fill of problem 200.

<!-- code: dfs_sink -->

## The general form

*Count objects in a grid or sequence:*

| Objects | Method |
|---|---|
| arbitrary connected regions (200, 695, 1254) | flood fill or union-find |
| straight, separated lines (419) | count the first cell of each |
| runs in an array (434 Number of Segments, 228 Summary Ranges) | count positions where a run starts |
| rectangles of land (1992 Find All Groups of Farmland) | top-left corner, then extend |

## Edge cases

- An empty board.
- Ships of length 1.
- Ships along the first row or first column (no cell above / to the left).
- Ships that touch only diagonally (allowed: they are different ships).

## Related problems

- 200 Number of Islands, 1992 Find All Groups of Farmland, 434 Number of Segments in a String, 695 Max Area of
  Island.
