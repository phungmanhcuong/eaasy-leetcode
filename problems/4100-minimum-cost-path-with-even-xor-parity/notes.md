## The task

A path between two different tree nodes is *balanced* if the XOR of its nodes' values has an even number of 1-bits. Return the cheapest balanced path
(sum of edge costs), or −1.

## Background

**Only parities matter.** Whether a number has an odd number of 1-bits behaves exactly like XOR: the parity of `a XOR b` is the parity of `a` XOR the
parity of `b`. So give each node a bit (1 if its value has an odd number of 1-bits). A path is balanced when the XOR of its nodes' bits is 0.

**Paths through a top node.** Every path has one highest node `v`. Let `P(x)` be the XOR of bits from the root down to `x`. A path from `x` to `y`
through `v` has bit-XOR `P(x) ⊕ P(y) ⊕ bit(v)`, because the part above `v` cancels out but `v` itself must be counted once.

**Tree DP.** For each node `v`, keep the cheapest distance down to a node in its subtree for each value of `P`. Join the children one at a time: each
new child's nodes pair with the nodes seen so far (including `v` itself), needing `P(x) ⊕ P(y) = bit(v)`.

## Approaches

### 1. Whether a number has an even count of 1-bits behaves like XOR, so a path is balanced exactly when the XOR of its nodes' bit-parities is 0; for each node, keep the cheapest distance down to a node in its subtree for each root-path parity, and join pairs from different children through it

**Complexity.** O(n).

<!-- code: parity_tree_dp -->

## The general form

*Cheapest path with a parity condition on a tree: DP keeping the best distance for each parity, joined at the path's highest node.*

- 4100 Minimum Cost Path with Even XOR Parity.
- 2246 Longest Path With Different Adjacent Characters.

## Edge cases

- No balanced pair (−1).

## Related problems

- 3841.
