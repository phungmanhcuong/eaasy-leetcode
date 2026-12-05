## The task

A 3 × 3 grid holds 9 stones in total, some cells with several. One move shifts a stone to a side neighbour. Return the fewest
moves so that every cell has exactly one stone.

## Background

**Match extra stones to empty cells.** Each extra stone (beyond the first in its cell) must end in some empty cell. Moving it
there costs the grid distance `|dr| + |dc|`. The stones do not block each other, so the total is just the sum of the
distances.

**Very few of them.** There are at most 8 empty cells, so try every way to match extra stones with empty cells (at most
8! = 40,320) and keep the cheapest.

## Approaches

### 1. List one entry per extra stone and one per empty cell (at most 8 each); try every way to match them and add the grid distances; keep the cheapest

**Complexity.** O(8!).

<!-- code: all_matchings -->

## The general form

*Small assignment problem: try every matching (bigger ones: bitmask DP or the Hungarian method).*

- 2850 Minimum Moves to Spread Stones Over Grid.
- 1066 Campus Bikes II.

## Edge cases

- Already one stone per cell (0).

## Related problems

- 1066.
