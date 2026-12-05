## The task

A snake of length 2 lies on an `n × n` grid of free (0) and blocked (1) cells, initially on `(0, 0)` and
`(0, 1)`. A move is: one step **right**, one step **down** (keeping the orientation), or a **rotation**
by 90° around its tail cell (clockwise when horizontal, counter-clockwise when vertical), provided the
cells involved are free. Return the minimum number of moves to occupy `(n − 1, n − 2)` and
`(n − 1, n − 1)`, or −1.

## Background

**The state is a configuration, not a cell.** The snake is described by the position of its **tail**
(the top-left of its two cells) and its **orientation**: `2n²` states. Every move costs 1: BFS finds the
minimum.

**Transitions.** With the tail at `(r, c)`:

| Orientation | Move | Requires free | New state |
|---|---|---|---|
| horizontal | right | `(r, c + 2)` | `(r, c + 1, H)` |
| horizontal | down | `(r + 1, c)`, `(r + 1, c + 1)` | `(r + 1, c, H)` |
| horizontal | rotate clockwise | `(r + 1, c)`, `(r + 1, c + 1)` | `(r, c, V)` |
| vertical | down | `(r + 2, c)` | `(r + 1, c, V)` |
| vertical | right | `(r, c + 1)`, `(r + 1, c + 1)` | `(r, c + 1, V)` |
| vertical | rotate counter-clockwise | `(r, c + 1)`, `(r + 1, c + 1)` | `(r, c, H)` |

**A rotation sweeps a 2 × 2 block.** Both the cell the head moves to and the diagonal cell it passes over
must be free: the same condition as the sideways move in that direction, which is why the table pairs them.

**Goal.** Tail at `(n − 1, n − 2)`, horizontal.

**Modelling lesson.** Shortest-path problems about objects with shape (rods, boxes, snakes, multiple
tokens) are BFS over *(position, extra configuration)*: 1263 (box and pusher), 773 (sliding puzzle: the
whole board), 864 (keys held), 1129 (last edge colour).

## Approaches

### 1. BFS over (row, column of the tail, orientation) with four kinds of moves

**Complexity.** O(n²) states, constant work each.

<!-- code: bfs_position_and_orientation -->

## The general form

See [problem 1129](../1129-shortest-path-with-alternating-colors/README.md): BFS on an expanded state.

- 1210 Minimum Moves to Reach Target with Rotations (position + orientation).
- 1263 Minimum Moves to Move a Box to Their Target Location (box + player).
- 773 Sliding Puzzle, 752 Open the Lock.
- 1293 Shortest Path in a Grid with Obstacles Elimination.

## Edge cases

- The smallest grid (2 × 2).
- The target cells blocked or unreachable (−1).
- A rotation blocked only by the diagonal cell.
- Paths that need several rotations.

## Related problems

- 1263, 773 Sliding Puzzle, 1091.
