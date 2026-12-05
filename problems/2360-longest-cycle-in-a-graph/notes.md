## The task

Each node has at most one outgoing edge. Return the length of the longest cycle, or −1 if there is none.

## Background

**Walk and stamp.** Start a walk from every node not yet visited, stamping each new node with a global step counter.
The walk stops at a dead end or at a node that already has a stamp.

- If that node was stamped **during this walk**, the walk has closed a cycle. Its length is the current counter minus
  that node's stamp.
- If it was stamped in an earlier walk, everything from there on was already handled.

Each node is stamped once, so this is O(n).

## Approaches

### 1. Walk from every unvisited node, stamping each node with the step at which it was reached in this walk; reaching a node stamped in the same walk closes a cycle whose length is the difference of the stamps

**Complexity.** O(n).

<!-- code: timestamps -->

## The general form

See [problem 2127](../2127-maximum-employees-to-be-invited-to-a-meeting/README.md): one edge out per node: cycles with
chains attached; walks with timestamps find the cycles.

- 2360 Longest Cycle in a Graph.
- 2127 Maximum Employees to Be Invited to a Meeting.

## Edge cases

- No cycle (−1).
- A chain leading into a cycle found earlier.

## Related problems

- 2127.
