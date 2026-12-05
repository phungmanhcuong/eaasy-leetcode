## The task

Same as [problem 3341](../3341-find-minimum-time-to-reach-last-room-i/README.md), but moves take 1 second, then 2, then 1, then 2, and so
on.

## Background

**The cost of a move depends only on where you are.** Every move changes `row + column` by 1, so after an even number of moves you stand on a
cell with even `row + column`. The 1st, 3rd, 5th… move (cost 1) starts from such a cell; the others (cost 2) start from an odd one. So the
same Dijkstra works, with the cost read from the current cell.

## Approaches

### 1. Same as 3341, but moves alternate between 1 and 2 seconds; on a grid the move number's parity matches the parity of (row + column) of the room you leave, so the cost of a move is known from the cell alone

**Complexity.** O(mn log(mn)).

<!-- code: dijkstra_alternating -->

## The general form

*Costs that alternate by step number: on a grid, the step number's parity equals the cell's colour.*

- 3342 Find Minimum Time to Reach Last Room II.
- 3341 Find Minimum Time to Reach Last Room I.

## Edge cases

- No waiting at all.

## Related problems

- 3341.
