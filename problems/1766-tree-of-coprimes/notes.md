## The task

A tree is rooted at node 0; each node has a value from 1 to 50. For every node, return its **closest ancestor**
whose value is coprime with the node's value (their greatest common divisor is 1), or −1.

## Background

**Walking up the ancestors of every node is too slow** on a long chain (10⁵ nodes).

**But there are only 50 different values.** During a DFS, keep for each value a stack of the ancestors on the
current path that have this value (the deepest on top). For a node with value `x`, look at the 50 values: for
each `v` coprime with `x`, the top of `v`'s stack is the closest ancestor with that value. The deepest of these
is the answer.

When the DFS leaves a node, pop it from its value's stack: it is no longer an ancestor.

**Precompute which pairs of values are coprime** (50 × 50 table). Use an explicit stack instead of recursion so
a long chain does not overflow.

## Approaches

### 1. Values are at most 50; during a DFS keep, for each value, the deepest ancestor with that value; a node's answer is the deepest such ancestor among the values coprime with its own

**Complexity.** O(n · 50) time, O(n + 50²) space.

<!-- code: ancestors_by_value -->

## The general form

*"Closest ancestor with property P" when values are few: during a DFS, keep the latest ancestor per value.*

- 1766 Tree of Coprimes.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- Value 1 (coprime with everything).
- A single node.

## Related problems

- 1483.
