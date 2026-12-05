## The task

Some cells start with a colour. Each second, every coloured cell colours its uncoloured neighbours (up, down, left, right), all at once. If several
colours reach a cell in the same second, it takes the largest. Return the final grid.

## Background

**BFS from all sources at once.** Process one level (one second) at a time. During a level, collect every uncoloured cell reached together with the
largest colour reaching it. Colour them only after the whole level, so a cell coloured this second does not spread until the next one.

## Approaches

### 1. Spread from all sources at once, one BFS level at a time; collect every uncoloured cell reached in a level with the largest colour that reaches it, and colour them only after the whole level is done

**Complexity.** O(n · m).

<!-- code: bfs_by_level -->

## The general form

*Things spreading at the same speed from several places: multi-source BFS, level by level.*

- 3905 Multi Source Flood Fill.
- 994 Rotting Oranges.

## Edge cases

- Every cell is a source (unchanged).

## Related problems

- 994, 1162.
