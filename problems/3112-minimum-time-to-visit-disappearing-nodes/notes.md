## The task

Start at node 0 at time 0. Node `i` disappears at time `disappear[i]`; you cannot reach it at or after that time. Return the earliest time to
reach each node, or −1.

## Background

**Dijkstra with one extra check.** Arriving earlier is always better, so the usual shortest-path search works. Just ignore an arrival if
the node has already disappeared by then.

## Approaches

### 1. Plain Dijkstra from node 0, but only accept an arrival time at a node if it is earlier than that node's disappear time

**Complexity.** O((n + m) log m).

<!-- code: dijkstra_deadline -->

## The general form

*Shortest paths with deadlines on nodes: Dijkstra, skipping arrivals that are too late.*

- 3112 Minimum Time to Visit Disappearing Nodes.
- 743 Network Delay Time.

## Edge cases

- Node 0 itself (time 0).

## Related problems

- 743.
