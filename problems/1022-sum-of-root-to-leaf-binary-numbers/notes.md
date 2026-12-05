## The task

Every node holds 0 or 1; each root-to-leaf path spells a binary number (root = most significant bit). Return
the sum of these numbers.

## Background

**Carry the prefix value down the tree.** Appending a bit to a binary number is `value · 2 + bit` (Horner's
rule). Pass the value accumulated so far to the children; at a **leaf** it is the complete number: add it to
the total.

**No path strings.** Building the string for each path and parsing it costs O(n · h); the running value is
O(1) per node.

**Leaf = no children.** A node with exactly one child does not end a number.

**The same traversal in base 10** is 129 (sum root to leaf numbers); with a bit mask of digit parities it is
1457; with strings compared at the leaves it is 988.

## Approaches

### 1. DFS carrying the number formed so far (value * 2 + bit); add it up at the leaves

**Complexity.** O(n) time, O(h) space.

<!-- code: dfs_with_value -->

## The general form

See [problem 988](../0988-smallest-string-starting-from-leaf/README.md): work on every root-to-leaf path.

- 1022 Sum of Root To Leaf Binary Numbers (base 2).
- 129 Sum Root to Leaf Numbers (base 10).
- 112 Path Sum, 113 Path Sum II.
- 1457 Pseudo-Palindromic Paths in a Binary Tree.

## Edge cases

- A single node.
- Leading zeros on a path.
- Nodes with one child.

## Related problems

- 129 Sum Root to Leaf Numbers, 112 Path Sum, 257.
