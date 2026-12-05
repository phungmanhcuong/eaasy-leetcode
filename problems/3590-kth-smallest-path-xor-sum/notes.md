## The task

A tree is rooted at node 0. A node's *path XOR* is the XOR of the values on the path from the root to it. Each query `[u, k]` asks for the `k`-th
smallest **different** path XOR among the nodes in `u`'s subtree, or −1.

## Background

**Path XOR.** Each node's path XOR is its parent's path XOR XOR its own value.

**The set of values in every subtree: small-to-large.** Walking the tree, a node keeps the values gathered for its biggest child and adds the values
of the smaller children again. Each node is added again only O(log n) times (every time it is in a smaller part, its part at least doubles).
Smaller children are fully handled and then cleaned up before the big child is handled.

**Counting different values.** A count per value says how many nodes in the current set have it. A Fenwick tree marks which values are present (count
above 0) and finds the `k`-th smallest present value by walking down the tree.

## Approaches

### 1. Keep the root-to-node XOR of every node; for each subtree, the answer is the k-th smallest different value inside it; walk the tree keeping the biggest child's values and adding the smaller children's values again (each node is re-added O(log n) times); a Fenwick tree over values that are present answers 'k-th smallest'

**Complexity.** O(n log n · log V).

<!-- code: sack_with_fenwick -->

## The general form

*Queries about the set of values in every subtree: small-to-large ("sack") with a structure that counts and ranks values.*

- 3590 Kth Smallest Path XOR Sum.
- 1916 Count Ways to Build Rooms in an Ant Colony.

## Edge cases

- Repeated path XORs (counted once).
- `k` larger than the number of different values (−1).

## Related problems

- 2003.
