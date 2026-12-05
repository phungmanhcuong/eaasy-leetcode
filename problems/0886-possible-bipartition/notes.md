## The task

Split `n` people into **two groups** so that no two people who dislike each other are in the same group.
Decide whether this is possible.

## Background

**This is bipartiteness** ([problem 785](../0785-is-graph-bipartite/README.md)) stated in words: people are
nodes, a dislike is an edge, and the two groups are the two colours. A valid split exists iff the graph has no
cycle of odd length.

**Two-colouring by traversal.** Build adjacency lists from the dislike pairs. For each person not yet
assigned, start a BFS/DFS: the start gets group 1; everyone disliked by a member of one group is forced into
the other. A conflict (an edge whose two ends carry the same colour) means it is impossible. Every connected
component must be started separately; people without dislikes are free.

**Union-find with "opposite" nodes.** Create two nodes per person: `x` for "x is in group A" and `x + n` for
"x is in group B". A dislike `(a, b)` says the two statements "a in A" and "b in B" are equivalent, and
likewise "b in A" and "a in B": union those pairs. If `a` and `b` ever end up in the same set, they are forced
into the same group: contradiction.

This doubling trick turns "must be different" constraints into "must be equal" constraints, which union-find
can handle; it processes edges online and is the gateway to the *weighted* (parity) union-find and to 2-SAT
style reasoning.

**Which to use.** A static graph: traversal, linear and simple. Edges arriving over time, or mixed
"same group / different group" constraints (990, 1061, 399): union-find.

## Approaches

### 1. Colour every component with two alternating colours; a dislike edge inside one colour is a contradiction

**Complexity.** O(n + e) time and space.

**Choose it when** asked this question.

<!-- code: bfs_two_colouring -->

### 2. Union-find over 2n nodes: person a is merged with the 'opposite' of b and vice versa

**Complexity.** O((n + e)·α(n)) time, O(n) space.

**Choose it when** constraints arrive incrementally.

<!-- code: union_find_enemy_nodes -->

## The general form

See [problem 785](../0785-is-graph-bipartite/README.md).

- 886 Possible Bipartition, 785 Is Graph Bipartite?
- 990 Satisfiability of Equality Equations (equal / not equal).
- 2493 Divide Nodes Into the Maximum Number of Groups.
- 1042 Flower Planting With No Adjacent (more colours, bounded degree).
- 207 Course Schedule (cycle detection in directed graphs).

## Edge cases

- People with no dislikes at all.
- Several components; the conflict in a later one.
- Odd cycles (impossible) and even cycles (possible).
- People are numbered from 1.

## Related problems

- 785 Is Graph Bipartite?, 990, 2493, 547 Number of Provinces.
