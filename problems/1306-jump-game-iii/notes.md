## The task

From index `i` you may jump to `i + arr[i]` or `i − arr[i]` (staying inside the array). Starting at `start`,
can you reach any index whose value is 0?

## Background

**A reachability question on a graph.** Each index is a node with up to two outgoing jumps. Search from
`start` (BFS or DFS), marking visited indices so loops do not run forever. If a 0 is found, answer yes;
if the search runs out, no.

**Each index is visited once:** O(n).

**Related jump games:** 55 (can reach the end), 45 (fewest jumps), 1345 (jump game IV: equal values connect),
1340, 1696.

## Approaches

### 1. BFS from the start index; from i you can go to i + arr[i] or i - arr[i]; stop when a zero is reached

**Complexity.** O(n) time and space.

<!-- code: bfs_jumps -->

## The general form

*Can I get there? Graph search with a visited set.*

- 1306 Jump Game III.
- 55 Jump Game, 45 Jump Game II.
- 1345 Jump Game IV.
- 841 Keys and Rooms.

## Edge cases

- Starting on a 0.
- Loops without a 0.
- Jumps that leave the array.

## Related problems

- 55, 1345, 841.
