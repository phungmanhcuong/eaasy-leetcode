## The task

Count the connected groups of a graph in which every two nodes are joined by an edge.

## Background

**Count nodes and edges per group.** A group of `v` nodes has every possible edge exactly when it has `v(v − 1)/2` edges.
Adding up the degrees of its nodes counts each edge twice.

## Approaches

### 1. Find each connected group; it is complete when it has every possible edge: with v nodes, exactly v(v - 1) / 2 edges

**Complexity.** O(n + E).

<!-- code: count_per_component -->

## The general form

*Check a property of each connected group: walk the group, count nodes and edges.*

- 2685 Count the Number of Complete Components.
- 547 Number of Provinces.

## Edge cases

- Single nodes (complete).

## Related problems

- 547.
