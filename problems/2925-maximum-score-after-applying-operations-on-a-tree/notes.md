## The task

A tree is rooted at 0, and every node has a positive value. You may take any node's value (it becomes 0). In the end, every path
from the root to a leaf must still have at least one non-zero node. Return the most you can take.

## Background

**Think about what you leave behind.** Taking the most is the same as leaving the least. So find the cheapest set of nodes to
keep, such that every root-to-leaf path keeps at least one.

**For each node, two options:**

- keep this node itself: that covers every path through it, costing its value;
- or keep it at 0 and let each child's subtree be covered on its own: the sum of the children's costs.

A leaf has no children, so it must keep itself. Work from the leaves up. The answer is the total of all values minus the root's
cost.

## Approaches

### 1. Take everything except a cheapest set of nodes that leaves at least one node on every root-to-leaf path; for a node, that cost is its own value, or the total cost of its children's subtrees (a leaf must keep itself)

**Complexity.** O(n).

<!-- code: keep_cheapest -->

## The general form

*"Every root-to-leaf path must keep something": tree DP, keep this node or cover all children.*

- 2925 Maximum Score After Applying Operations on a Tree.
- 968 Binary Tree Cameras.

## Edge cases

- Two nodes (keep the cheaper one).

## Related problems

- 968.
