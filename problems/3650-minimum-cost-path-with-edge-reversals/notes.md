## The task

Directed edges have weights. Each node has a switch, usable once: when you are at a node, you may turn one edge that points into it around and walk
it at twice its weight. Return the least cost from node 0 to node `n − 1`, or −1.

## Background

**Reversed edges are just extra edges.** Using the switch at `v` on edge `u → v` lets you go `v → u` for `2w`. A shortest path never visits a node
twice, so the "once per node" rule never gets in the way. Add every edge backwards with double weight and run Dijkstra.

## Approaches

### 1. A switch lets you walk an incoming edge backwards for twice its weight; a shortest path never visits a node twice, so just add every edge reversed with double weight and run Dijkstra

**Complexity.** O(E log V).

<!-- code: with_reversed_edges -->

## The general form

*Special moves that a shortest path uses at most once per node anyway: model them as extra edges.*

- 3650 Minimum Cost Path with Edge Reversals.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- No path even with reversals (−1).

## Related problems

- 1368.
