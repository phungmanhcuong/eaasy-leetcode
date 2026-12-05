## The task

Find the cheapest path from node 0 to node `n − 1` in a directed weighted graph such that the node labels along the path never repeat the same letter
more than `k` times in a row. Nodes may be visited more than once. Return −1 if no path works.

## Background

**Remember the current run.** Whether a step is allowed depends on how many equal labels came just before. So use states (node, run length), with run
length from 1 to `k`. Stepping to a node with the same label adds 1 to the run (not allowed past `k`); a different label resets it to 1.

**Dijkstra on the states.** There are at most `n · k` states. Start at (0, 1). The first time any state of node `n − 1` comes out of the heap, that is
the cheapest path.

## Approaches

### 1. Make a state (node, length of the current run of equal labels, at most k); moving to a node with the same label adds 1 to the run, another label resets it to 1; Dijkstra over these n * k states from (0, 1)

**Complexity.** O((n + m) · k · log(n · k)).

<!-- code: dijkstra_with_run_length -->

## The general form

*Shortest paths with a rule about recent history: add the needed history to the state, then run Dijkstra.*

- 3970 Shortest Path With At Most K Consecutive Identical Characters.
- 1293 Shortest Path in a Grid with Obstacles Elimination.

## Edge cases

- `n = 1` (start is the end: 0).
- Every path has a too-long run (−1).

## Related problems

- 1293, 787.
