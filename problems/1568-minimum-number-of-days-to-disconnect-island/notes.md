## The task

A grid has land (1) and water (0). Each day you can turn one land cell into water. The grid is
*disconnected* when it does not have exactly one island. Return the fewest days to make it disconnected.

## Background

**The answer is never more than 2.** Look at the island's top-left-most land cell (the topmost, and the
leftmost in that row). Above it and to its left there is no land. So it touches the rest of the island
through at most two cells: the one to its right and the one below. Turning those two into water cuts it off
(or, for a tiny island, removes enough land).

**So only three answers are possible.**

- **0:** the grid already has zero islands or more than one.
- **1:** removing some single land cell leaves zero islands or several. Try every land cell and count the
  islands again.
- **2:** otherwise.

**Size.** A 30 × 30 grid has 900 cells; recounting islands for each costs 900 steps: about 810,000 steps.
(Finding "cut vertices" with Tarjan's algorithm does it in one pass, but is not needed here.)

## Approaches

### 1. The answer is 0, 1 or 2: 0 if the land is not exactly one island; 1 if removing some single land cell breaks it; otherwise 2 (a corner can always be cut off with two cells)

**Complexity.** O((m · n)²) time, O(m · n) space.

<!-- code: try_each_cell -->

## The general form

*When the answer is known to be tiny, test each small value directly.*

- 1568 Minimum Number of Days to Disconnect Island.
- 200 Number of Islands.
- 1192 Critical Connections in a Network (cut edges, Tarjan).

## Edge cases

- No land, or already two islands (0).
- A single land cell (removing it leaves no island: 1).
- A bridge cell between two parts (1).

## Related problems

- 200, 1192.
