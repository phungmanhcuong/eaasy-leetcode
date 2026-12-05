## The task

Replace the value of every node of a binary search tree by the **sum of all values greater than or equal to
it** in the original tree.

## Background

**Inorder of a BST is sorted.** Left-node-right visits the keys in ascending order; **right-node-left**
visits them in **descending** order. Walking in descending order with a running total, each node's new value
is the total after adding its own key:

```text
visit(node):  visit(right);  total += node.val;  node.val = total;  visit(left)
```

Every key larger than the node's has been added before the node is reached.

**Iterative form.** The standard inorder loop with `left` and `right` exchanged: push the right spine, pop,
process, go left.

**Constant extra space.** A Morris traversal (threading through predecessors / successors) does the same in
O(1) memory.

**The same problem:** 538 (convert BST to greater tree). Other "sorted order from a BST" uses: 230 (k-th
smallest), 530 (minimum difference of neighbours), 173 (iterator), 501 (mode).

## Approaches

### 1. Visit the nodes from the largest to the smallest (right, node, left) keeping a running sum

**Complexity.** O(n) time, O(h) space.

<!-- code: reverse_inorder -->

## The general form

*Use the sorted order of a BST by an inorder traversal with state carried between consecutive nodes:*

- 1038 / 538 Greater Sum Tree (suffix sums, descending order).
- 230 Kth Smallest Element in a BST.
- 530 Minimum Absolute Difference in BST, 783.
- 98 Validate Binary Search Tree (previous value must be smaller).
- 99 Recover Binary Search Tree.

## Edge cases

- A single node (unchanged).
- Chains to either side.
- The largest node keeps its value.

## Related problems

- 538, 230, 530, 94 Binary Tree Inorder Traversal.
