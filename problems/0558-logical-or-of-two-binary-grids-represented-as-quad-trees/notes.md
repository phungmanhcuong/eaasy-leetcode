## The task

Two quad trees (problem 427) represent two `n × n` binary grids. Return the quad tree of their cell-by-cell
**logical OR**.

## Background

**Recurse on both trees at once.** Both trees describe the same square at their roots, and corresponding
children describe the same quadrants. So the OR can be computed structurally, without expanding either tree
into a grid:

```text
one of the two nodes is a leaf:
    leaf value 1  →  the square is all ones whatever the other holds: return a 1-leaf
    leaf value 0  →  OR with zeros changes nothing: return the other subtree as it is
both are inner nodes:
    combine the four pairs of corresponding children recursively
```

The leaf rules are what make quad trees efficient: a whole subtree is resolved in O(1) when the other side is
uniform (`1 OR x = 1`, `0 OR x = x`). Short-circuiting on uniform regions is the same pruning that powers
segment-tree queries.

**Do not forget to merge.** After combining the children, the four results may all be leaves with the same
value, even though neither input was uniform there (complementary patterns: `[0,0,0,1] OR [1,1,1,0]`). A valid
quad tree must then be a single leaf, and the merge may cascade upwards level by level. It is the same
"merge four equal leaves" step as in problem 427's bottom-up construction.

**Simultaneous recursion on two trees** is the pattern of problems 100 (same tree), 617 (merge two binary
trees) and 101 (mirror).

**Sharing.** Returning the other subtree for a 0-leaf shares nodes with the input; that is acceptable here and
avoids copying. Copy if the inputs may be modified later.

## Approaches

### 1. Recurse on both trees together; a leaf decides at once; merge four equal leaves

**Complexity.** Proportional to the number of node pairs visited: at most the size of the smaller tree where
the trees overlap, O(total nodes) in the worst case.

<!-- code: recursive_or -->

## The general form

*Combine two trees with the same shape by recursing on corresponding nodes:*

- 558 Logical OR of Two Binary Grids Represented as Quad-Trees.
- 617 Merge Two Binary Trees (add values where both exist, reuse the other subtree where one is missing).
- 100 Same Tree, 101 Symmetric Tree, 951 Flip Equivalent Binary Trees (comparisons).
- 427 Construct Quad Tree (the merge step).
- lazy propagation in segment trees (a uniform node answers for its whole range).

## Edge cases

- One input a single leaf (1 absorbs, 0 returns the other tree).
- Complementary patterns that merge into one leaf, possibly over several levels.
- Trees of different depths.

## Related problems

- 427 Construct Quad Tree, 617 Merge Two Binary Trees, 100 Same Tree, 307 Range Sum Query - Mutable.
