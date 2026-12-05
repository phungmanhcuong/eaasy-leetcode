## The task

A path in a binary tree is a sequence of nodes where consecutive nodes are joined by an edge and no node appears
twice. It need not pass through the root and need not end at leaves, but it has at least one node. Return the
largest possible sum of the values on a path.

## Background

**Every path has a highest node.** Follow any path: it climbs from one end up to some node, then descends to the
other end (either part may be empty). Call that top node the **bend**. A path with its bend at node `v` is

```text
(best downward arm into the left subtree, or nothing)  +  v  +  (best downward arm into the right subtree, or nothing)
```

So if every node knows the best downward arm starting at each of its children, the best path bending at it is
O(1) to compute, and the answer is the maximum over all nodes.

**Two different quantities.** This is the sharpest example of the pattern from problems 104 and 110:

| | Meaning | Formula |
|---|---|---|
| **returned** to the parent | best path that starts at this node and goes down **one** side | `val + max(left, right, 0)` |
| **recorded** as a candidate answer | best path that bends here and may use **both** sides | `val + max(left, 0) + max(right, 0)` |

They must be different: a path handed to the parent has to remain a path when the parent is added on top, so it
cannot fork. Returning the two-armed value is the classic bug; it describes a "Y" shape, which is not a path.

**Negative arms are dropped.** An arm whose best sum is negative makes the path worse; taking `max(arm, 0)` means
"do not extend in that direction". The node itself can never be dropped (the path must not be empty), which is
why the result for a single negative node is that negative value, and why `best` starts at −∞, not 0.

## Approaches

### 1. Postorder: best downward arm per node, best bend tracked on the side

**Complexity.** Each node is processed once: O(n) time, O(h) stack.

<!-- code: postorder_gain -->

## The general form

*Best path in a tree: postorder, return the best single arm, record the best two arms joined.* (See the table in
problem 110.)

| Problem | Arm | Joined at the bend |
|---|---|---|
| 124 Maximum Path Sum | `val + max(l, r, 0)` | `val + max(l, 0) + max(r, 0)` |
| 543 Diameter of Binary Tree | `1 + max(l, r)` | `l + r` |
| 687 Longest Univalue Path | arm continues only through equal values | sum of the two arms |
| 1372 Longest ZigZag Path | two arms by direction | — |
| 2246 Longest Path With Different Adjacent Characters | best two among many children | sum of the top two |
| tree diameter with edge weights, 1245 | the same on general trees |  |

## Edge cases

- All values negative: the answer is the largest single value.
- The best path avoids the root.
- A path that is a single arm (no bend) or a single node.
- A negative node in the middle that is still worth crossing.

## Related problems

- 543 Diameter of Binary Tree, 687 Longest Univalue Path, 112 Path Sum, 110 Balanced Binary Tree.
