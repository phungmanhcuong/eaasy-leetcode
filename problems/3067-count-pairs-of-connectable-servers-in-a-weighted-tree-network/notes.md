## The task

Servers form a weighted tree. Two servers `a` and `b` are *connectable through* server `c` if their paths to `c` share no edge, and both
path lengths are divisible by `signalSpeed`. For every server `c`, count those pairs.

## Background

**"Share no edge" means different branches.** From `c`, every neighbour starts a branch. `a` and `b` must be in different branches.

**Count per branch.** For each branch, walk it and count the servers whose distance from `c` is divisible by `signalSpeed`. Pairs from two
different branches: go through the branches in order and add (this branch's count) × (total of the earlier ones).

There are at most 1000 servers, so doing this for every `c` is fast enough.

## Approaches

### 1. Try every server as the middle one; walk into each of its branches and count the servers whose distance is divisible by signalSpeed; pairs must come from two different branches, so add each branch's count times the total of the earlier branches

**Complexity.** O(n²).

<!-- code: branch_counts -->

## The general form

*Pairs that must sit in different branches of a node: count per branch, then add count × (earlier total).*

- 3067 Count Pairs of Connectable Servers in a Weighted Tree Network.
- 2867 Count Valid Paths in a Tree.

## Edge cases

- A leaf server (one branch: 0 pairs).

## Related problems

- 2867.
