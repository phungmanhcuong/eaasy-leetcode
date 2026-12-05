## The task

Put the nodes of a graph into numbered groups 1, 2, 3, … so that the two ends of every edge are in groups whose numbers
differ by exactly 1. Return the most groups possible, or −1 if it cannot be done.

## Background

**Each connected part can be handled alone,** and their group counts add up (each part gets its own range of numbers).

**When is it impossible?** Along any edge the group number changes by 1, so its parity flips. An odd cycle would need to
come back with a different parity: impossible. So every part must be bipartite.

**How many groups in one part?** Start a BFS from some node: putting each BFS level in its own group works, and the number
of levels is the group count. Different start nodes give different counts, so try every node and keep the most. A
neighbour found on the same level as the current node means an odd cycle.

With at most 500 nodes, a BFS from every node is fast enough.

## Approaches

### 1. Groups must alternate along every edge, so each connected part must be bipartite (no odd cycle, else -1); a part's best group count is the most BFS levels from any of its nodes; add the parts

**Complexity.** O(n · (n + E)).

<!-- code: bfs_from_every_node -->

## The general form

See [problem 785](../0785-is-graph-bipartite/README.md): layers that alternate along edges need a bipartite graph; BFS
levels give the layers.

- 2493 Divide Nodes Into the Maximum Number of Groups.
- 785 Is Graph Bipartite?

## Edge cases

- An odd cycle (−1).
- Several separate parts (their counts add up).

## Related problems

- 785.
