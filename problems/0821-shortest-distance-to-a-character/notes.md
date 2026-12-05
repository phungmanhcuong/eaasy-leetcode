## The task

For every position of a string, return the distance to the nearest occurrence of the character `c`
(which occurs at least once).

## Background

**The nearest occurrence is either on the left or on the right.** Compute each separately and take the
minimum:

- **left-to-right pass:** remember the last index where `c` was seen; the distance to the nearest `c` on the
  left is `i − last`;
- **right-to-left pass:** the same from the other side, `last − i`.

**Sentinels instead of special cases.** Before any `c` has been seen there is no occurrence on that side.
Initialising `last` to a position far outside the string (`−n` going right, `2n` going left) yields a distance
of at least `n`, which never wins the minimum: no `if` needed.

**The multi-source BFS view.** Put **all** occurrences of `c` into a queue with distance 0 and expand outward:
each position is reached first by its nearest source. On a line this is equivalent to the two passes; on a
grid or a general graph it is *the* method for "distance to the nearest marked cell" (542 01 Matrix,
994 rotting oranges, 1162 as far from land as possible, 286 walls and gates).

**Why the two-pass trick is DP.** `dist[i] = min(dist[i − 1] + 1, dist[i + 1] + 1)` with `dist = 0` at the
markers; the dependency in both directions is resolved by one sweep per direction. The same forward/backward
sweep solves 2-D distance transforms (542) with four neighbours split into two sweeps.

## Approaches

### 1. Left to right for the nearest occurrence on the left, right to left for the nearest on the right

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: two_passes -->

### 2. Breadth-first search started from every occurrence at once

**Complexity.** O(n) time, O(n) space.

**Choose it when** the structure is not a line.

<!-- code: multi_source_bfs -->

## The general form

*Distance from every cell to the nearest marked cell: sweeps in both directions, or multi-source BFS.*

- 821 Shortest Distance to a Character (line).
- 849 Maximize Distance to Closest Person (line; take the maximum).
- 542 01 Matrix, 1162 As Far from Land as Possible (grid).
- 994 Rotting Oranges, 286 Walls and Gates (BFS by layers).
- 135 Candy, 42 Trapping Rain Water (other left-pass / right-pass combinations).

## Edge cases

- The only occurrence at the first or the last position (one side has no occurrence).
- Positions exactly between two occurrences.
- Every character equal to `c`.

## Related problems

- 849 Maximize Distance to Closest Person, 542 01 Matrix, 135 Candy.
