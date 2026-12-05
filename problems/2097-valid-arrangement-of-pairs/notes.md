## The task

Arrange all pairs `[start, end]` in an order where each pair's start equals the previous pair's end. A valid
arrangement is guaranteed to exist; return any.

## Background

**Each pair is a directed edge.** An arrangement is a path that uses every edge exactly once: an *Eulerian path*.

**Where to start.** If some node has one more outgoing than incoming edge, the path must start there. Otherwise the path
is a loop and can start anywhere.

**Hierholzer's algorithm.** Walk along unused edges, pushing nodes on a stack. When a node has no unused edges left,
pop it onto the route. The route comes out in reverse order. Why this works: a node where you get stuck has to be the
last stop of the part of the path that remains, so it goes to the end, and any side loops get joined in on the way back.

**Checking.** Any valid order is accepted.

## Approaches

### 1. Treat each pair as a directed edge; the arrangement is a path using every edge once (an Eulerian path); start at the node with one more outgoing than incoming edge (or anywhere) and use Hierholzer's algorithm

**Complexity.** O(n).

<!-- code: hierholzer -->

## The general form

*Use every edge exactly once: an Eulerian path, found with Hierholzer's algorithm.*

- 2097 Valid Arrangement of Pairs.
- 332 Reconstruct Itinerary.
- 753 Cracking the Safe.

## Edge cases

- A path that is a loop (no special start).
- A dead end that must come last.

## Related problems

- 332, 753.
