## The task

A warehouse grid has walls `#`, floor `.`, one box `B`, one target `T` and the player `S`. The player walks
on floor cells and pushes the box by walking into it (the box moves one cell in the same direction, if that
cell is floor). Return the minimum number of **pushes** to get the box onto the target, or −1.

## Background

**What is the state?** Where the box can go next depends on where the player stands. So a state is the
pair **(box cell, player cell)**.

**Two kinds of moves with different costs.**

- The player **walks** to a neighbouring free cell (not the box): cost 0, because only pushes count.
- The player **pushes**: walks into the box's cell, and the box moves one cell further: cost 1.

**0-1 BFS.** When edges cost only 0 or 1, use a deque: put 0-cost moves at the **front**, 1-cost moves at
the **back**. States come out in order of their push count, like Dijkstra without a heap. The first time
the box reaches the target, the count is minimal.

**Alternative (two-level BFS).** An outer BFS over (box, side the player is on) counts pushes; for each push
an inner BFS checks that the player can walk to the required side without crossing the box. Same answer,
more code.

**Grid size.** At most 20 × 20 = 400 cells, so at most 160,000 states.

**Related state-space searches:** 1210 (snake with orientation), 773 (sliding puzzle), 864 (keys), 1293
(obstacle budget).

## Approaches

### 1. BFS over (box cell, player cell) states counting pushes; walking moves cost 0 and pushes cost 1 (0-1 BFS with a deque)

**Complexity.** O((m · n)²) states and time.

<!-- code: bfs_box_and_player -->

## The general form

See [problem 1129](../1129-shortest-path-with-alternating-colors/README.md): BFS on an expanded state; and
0-1 BFS when moves cost 0 or 1.

- 1263 Minimum Moves to Move a Box to Their Target Location.
- 1210 Minimum Moves to Reach Target with Rotations.
- 2290 Minimum Obstacle Removal to Reach Corner (0-1 BFS).
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid (0-1 BFS).

## Edge cases

- The player cannot get behind the box (−1).
- The box against a wall (it cannot be pushed away from it).
- Paths where the player must walk around the box.

## Related problems

- 1210, 2290, 1368.
