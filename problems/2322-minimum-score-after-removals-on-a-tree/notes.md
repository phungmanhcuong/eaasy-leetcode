## The task

A tree has a value on each node. Remove two different edges; that leaves three parts. Each part's score is the XOR of its
values; the overall score is (largest part score) − (smallest part score). Return the smallest possible overall score.

## Background

**Root the tree at node 0.** Then every edge is "the edge above some node `u`", and removing it cuts off `u`'s subtree.

**Subtree XORs.** Compute the XOR of every subtree once (children before parents). The XOR of everything is `total`.

**Two cuts, three cases.** Cut the edges above `u` and above `v`:

- `v` inside `u`'s subtree: parts are `xor[v]`, `xor[u] ^ xor[v]`, `total ^ xor[u]`;
- `u` inside `v`'s subtree: the same with `u` and `v` swapped;
- separate subtrees: `xor[u]`, `xor[v]`, `total ^ xor[u] ^ xor[v]`.

XOR undoes itself, which makes "a part minus a sub-part" just an XOR.

**Who is inside whom?** Entry and exit times from one DFS: `v` is in `u`'s subtree when `u`'s time range contains `v`'s.

With at most 1,000 nodes, trying all pairs (about 500,000) is fast.

## Approaches

### 1. Root the tree; compute each subtree's XOR and entry/exit times (to tell ancestors apart); removing the edges above nodes u and v gives three parts whose XORs depend on whether one is inside the other; try every pair

**Complexity.** O(n²).

<!-- code: pairs_of_cuts -->

## The general form

*Cutting a tree: "the edge above u" removes u's subtree; subtree totals and entry/exit times handle every pair of cuts.*

- 2322 Minimum Score After Removals on a Tree.
- 2049 Count Nodes With the Highest Score.

## Edge cases

- One cut inside the other's subtree.

## Related problems

- 2049.
