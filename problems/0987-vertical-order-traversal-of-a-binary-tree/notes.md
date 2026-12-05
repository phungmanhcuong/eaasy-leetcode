## The task

Place the root of a binary tree at `(row 0, column 0)`; a left child is at `(row + 1, column − 1)`, a right
child at `(row + 1, column + 1)`. Report the nodes column by column from left to right; within a column from
top to bottom; **nodes in the same row and column in increasing value**.

## Background

**Turn the tree into records, then sort.** Any traversal can assign coordinates. Collect
`(column, row, value)` for every node and sort the triples: this is exactly the required order, including the
tie-break by value.

```text
sort by column → row → value;   then cut the sorted list into groups of equal column
```

**Why the tie-break needs care.** Two different nodes can share a cell (e.g. the right child of the left
child and the left child of the right child). Problem 314 (vertical order traversal, the simpler variant)
keeps such nodes in left-to-right BFS order; this problem demands sorting by **value**. A plain BFS with a
column map gets 314 right and 987 wrong.

**Alternative without a global sort.** BFS level by level: within one level, gather `(column, value)` pairs,
sort only those, and append to the column lists; rows are produced in order automatically. Same O(n log n)
bound, smaller sorts.

**Coordinates on a tree** are also the tool for 662 (maximum width: heap indices), 199 (right side view:
last node per row), 1104, 2096.

## Approaches

### 1. Give every node (column, row), sort the triples (column, row, value) and group by column

**Complexity.** O(n log n) time, O(n) space.

<!-- code: collect_and_sort -->

## The general form

*Order tree nodes by derived coordinates: annotate during a traversal, then sort / bucket.*

- 987 Vertical Order Traversal of a Binary Tree (column, row, value).
- 314 Binary Tree Vertical Order Traversal (column, then BFS order).
- 102 / 107 / 103 Level order traversals (row).
- 199 Binary Tree Right Side View, 662 Maximum Width of Binary Tree.
- 498 Diagonal Traverse (the matrix analogue: group by `r + c`).

## Edge cases

- Two nodes in the same cell (smaller value first).
- Same column, different rows (the upper node first, whatever the values).
- Chains to one side (one node per column).
- A single node.

## Related problems

- 314, 102 Binary Tree Level Order Traversal, 199.
