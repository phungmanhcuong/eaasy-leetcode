## The task

A *maximum tree* is built from an array of distinct values (problem 654): the root is the maximum, the left
subtree is built from the part before it, the right subtree from the part after it. Given such a tree for an
array `a`, return the maximum tree of `a` with `val` **appended at the end**.

## Background

**Appending only affects the right spine.** The new element is the **last** in the array. In the recursive
construction it always falls into the *right* part of every split, until a split whose maximum is the new
element itself:

- if `val` is larger than the root, it becomes the new root and the whole old tree (everything before it) is
  its **left** subtree;
- otherwise it belongs to the root's right subtree: repeat there.

So: walk down the **right spine** while the nodes are larger than `val`; put the new node at the first place
where the spine node is smaller (or the spine ends); the displaced subtree (all of it earlier in the array
and smaller) becomes the new node's **left** child.

```text
cur = root;  while cur.right and cur.right.val > val: cur = cur.right
node.left = cur.right;  cur.right = node
```

**This is exactly one step of the stack algorithm for building a Cartesian tree.** The right spine is the
monotonic (decreasing) stack: pushing a new element pops the smaller ones (they become its left subtree) and
attaches it to the last larger one. Building the whole tree this way takes O(n) (654's optimal solution).

**Cost.** O(height) for one insertion; no rebuild of the array is needed.

## Approaches

### 1. Walk down the right spine to the first node smaller than val; the new node takes its place with that subtree as left child

**Complexity.** O(h) time, O(1) space.

<!-- code: walk_right_spine -->

## The general form

*Cartesian (max) trees and the monotonic stack along the right spine:*

- 998 Maximum Binary Tree II (append one element).
- 654 Maximum Binary Tree (build: the stack algorithm).
- 1008 Construct Binary Search Tree from Preorder Traversal (stack of ancestors).
- 84 Largest Rectangle in Histogram, 739 Daily Temperatures (the same stack, without the tree).
- 701 Insert into a Binary Search Tree (insertion by walking one path).

## Edge cases

- `val` larger than every value (new root).
- `val` smaller than every value on the spine (new right leaf).
- Insertion in the middle of the spine (the lower part becomes a left subtree).
- A single-node tree.

## Related problems

- 654 Maximum Binary Tree, 701 Insert into a Binary Search Tree, 1008.
