## The task

Decide whether two binary trees are the same: identical shape and equal values at corresponding nodes.

## Background

**Recursion on two trees at once.** Problem 104 recursed on one tree. Here the recursion walks **two** trees in
step, with a *pair* of nodes as its argument. Structural equality has a three-line definition:

```text
same(null, null) = true
same(null, x) = same(x, null) = false
same(a, b) = a.val == b.val  and  same(a.left, b.left)  and  same(a.right, b.right)
```

The base cases carry the "same shape" half of the question: a missing node must face a missing node. Getting the
null cases first and complete is the discipline that every tree recursion needs.

**Short-circuiting.** `and` stops at the first false part, so the walk ends at the first difference instead of
visiting both trees fully.

**Paired traversal is a pattern of its own.** The same skeleton with a different pairing or combine step gives:

| Pairing | Problem |
|---|---|
| `(a.left, b.left)`, `(a.right, b.right)` | 100 Same Tree |
| `(a.left, b.right)`, `(a.right, b.left)` | 101 Symmetric Tree (a tree against its mirror) |
| either of the two pairings | 951 Flip Equivalent Binary Trees |
| same pairing, combine by adding values | 617 Merge Two Binary Trees |
| `same(a, b)` tried at every node of a larger tree | 572 Subtree of Another Tree |

## Approaches

### 1. Recursion on both trees together

**Complexity.** Stops at the first difference; at most the smaller tree is visited: O(min(m, n)) time, O(h)
stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Loop with a stack of node pairs

The recursion's argument, a pair of nodes, is put on an explicit stack. (A queue works equally well and compares
level by level.)

**Complexity.** The same.

**Choose it when** the trees may be very deep.

<!-- code: iterative -->

## The general form

*Compare or combine two trees node by node:* recurse on pairs; decide the null cases first. For comparing
without walking both trees each time (many comparisons, or subtree search in large trees), serialise or hash
subtrees: 652 Find Duplicate Subtrees, 572 with hashing.

## Edge cases

- Both trees empty; exactly one empty.
- Same values in a different shape (`[1, 2]` and `[1, null, 2]`).
- Same shape with one different value deep in the tree.

## Related problems

- 101 Symmetric Tree, 572 Subtree of Another Tree, 617 Merge Two Binary Trees, 951 Flip Equivalent Binary Trees.
