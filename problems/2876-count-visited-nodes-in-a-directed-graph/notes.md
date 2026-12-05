## The task

Every node `i` has exactly one outgoing edge, to `edges[i]`. Starting from each node, follow the edges until you reach a node
you have already visited. Return, for every start, how many different nodes it visits.

## Background

**Every walk ends in a cycle.** With one outgoing edge per node, a walk must eventually repeat, and from then on it goes around a
cycle. So:

- A node on a cycle visits exactly the cycle's nodes: the cycle length.
- A node not on a cycle visits itself plus everything its next node visits: `1 + answer[next]`.

**Find them in one sweep.** Walk from each node that has no answer yet, writing down the path. The walk stops at a node that
already has an answer, or at a node already on this path. In the second case, the part of the path from that node on is a
new cycle. Then fill in the rest of the path backwards.

## Approaches

### 1. Every node has one outgoing edge, so each walk ends in a cycle; walk from each unvisited node, remembering the path; when the walk meets a node seen on this path, that part is a cycle (each of its nodes visits the cycle length); the path nodes before it get 1 + the next node's answer

**Complexity.** O(n).

<!-- code: walk_until_known -->

## The general form

*One outgoing edge per node: every walk is a tail into a cycle; find each cycle once, then fill the tails.*

- 2876 Count Visited Nodes in a Directed Graph.
- 2127 Maximum Employees to Be Invited to a Meeting.

## Edge cases

- A node pointing to itself (answer 1).

## Related problems

- 2127.
