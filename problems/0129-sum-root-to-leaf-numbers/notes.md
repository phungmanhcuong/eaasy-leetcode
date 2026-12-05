## The task

Every node of a binary tree holds a digit 0–9. Each root-to-leaf path spells a number (root digit first). Return
the sum of all these numbers.

## Background

A direct application of the **root-to-leaf pattern** of
[problem 112](../0112-path-sum/README.md): carry the path's state down as a parameter, act at the leaves. Here the
state is the number spelled so far, and extending the path by a digit is the "append a digit" step of problem 7:

```text
number = prefix * 10 + digit
```

**Top-down parameter, bottom-up result.** The function receives information from above (the prefix) and returns
information to above (the sum of the numbers completed below it). Both directions in one recursion is the usual
shape for tree problems that aggregate over paths.

**The leaf test, once more.** A number is complete only at a leaf. A node with one child is not a leaf, and a
missing child contributes 0, not `prefix`. Writing the base case as "null → return prefix" would add the prefix
of every one-child node and double-count at leaves.

**Without carrying the prefix** one could return, for each subtree, the pair (sum of the numbers, their combined
place values), but passing the prefix down is simpler; it is worth noticing that the two formulations exist,
because for some problems only the bottom-up one works.

## Approaches

### 1. Carry the number built so far down the tree

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Loop with a stack of (node, number so far)

**Complexity.** O(n) time, O(h) space.

**Choose it when** recursion is unwanted; the same `(node, state from the root)` pairs as in problem 112.

<!-- code: iterative -->

## The general form

See the root-to-leaf table in problem 112. Relatives with other "append" steps: 1022 Sum of Root To Leaf Binary
Numbers (`prefix * 2 + bit`), 988 Smallest String Starting From Leaf (strings, compared at leaves), 257 Binary
Tree Paths (formatting).

## Edge cases

- A single node.
- Zeros (a leading zero simply contributes nothing).
- Nodes with one child.

## Related problems

- 112 Path Sum, 113 Path Sum II, 257 Binary Tree Paths, 1022 Sum of Root To Leaf Binary Numbers.
