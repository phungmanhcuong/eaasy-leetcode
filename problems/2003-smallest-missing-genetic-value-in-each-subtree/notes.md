## The task

A rooted tree has a different genetic value (1 to 10⁵) on each node. For every node, return the smallest positive
value missing from its subtree.

## Background

**Most answers are 1.** Only one node holds the value 1, so only that node and its **ancestors** have a subtree
containing 1. Every other subtree is missing 1.

**Climb from the node holding 1.** Going up, each subtree contains the previous one. Add only the newly reached
nodes' values to a set (each node is added once in total), and move a "smallest missing" pointer upward; it never
needs to go back down, because subtrees only grow as we climb.

## Approaches

### 1. Subtrees without value 1 miss 1; for the node holding 1 and its ancestors, climb upward, adding each newly reached subtree's values to a set and raising the 'smallest missing' pointer

**Complexity.** O(n).

<!-- code: walk_up_from_one -->

## The general form

*Answers that change only along one path: handle that path, everything else is trivial.*

- 2003 Smallest Missing Genetic Value in Each Subtree.
- 41 First Missing Positive.

## Edge cases

- No value 1 anywhere (all 1s).

## Related problems

- 41.
