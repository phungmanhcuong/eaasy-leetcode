## The task

Decide whether a binary tree is a valid binary search tree: for every node, all values in its left subtree are
strictly smaller and all values in its right subtree are strictly larger.

## Background

**The definition is about subtrees, not about children.** The tempting test, "left child < node < right child at
every node", is wrong:

```text
        5
       / \
      4   6          every parent/child pair is in order,
         / \         but 3 sits in the RIGHT subtree of 5
        3   7
```

A constraint set by an ancestor applies to *everything* below it. Two correct ways to capture that:

**1. Carry the constraints down (top-down).** Each node must lie in an open interval `(low, high)` inherited from
its ancestors. Going left tightens the upper bound to the node's value; going right tightens the lower bound.
This is top-down information passed as parameters, the counterpart of the bottom-up returns of problem 104.

**2. Use the characteristic property.** A binary tree is a search tree **exactly when its inorder traversal is
strictly increasing** (problem 94). So walk inorder and compare each value with the previous one. One global
"previous" replaces all interval bookkeeping.

**Two details.**

- *Strictness.* Equal values are not allowed on either side, so the comparisons are `<=` / `>=` for rejection.
- *The initial bounds.* Node values cover the whole 32-bit range, so `Integer.MIN_VALUE` and `MAX_VALUE` cannot
  serve as "no bound": a node holding one of them would be rejected. Use 64-bit bounds, or `null`/infinity.

## Approaches

### 1. Pass the allowed value range down the tree

**Complexity.** Each node once: O(n) time, O(h) stack.

**Choose it when** asked this question; it states the invariant directly.

<!-- code: bounds -->

### 2. Inorder walk must be strictly increasing

The loop version of inorder (problem 94, approach 2) with a comparison at each visit; it stops at the first
violation.

**Complexity.** O(n) time, O(h) space.

**Choose it when** you want no recursion, or you are already walking inorder for another reason (230 k-th
smallest, 99 recover a search tree, 530 minimum difference).

<!-- code: inorder -->

## The general form

*Check or exploit the search-tree order:*

- **Range propagation:** 98 Validate BST, 1008 Construct BST from Preorder (bounds decide where a value goes),
  938 Range Sum of BST (bounds prune the walk), 669 Trim a BST.
- **Inorder with "previous":** 230 Kth Smallest, 530 / 783 Minimum Difference, 501 Find Mode, 99 Recover BST,
  538 Convert BST to Greater Tree (reverse inorder with a running sum).
- **Bottom-up summary** (min, max, is-BST per subtree): 333 Largest BST Subtree, 1373 Maximum Sum BST.

## Edge cases

- A deep descendant that violates an ancestor's bound while all parent/child pairs look fine.
- Equal values.
- Nodes holding the smallest or largest 32-bit value.
- A single node.

## Related problems

- 94 Binary Tree Inorder Traversal, 99 Recover Binary Search Tree, 230 Kth Smallest Element in a BST,
  333 Largest BST Subtree.
