## The task

A tree has a price on each node. Several trips are planned; a trip costs the sum of prices on its path. Before the trips you
may halve the prices of some nodes, but never two neighbouring nodes. Minimise the total cost of all trips.

## Background

**First, count how often each node is used.** Walk every trip's path (with at most 50 nodes and 100 trips, simply climbing
from both ends until they meet is fine). A node used `u` times adds `u · price` to the total.

**Then choose which nodes to halve.** That is the "no two neighbours" choice on a tree, like
[problem 337](../0337-house-robber-iii/README.md). For each node, keep the best total of its subtree if it keeps its price
and if it is halved; a halved node's children must keep theirs.

## Approaches

### 1. Walk every trip's path and count how often each node is used; then choose nodes to halve (never two neighbours) with a tree DP: for each node, the best total if it is halved or not

**Complexity.** O(n · trips + n).

<!-- code: uses_then_halving_dp -->

## The general form

See [problem 337](../0337-house-robber-iii/README.md): "no two neighbours" on a tree: two values per node.

- 2646 Minimize the Total Price of the Trips.
- 337 House Robber III.

## Edge cases

- A trip from a node to itself.

## Related problems

- 337.
