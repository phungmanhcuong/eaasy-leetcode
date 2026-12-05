## The task

The *tilt* of a node is the absolute difference between the sum of its left subtree and the sum of its right
subtree (an empty subtree has sum 0). Return the sum of the tilts of all nodes.

## Background

The plainest instance of the postorder pattern described in problems 508 and 543:

```text
what the parent needs (returned):        the sum of the subtree
what the problem asks (accumulated):     |left sum − right sum| at every node
```

A single traversal computes every subtree sum exactly once, because each call receives its children's sums as
return values and passes its own up. Computing the two sums separately at every node would cost O(n·h).

The function's **return value** and the **quantity being collected** are different things; keeping them apart
(one returned, one in a variable outside the recursion) is the habit this problem teaches. Problems where the
distinction matters more: 543 (returns a height, collects a diameter), 124 (returns the best downward path,
collects the best bent path), 979 (returns the coin balance, collects the moves).

## Approaches

### 1. Postorder returning subtree sums; add |left - right| at every node

**Complexity.** O(n) time, O(h) recursion stack.

<!-- code: postorder_sum -->

## The general form

See the table in [problem 508](../0508-most-frequent-subtree-sum/README.md).

## Edge cases

- The empty tree and a single node (0).
- A node with one child (its tilt is the absolute sum of that child's subtree).
- Negative values (sums can cancel).

## Related problems

- 508 Most Frequent Subtree Sum, 543 Diameter of Binary Tree, 979 Distribute Coins in Binary Tree, 1339.
