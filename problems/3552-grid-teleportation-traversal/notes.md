## The task

Walk from the top-left to the bottom-right cell of a grid. `#` is a wall. A step to a neighbouring cell costs 1. Standing on a letter, you may jump
for free to any other cell with the same letter, but each letter's portal can be used only once. Return the fewest moves, or −1.

## Background

**BFS with two costs: 0-1 BFS.** Free jumps go to the front of a deque and normal steps to the back. Then cells come out in order of distance.

**Use each portal once, the first time.** The first time any cell of a letter comes out of the deque, it is reached as early as any cell of that
letter can be. Jumping from there is the best use of the portal, so jump to all its cells then and mark the letter as used.

## Approaches

### 1. BFS where a normal step costs 1 and using a portal costs 0: a deque puts free moves at the front; the first time any cell of a letter is reached, jump to all cells of that letter once, then never use that letter again

**Complexity.** O(m · n).

<!-- code: bfs_with_portals -->

## The general form

*Shortest paths with edge costs 0 and 1: 0-1 BFS with a deque.*

- 3552 Grid Teleportation Traversal.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- The start is a portal.
- The end cannot be reached (−1).

## Related problems

- 1368.
