## The task

Return the root of the **smallest subtree that contains all the deepest nodes** of a binary tree (the nodes at
maximum depth). The answer is their lowest common ancestor.

## Background

**One postorder pass with a pair as the return value.** For each subtree compute

```text
height   = longest downward path (in nodes)
node     = the smallest subtree containing all of THIS subtree's deepest nodes
```

Combining the children's results at a node:

| Heights of the two sides | Result |
|---|---|
| equal | deepest nodes exist on **both** sides (or there are no children): the current node is the answer |
| left deeper | every deepest node is on the left: pass the left answer up |
| right deeper | pass the right answer up |

The height returned is `max + 1`. The root's pair holds the final answer. O(n), a single traversal.

**Returning several facts from a recursive call** (a tuple, or a small object) is the general technique for
tree DP: decide what the parent needs to know: here both "how deep" and "which node". Other examples: 110
(height and balanced), 1373 (min, max, sum, is-BST), 337 (rob / not rob), 968 (camera states).

**The two-pass alternative.** First compute every node's depth and the maximum; then find the lowest common
ancestor of all nodes at that depth with the standard LCA recursion (236), treating "is a deepest node" as "is
a target": a node whose both subtrees contain targets is the answer; otherwise pass the non-null side up.

**Same problem:** 1123 Lowest Common Ancestor of Deepest Leaves.

## Approaches

### 1. Postorder returning (height, answer for this subtree): equal heights make the node itself the answer

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: postorder_depth_and_node -->

### 2. Find the maximum depth, then the lowest node whose subtree contains every deepest node

**Complexity.** O(n) time, O(n) space for the depth map.

**Choose it when** reusing the LCA template.

<!-- code: depths_then_lca -->

## The general form

*Tree DP returning more than one value per subtree:*

- 865 / 1123 Smallest Subtree with all the Deepest Nodes (height + node).
- 236 Lowest Common Ancestor of a Binary Tree (found-node propagation).
- 110 Balanced Binary Tree (height + flag), 543 Diameter (height + global best).
- 1373 Maximum Sum BST in Binary Tree (min, max, sum, valid).
- 968 Binary Tree Cameras (three states).

## Edge cases

- A single deepest node (it is the answer itself).
- Deepest nodes on both sides of the root (the whole tree).
- A chain.
- A single node.

## Related problems

- 1123 Lowest Common Ancestor of Deepest Leaves, 236, 104 Maximum Depth of Binary Tree, 543.
