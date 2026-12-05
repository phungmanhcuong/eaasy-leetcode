## The task

Given airline tickets as pairs `[from, to]`, build an itinerary that starts at `"JFK"` and uses **every ticket
exactly once**. If several exist, return the one that is smallest in dictionary order when read as a sequence
of airports. At least one valid itinerary is guaranteed.

## Background

**Using every edge exactly once is an Eulerian path.** Airports are nodes and tickets are directed edges. (Do
not confuse with visiting every *node* once, the Hamiltonian path, which is hard. Eulerian paths are easy.)
A directed graph has an Eulerian path when it is connected and every node has equal in- and out-degree, except
possibly a start node with one extra outgoing edge and an end node with one extra incoming edge.

**Why plain greedy fails.** "Always fly to the smallest destination" can run into a **dead end** too early:

```text
JFK → KUL,  JFK → NRT,  NRT → JFK          greedy: JFK → KUL, stuck with two tickets unused
```

**Hierholzer's algorithm** repairs this with one change: an airport is written to the route **when the search
gets stuck there** (no unused ticket left), not when it is first reached, and the route is built **backwards**.

```text
visit(airport):
    while airport has unused tickets:  visit(smallest destination), consuming the ticket
    put airport at the front of the route
```

- The first airport to get stuck must be the **end** of the Eulerian path (it is the only node where a walk can
  die with edges still unused elsewhere). It is placed last.
- When the search backs up to an airport that still has tickets, it explores them: that side trip is a loop
  returning to the same airport, and by the time it is written the loop sits **after** it in the route, spliced
  in at the right place.

So the dead end `KUL` is placed last, and the detour `NRT → JFK` lands before it: `JFK, NRT, JFK, KUL`.

**The dictionary order** comes from trying the smallest destination first: whenever the smallest choice does not
dead-end, it is taken first; when it does, it is automatically pushed to the end of the route. Destinations are
kept in a min-heap, or in a list sorted in reverse so that `pop()` yields the smallest.

**Compared with backtracking.** A search that tries tickets in order and undoes choices also works and is
exponential in the worst case. Hierholzer never undoes anything: every ticket is consumed once.

## Approaches

### 1. Hierholzer: follow the smallest unused ticket; add an airport when it has no tickets left; reverse

**Complexity.** O(E log E) for ordering the tickets, O(E) for the traversal; O(E) space.

**Choose it when** asked this question.

<!-- code: hierholzer_recursive -->

### 2. The same with an explicit stack

The stack is the current walk; popping a stuck airport is the "place it" step.

**Complexity.** O(E log E) time, O(E) space; no recursion depth to worry about.

<!-- code: hierholzer_iterative -->

## The general form

*Use every edge exactly once:* Hierholzer's postorder construction.

- 332 Reconstruct Itinerary (smallest path, fixed start).
- 2097 Valid Arrangement of Pairs (find the start by degrees, then the same).
- 753 Cracking the Safe (an Eulerian circuit in a de Bruijn graph).
- 1743 Restore the Array From Adjacent Pairs (a path graph: start at a node of degree 1).
- 210 Course Schedule II: the same "write the node when it is finished, then reverse" shape gives a topological
  order.

## Edge cases

- The smallest destination is a dead end.
- The same ticket more than once.
- Loops that return to an airport which still has other tickets.
- A single ticket.

## Related problems

- 2097 Valid Arrangement of Pairs, 753 Cracking the Safe, 210 Course Schedule II, 1743.
