## The task

A string of moves `N`, `S`, `E`, `W` starts at the origin. You may change up to `k` moves to any direction. Return the largest Manhattan distance
from the origin reached at any moment.

## Background

**Pick a corner to walk towards.** The farthest point lies towards one of four corners, for example north-east. Then `N` and `E` steps are
*good* (+1 each) and `S` and `W` steps are *bad* (−1 each). The distance after some steps is at least `good − bad`, and exactly that for the best
corner.

**Changes.** Each change turns a bad step into a good one, which adds 2. So after some steps the best is `good − bad + 2 · min(k, bad)`.

Try all four corners and every prefix.

## Approaches

### 1. Pick which two directions count as good (4 choices, e.g. north and east); walking the string, the distance after each step is good - bad, and each change turns one bad step into a good one (+2), so take good - bad + 2 * min(k, bad)

**Complexity.** O(n).

<!-- code: four_corners -->

## The general form

*Manhattan distance maximums: try each sign choice (corner) and the problem becomes one-dimensional.*

- 3443 Maximum Manhattan Distance After K Changes.
- 1131 Maximum of Absolute Value Expression.

## Edge cases

- `k = 0`.

## Related problems

- 1131.
