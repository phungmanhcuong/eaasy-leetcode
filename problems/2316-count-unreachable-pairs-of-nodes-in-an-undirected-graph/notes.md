## The task

An undirected graph has `n` nodes. Count the pairs of nodes that cannot reach each other.

## Background

**Unreachable means in different groups.** Find the connected groups and their sizes (union-find or BFS).

**Counting pairs across groups.** Go through the groups; each node of a new group pairs with every node of the groups
already counted. This avoids double counting. The answer can pass 32 bits.

## Approaches

### 1. Find the size of each connected group (union-find); a node can't reach anyone outside its own group, so add up size * (nodes in groups already counted) as you go

**Complexity.** O(n + E · α(n)).

<!-- code: component_sizes -->

## The general form

*Pairs in different groups: group sizes, then a running total.*

- 2316 Count Unreachable Pairs of Nodes in an Undirected Graph.
- 547 Number of Provinces.

## Edge cases

- No edges: every pair counts.
- One big group (0).

## Related problems

- 547.
