## The task

Return the number of nodes on the longest path from the root of a binary tree down to a leaf. An empty tree has
depth 0.

## Background

**A tree is defined recursively, so its properties are too.** A tree is either empty, or a node with two smaller
trees. Almost every tree question has the shape:

```text
answer(empty) = base value
answer(node)  = combine(node, answer(left), answer(right))
```

For depth: `base = 0`, `combine = 1 + max(left, right)`. This is **bottom-up** (postorder) information: a node can
compute its value only after its children have theirs. The other direction, **top-down**, passes information from
the root to the leaves as a parameter (here: "my depth is my parent's depth + 1") and takes the maximum seen.

**Depth-first or breadth-first.** Depth-first uses memory proportional to the height `h`; breadth-first uses memory
proportional to the widest level `w`. A balanced tree has small `h` (log n) and large `w` (n/2); a chain has the
opposite. For a question about levels, breadth-first gives the answer directly: the depth is the number of levels.

## Approaches

### 1. Recursion: 1 + deeper side

The formula above, in one line.

**Complexity.** Time O(n): each node is visited once. Space O(h) for the call stack.

**Choose it when** the height is modest. This is the standard answer.

<!-- code: recursive -->

### 2. Breadth-first, count the levels

Process the tree level by level. The inner loop handles exactly the nodes that were in the queue when the level
started, so each pass of the outer loop is one level.

**Complexity.** Time O(n), space O(w).

**Choose it when** the tree may be very deep (no recursion), or when the question is about levels anyway (level
averages, right-side view, **minimum** depth, where it can stop at the first leaf).

<!-- code: bfs_levels -->

### 3. Depth-first with an explicit stack

The top-down direction: carry each node's depth with it on the stack and keep the largest depth seen.

**Complexity.** Time O(n), space O(h).

**Choose it when** recursion depth is a risk and top-down information is what the problem needs (path sums, paths
to leaves).

<!-- code: dfs_stack -->

## The general form

*Compute one value per subtree from the values of its children:*

| Problem | base | combine |
|---|---|---|
| 104 Maximum Depth | 0 | `1 + max(l, r)` |
| 222 Count Nodes | 0 | `1 + l + r` |
| 110 Balanced Tree | 0 | height, plus a "not balanced" flag when `abs(l - r) > 1` |
| 543 Diameter | 0 | height; update a global best with `l + r` |
| 124 Maximum Path Sum | 0 | `val + max(l, r, 0)`; update a global best with `val + l + r` |

The last three show the frequent twist: the value *returned* to the parent (a height) differs from the value
*collected* as the answer (a diameter). Recognising that split solves most "hard" tree problems.

## Edge cases

- Empty tree (depth 0).
- A single node (depth 1).
- A chain: the height equals the number of nodes.

## Related problems

- 111 Minimum Depth (take care with nodes that have one child), 110 Balanced Binary Tree, 543 Diameter of Binary
  Tree, 102 Level Order Traversal, 559 Maximum Depth of N-ary Tree.
