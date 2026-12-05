## The task

You get several small binary search trees (each has at most 3 nodes, and all roots have different values). One
operation takes a tree whose root value equals a **leaf** value of another tree, and puts it in place of that leaf.
After `n − 1` operations a single tree must remain, and it must be a valid BST. Return its root, or null.

## Background

**Which tree is the top?** Every other tree gets attached at some leaf with the same value. So the final root is
the one tree whose root value is **not** any leaf value. If there is not exactly one such tree, it is impossible.

**Glue from the top down.** Walk down from the root. At each leaf, if a tree with that root value exists, put its
children here (and remove the tree from the pool). At the same time check the BST rule with bounds (`low < value
< high`, as in [problem 98](../0098-validate-binary-search-tree/README.md)).

**At the end every tree must have been used**; a leftover tree means some trees formed a separate loop.

**How it is tested here.** The tests pass the trees as level-order lists and compare the merged tree in level order.

## Approaches

### 1. The final root is the only root value that is not a leaf value of another tree; walk down from it, replacing each leaf by the tree whose root has that value, checking BST bounds; every tree must be used once

**Complexity.** O(total number of nodes).

<!-- code: glue_from_the_root -->

## The general form

*Assemble pieces into one tree: find the unique top, then attach pieces while checking the rules.*

- 1932 Merge BSTs to Create Single BST.
- 98 Validate Binary Search Tree.

## Edge cases

- Two possible tops (null).
- A merged tree that breaks the BST rule.
- A single tree.

## Related problems

- 98.
