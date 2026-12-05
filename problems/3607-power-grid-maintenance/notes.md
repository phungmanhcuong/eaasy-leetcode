## The task

Power stations `1..c` are linked into grids by cables. A query `[1, x]` checks station `x`: if it is online, `x` answers; otherwise the online station
with the smallest id in the same grid answers (−1 if none). A query `[2, x]` takes `x` offline for good. Return the answers to the checks.

## Background

**Grids never change.** Going offline does not remove cables, so union-find builds the grids once.

**Smallest online id per grid.** Keep a min-heap of ids per grid. A station going offline is only marked; when a check finds an offline station at the
top of the heap, it pops it. Each station is popped at most once.

## Approaches

### 1. Stations in one grid never change, so find the grids with union-find and keep a min-heap of station ids per grid; going offline just marks the station, and a check skips offline stations at the top of the heap

**Complexity.** O((c + q) log c).

<!-- code: grid_heaps -->

## The general form

*"Smallest still-active item in my group": union-find for groups, min-heaps with lazy deletion.*

- 3607 Power Grid Maintenance.
- 1488 Avoid Flood in The City.

## Edge cases

- A whole grid offline (−1).

## Related problems

- 1488.
