## The task

`nums` holds 0 to `n − 1` in some order. The only moves are "reverse the whole array" and "move the first element to the end". Return the fewest
moves that sort it, or −1.

## Background

**Few reachable arrays.** Both moves keep the circle of numbers intact (reversing just reads it the other way). So every reachable array is a
rotation of `nums` or of `nums` reversed: at most `2n` arrays. Describe one by its direction (forward or backward) and the index of `nums` it starts
at.

**BFS over those states.** Rotating shifts the start by one step in the current direction; reversing flips the direction and moves the start to the
other end. The array is sorted when it starts at the 0 and reading in its direction gives 0, 1, 2, …; check that once in each direction.

## Approaches

### 1. Every reachable array is a rotation of nums or of nums reversed, so describe it by (direction, starting offset): only 2n states; BFS over them with the two moves, and stop at a state that reads 0, 1, ..., n - 1

**Complexity.** O(n).

<!-- code: bfs_rotations -->

## The general form

*Puzzles with a few global moves: find a small description of every reachable state, then BFS.*

- 3942 Minimum Operations to Sort a Permutation.
- 1806 Minimum Number of Operations to Reinitialize a Permutation.

## Edge cases

- Already sorted (0).
- A permutation that is not a rotation either way (−1).
- Rotating backwards is sometimes cheaper as reverse, rotate, reverse.

## Related problems

- 1806.
