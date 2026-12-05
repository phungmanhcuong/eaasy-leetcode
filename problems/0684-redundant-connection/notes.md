## The task

An undirected graph started as a tree on `n` nodes and received **one extra edge**. Return an edge whose
removal leaves a tree; if several qualify, the one that appears **last** in the input.

## Background

**A tree plus one edge has exactly one cycle**, and removing any edge of that cycle restores a tree. The edge
of the cycle that occurs last in the input is the one that **closes** the cycle when the edges are added in
order: at that moment its two endpoints are already connected.

**Union-find (disjoint set union).** The structure maintains the connected components of a growing graph:

- `find(x)` returns the representative of `x`'s component;
- `union(a, b)` merges two components.

Add the edges one by one. If `find(u) == find(v)`, the edge joins two nodes of the same component: it closes a
cycle, and it is the answer. Otherwise merge.

With **path compression** (here the lighter "path halving") and optionally union by size, a sequence of
operations costs O(α(n)) each: effectively constant.

**Without union-find:** before adding each edge, run a DFS/BFS from `u` over the edges added so far to see
whether `v` is reachable: O(n) per edge, O(n²) in total; fine for n ≤ 1000 and the direct translation of
"already connected".

**Another route:** find the cycle itself (repeatedly strip leaves: the nodes left with degree ≥ 2 form the
cycle), then return the last input edge with both endpoints on it.

**When to think of union-find.** Edges arrive one at a time and the question is about connectivity (same
component? number of components? first moment something becomes connected?). For static graphs a traversal
does the same job.

## Approaches

### 1. Union-find: the first edge whose endpoints are already connected closes the cycle

**Complexity.** O(n·α(n)) time, O(n) space.

**Choose it when** asked this question.

<!-- code: union_find -->

### 2. Before adding each edge, search whether its endpoints are already connected

**Complexity.** O(n²) time.

**Choose it when** union-find is not at hand.

<!-- code: dfs_before_adding -->

## The general form

*Incremental connectivity with union-find:*

| Problem | Question |
|---|---|
| 684 Redundant Connection | the edge that closes the cycle |
| 685 Redundant Connection II | the same for a rooted (directed) tree |
| 547 Number of Provinces, 323 | number of components |
| 261 Graph Valid Tree | n − 1 edges and no cycle |
| 1319 Number of Operations to Make Network Connected | spare edges vs components |
| 1584 Min Cost to Connect All Points | Kruskal: skip edges inside a component |
| 721 Accounts Merge | components of accounts sharing an e-mail |

## Edge cases

- The cycle is closed by an edge that is not the last in the input (later edges are tree edges).
- A cycle through all nodes.
- Two separate pieces that are joined before the cycle closes.

## Related problems

- 685 Redundant Connection II, 261 Graph Valid Tree, 547 Number of Provinces, 1584.
