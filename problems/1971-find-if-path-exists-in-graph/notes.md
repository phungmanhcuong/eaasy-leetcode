## The task

Is there a path between `source` and `destination` in an undirected graph?

## Background

**Same connected group?** Union-find joins the two ends of every edge; then check whether the two nodes share a
group. (A BFS or DFS from `source` works just as well.)

## Approaches

### 1. Join the ends of every edge with union-find; a path exists when source and destination end up in the same group

**Complexity.** O((n + E) · α(n)).

<!-- code: union_find -->

## The general form

*"Are these two connected?": union-find or one BFS.*

- 1971 Find if Path Exists in Graph.
- 547 Number of Provinces.
- 323 Number of Connected Components in an Undirected Graph.

## Edge cases

- Source equals destination.

## Related problems

- 547.
