## The task

A signal is sent from node `k` through a directed network with travel times on the edges. Return the time
until **all** `n` nodes have received it, or −1 if some node is unreachable.

## Background

The signal reaches each node at its **shortest-path distance** from `k`; the last node to receive it
determines the answer:

```text
answer = max over all nodes of dist(k, node)          (−1 if any distance is infinite)
```

So the problem is single-source shortest paths with non-negative weights: the textbook use of Dijkstra.

**Dijkstra's algorithm.** Repeatedly take the unsettled node with the smallest tentative distance; that
distance is final (with non-negative edges no later path can be shorter); relax its outgoing edges.

- A **min-heap** of `(distance, node)` supplies the next node. Standard heaps have no decrease-key, so an
  improved distance is pushed as a new entry and **stale entries are skipped** when popped
  (`if d > dist[u]: continue`): "lazy deletion". The heap holds at most `E` entries: O(E log E) = O(E log V).
- For dense graphs an O(V²) version (scan an array for the minimum) is just as good; here V ≤ 100.

**Why non-negative weights are required.** The claim "the smallest tentative distance is final" fails if a
later negative edge can shorten it.

**Bellman-Ford.** Relax **every edge**, `V − 1` times: after round `i` all shortest paths with at most `i`
edges are correct. O(V·E), handles negative edges, and one extra round detects negative cycles. Stopping early
when a round changes nothing is a cheap improvement.

**Choosing among shortest-path algorithms.**

| Situation | Algorithm |
|---|---|
| unweighted (or all weights equal) | BFS |
| weights 0 and 1 | 0-1 BFS with a deque |
| non-negative weights | Dijkstra |
| negative weights, or a limit on the number of edges (787) | Bellman-Ford |
| all pairs, small V | Floyd-Warshall |
| directed acyclic graph | relax in topological order |

## Approaches

### 1. Dijkstra with a priority queue; the answer is the largest shortest distance

**Complexity.** O(E log V) time, O(V + E) space.

**Choose it when** asked this question.

<!-- code: dijkstra_heap -->

### 2. Bellman-Ford: relax every edge V - 1 times

**Complexity.** O(V·E) time (600 000 steps at the limits), O(V) space.

**Choose it when** simplicity matters or weights may be negative.

<!-- code: bellman_ford -->

## The general form

*Single-source shortest paths, then an aggregate over the distances:*

- 743 Network Delay Time (the maximum distance).
- 1334 Find the City With the Smallest Number of Neighbors at a Threshold Distance (count within a bound).
- 787 Cheapest Flights Within K Stops (edge-count limit: Bellman-Ford rounds).
- 1631 Path With Minimum Effort, 778 Swim in Rising Water (minimax path: Dijkstra with max instead of +).
- 1514 Path with Maximum Probability (products, max-heap).
- 1976 Number of Ways to Arrive at Destination (Dijkstra with counts).

## Edge cases

- A node that cannot be reached (−1), including nodes with no edges at all.
- A longer direct edge beaten by a path through other nodes (the tentative distance must be improved).
- Cycles; edges of weight 0.
- A single node (answer 0).

## Related problems

- 787 Cheapest Flights Within K Stops, 1631 Path With Minimum Effort, 1334, 1514.
