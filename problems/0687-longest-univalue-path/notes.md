## The task

Return the length, in **edges**, of the longest path in a binary tree on which every node has the same value.
The path may or may not pass through the root.

## Background

A member of the **tree-diameter family** (543, 124, 1522): the best path has a highest node where it bends, and
consists of two downward "arms". One postorder traversal computes, for every node, the arm it can offer to its
parent, and updates a global best with the path that bends at this node.

```text
arm(node)  = longest downward path from node whose nodes all equal node.val      (in edges)

leftArm    = arm(left) + 1    if left exists and left.val == node.val,   else 0
rightArm   = arm(right) + 1   likewise

best       = max(best, leftArm + rightArm)        the path bending here
return       max(leftArm, rightArm)               a path through the parent can use only one arm
```

**Two different quantities.** *What is returned* (one arm, extendable upwards) is not *what is recorded* (both
arms joined). Confusing them is the classic error in this family; naming the returned quantity precisely
("longest arm going down from this node") prevents it.

**Recurse into both children unconditionally.** Even when a child's value differs (its arm contributes 0 to
this node), the best path may lie entirely inside that child's subtree: the recursion must still visit it. Only
the *use* of its result is conditional.

**Units.** The answer counts edges; an arm of a single node has length 0.

## Approaches

### 1. Postorder: return the longest equal-valued arm going down; join the two arms at each node

**Complexity.** O(n) time, O(h) stack.

<!-- code: postorder_arms -->

## The general form

See the table in [problem 543](../0543-diameter-of-binary-tree/README.md): return one arm, record two.

| Problem | An arm continues when | Recorded at each node |
|---|---|---|
| 543 Diameter of Binary Tree | always | left + right |
| 687 Longest Univalue Path | the child has the same value | leftArm + rightArm |
| 124 Binary Tree Maximum Path Sum | its sum is positive | value + both gains |
| 2246 Longest Path With Different Adjacent Characters | the child's letter differs (n-ary: two best arms) | best + second best |
| 1372 Longest ZigZag Path | the direction alternates | (two arms per node, by direction) |

## Edge cases

- An empty tree or a single node (0).
- The best path entirely inside one subtree.
- Equal values separated by a different value (they do not connect).
- A path that bends at an inner node.

## Related problems

- 543 Diameter of Binary Tree, 124 Binary Tree Maximum Path Sum, 2246, 250 Count Univalue Subtrees.
