## The task

Return the number of nodes on the shortest path from the root of a binary tree down to the nearest **leaf** (a
node with no children). An empty tree has depth 0.

## Background

**Not the mirror image of maximum depth.** Problem 104 was `1 + max(left, right)`. Writing `1 + min(left, right)`
here is wrong:

```text
    1
   /             min(depth(left), depth(right)) = min(1, 0) = 0  ->  answer 1 ?
  2              But node 1 is not a leaf. The nearest leaf is 2: the answer is 2.
```

A missing child has depth 0, and `min` picks it up, although no path ends there. The path must end at a **leaf**.
The fix is a case distinction: if one child is missing, the answer comes from the other side; only with two
children is the minimum taken. `max` never had this problem because the larger value never comes from a missing
child.

Whenever a recursion over "children" produces a value for a missing child, check that this value is neutral for
the operation used. 0 is neutral for `max` of depths, not for `min`.

**Breadth-first is the natural tool for "nearest".** BFS visits nodes in order of depth (problem 102), so the
first leaf it meets is a nearest one, and the search can stop there. Depth-first must look at the whole tree,
because a shallower leaf may still be waiting in an unvisited branch. This is the general fact behind
shortest-path search in unweighted graphs: **BFS finds the closest target first.**

## Approaches

### 1. Breadth-first: stop at the first leaf

**Complexity.** Worst case O(n); if a leaf is near the root, only the levels above it are visited, however large
the rest of the tree is. Space O(w).

**Choose it when** asked this question, in particular for wide or lopsided trees.

<!-- code: bfs_first_leaf -->

### 2. Recursion, with care for one-child nodes

**Complexity.** Every node is visited: O(n) time, O(h) stack.

**Choose it when** you want the recursive form; the three cases (no left, no right, both) are the whole content.

<!-- code: recursive -->

## The general form

*Distance to the nearest node with a property:* breadth-first search, stopping at the first hit.

- 111 Minimum Depth: nearest leaf from the root.
- 742 Closest Leaf in a Binary Tree: nearest leaf from any node (the tree becomes a graph with parent links).
- 1091 Shortest Path in Binary Matrix, 127 Word Ladder, 752 Open the Lock: BFS levels are path lengths.
- 994 Rotting Oranges, 542 01 Matrix: BFS from many sources at once.

## Edge cases

- Empty tree: 0.
- A root with a single child (the root is not a leaf).
- A chain: the minimum depth equals the number of nodes.

## Related problems

- 104 Maximum Depth of Binary Tree, 102 Binary Tree Level Order Traversal, 112 Path Sum.
