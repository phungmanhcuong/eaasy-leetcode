## The task

The *leaf value sequence* of a binary tree is the list of its leaf values from left to right. Decide whether
two trees have the same leaf value sequence.

## Background

**Any depth-first traversal that visits left before right meets the leaves in left-to-right order.** So:
traverse each tree, keep the values of the nodes without children, compare the two lists. O(n) time; the lists
cost O(number of leaves) memory.

**Comparing lazily.** The lists are not needed in full: the comparison can stop at the first difference, and
only one "current leaf" per tree must be known at a time. Two formulations:

- **Generators / iterators.** Write the traversal as a generator that yields leaves; compare the two streams
  element by element. `zip_longest` pads the shorter stream, so different lengths are detected.
- **Two explicit stacks.** Advance each DFS until its next leaf (`nextLeaf`), compare, repeat; at the end both
  stacks must be empty.

Memory drops to O(h₁ + h₂), and trees that differ early are rejected early. This "pull the next element from
each of two traversals" technique also solves 173 (BST iterator), 1305 (merge two BSTs), 653 (two-sum in a BST
with forward and backward iterators).

**Leaf test.** A leaf has **no** children: `left == null && right == null`. A node with one child is not a
leaf.

## Approaches

### 1. Collect the leaf values of each tree left to right and compare the lists

**Complexity.** O(n₁ + n₂) time, O(leaves) space.

**Choose it when** asked this question.

<!-- code: collect_leaves -->

### 2. Two explicit DFS stacks advanced one leaf at a time; stop at the first difference

**Complexity.** O(n₁ + n₂) time, O(h₁ + h₂) space.

**Choose it when** the trees are large or usually differ early.

<!-- code: lockstep_stacks -->

## The general form

*Compare or merge two trees through their traversal sequences, lazily:*

- 872 Leaf-Similar Trees (leaf sequences).
- 100 Same Tree, 101 Symmetric Tree (structure and values together).
- 1305 All Elements in Two Binary Search Trees (merge two inorder streams).
- 173 Binary Search Tree Iterator.
- 951 Flip Equivalent Binary Trees.

## Edge cases

- Trees of one node.
- Different shapes with the same leaves.
- One leaf sequence a prefix of the other.
- The same leaf values in a different order.

## Related problems

- 100 Same Tree, 1305, 173 Binary Search Tree Iterator, 257 Binary Tree Paths.
