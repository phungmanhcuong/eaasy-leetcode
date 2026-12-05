## The task

The width of a level is the distance between its leftmost and rightmost nodes, **counting the empty positions
between them** as in a complete tree. Return the maximum width over all levels.

## Background

**Number the nodes as in a binary heap.** Give the root position 0 and the children of position `p` the
positions `2p` and `2p + 1`. Positions on one level are then exactly the slots of a complete tree, so

```text
width of a level = (position of its last node) − (position of its first node) + 1
```

No null placeholders have to be stored: missing nodes are accounted for by the arithmetic.

**BFS** carries the position with each node; the first and last entries of a level give its width.
**DFS** (left child first) records the position of the **first node met on each depth**, which is the leftmost
one, and compares every later node of that depth against it.

**Overflow: the real difficulty.** The tree may be 3000 levels deep, and positions double on every level:
`2^3000` fits no machine integer. The answer itself is guaranteed to fit in 32 bits, so only the *differences*
matter. **Renumber each level relative to its leftmost node** before computing the children:

```text
rel = pos − first_of_this_level        children: 2·rel and 2·rel + 1
```

Subtracting the same number from all positions of a level shifts all positions of the next level by the same
amount (twice it), so every width is unchanged, and positions never exceed twice the largest width. Python's
integers do not overflow, but the renumbering also keeps them small and fast.

## Approaches

### 1. Breadth-first search carrying each node's position within its level

**Complexity.** O(n) time, O(w) space.

**Choose it when** asked this question.

<!-- code: bfs_positions -->

### 2. Depth-first search remembering the first position seen on each depth

**Complexity.** O(n) time, O(h) space.

**Choose it when** recursion is preferred (the depth of 3000 needs a sufficient stack).

<!-- code: dfs_first_position -->

## The general form

*Heap indexing: identify a node of a binary tree by the path from the root written as a number.*

- 662 Maximum Width of Binary Tree (difference of indices on a level).
- 222 Count Complete Tree Nodes, 958 Check Completeness of a Binary Tree (indices must be 0 … n − 1 without
  gaps).
- 1104 Path In Zigzag Labelled Binary Tree (parent = index / 2).
- 655 Print Binary Tree (columns from the parent's column).
- 919 Complete Binary Tree Inserter (the parent of the next index).

## Edge cases

- A single node (width 1).
- A level whose only nodes are far apart (the gaps count).
- Deep one-sided trees (overflow without renumbering).
- A wide gap that closes again further down.

## Related problems

- 958 Check Completeness of a Binary Tree, 222 Count Complete Tree Nodes, 102, 655 Print Binary Tree.
