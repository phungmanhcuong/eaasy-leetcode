## The task

Lay a binary tree out in a grid of strings: `height + 1` rows and `2^(height+1) − 1` columns (height counted in
edges). The root goes in the middle of the first row; a node at row `r`, column `c` has its left child at
`(r + 1, c − 2^(height−r−1))` and its right child at `(r + 1, c + 2^(height−r−1))`. Empty cells hold `""`.

## Background

**Two passes: measure, then place.** The size of the grid depends on the height, so the height is computed
first. Then every node is written to its cell, and the children's cells follow from the parent's.

**Where the formula comes from.** The grid is the layout of a **complete** tree of that height, with room kept
for missing nodes. Each node owns a range of columns and sits in its middle; the left child owns the left half
of the range, the right child the right half:

```text
height 2:  7 columns        root at column 3, owning 0..6
                            children at 3 ∓ 2  (owning 0..2 and 4..6)
                            grandchildren at ∓ 1
```

The distance to the children halves on every level: `2^(height − r − 1)`. An equivalent formulation passes the
range `[lo, hi]` down and places each node at `(lo + hi) / 2`, recursing into `[lo, mid − 1]` and
`[mid + 1, hi]`: binary search's midpoint, used as a layout rule.

**Width.** `2^(h+1) − 1` columns is the number of nodes of a complete tree of height `h`: also the inorder
positions of that complete tree. In fact *the column of a node is its inorder index in the complete tree*.

**Cost.** The grid has `(h + 1)·(2^(h+1) − 1)` cells, which dominates everything else; the height is at most
10 here.

## Approaches

### 1. Compute the height, then place each node recursively at the middle of its column range

**Complexity.** O(h·2ʰ) for the grid, O(n) for the traversal.

**Choose it when** asked this question.

<!-- code: dfs_place -->

### 2. The same layout with a queue of (node, row, column)

**Complexity.** The same.

**Choose it when** recursion is to be avoided.

<!-- code: bfs_place -->

## The general form

*Assign coordinates to tree nodes from the parent's coordinates:*

- 655 Print Binary Tree (row = depth, column by halving offsets).
- 662 Maximum Width of Binary Tree (heap index 2i, 2i + 1).
- 987 / 314 Vertical Order Traversal (column ±1).
- 1104 Path In Zigzag Labelled Binary Tree (index arithmetic on a complete tree).
- 108 Convert Sorted Array to BST (the midpoint rule, building instead of placing).

## Edge cases

- A single node (a 1 × 1 grid).
- A chain (the grid is mostly empty).
- Negative and multi-digit values (stored as strings).

## Related problems

- 662 Maximum Width of Binary Tree, 102 Binary Tree Level Order Traversal, 104, 987.
