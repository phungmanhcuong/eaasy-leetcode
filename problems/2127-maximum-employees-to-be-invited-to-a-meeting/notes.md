## The task

People sit at a round table. Each person has one favorite person (not themselves) and will only come if they can sit
next to them. Return the most people that can be invited.

## Background

**The shape of the graph.** Draw an arrow from each person to their favorite. Every person has exactly one arrow out, so
the graph is made of **cycles**, with **chains** of people hanging off them and pointing in.

**Two ways to fill a table.**

- **A big cycle (3 or more people).** They can sit in cycle order, each next to their favorite. Nobody else can join:
  the cycle is closed. So this gives the cycle's length.
- **A pair who like each other (a cycle of 2).** They sit together, and each can have a chain of people on their
  other side (each chain person sits next to the one they like). Several such pairs, each with its chains, can share
  one table. So this gives the sum over all pairs of `2 + longest chain into one + longest chain into the other`.

The answer is the larger of the two.

**Finding chains.** Peel the graph from the outside with a topological sort (people nobody points to first). While
peeling, record the longest chain leading into each person. What remains are exactly the cycles.

## Approaches

### 1. Each person points to their favorite, so the graph is cycles with chains hanging off them; peel the chains with a topological sort (recording each node's longest chain); the answer is the biggest cycle of 3 or more, or the sum over all pairs who like each other of 2 plus the longest chain into each

**Complexity.** O(n).

<!-- code: cycles_and_chains -->

## The general form

*Graphs where each node has one arrow out: cycles with trees hanging off them; peel the trees with a topological sort.*

- 2127 Maximum Employees to Be Invited to a Meeting.
- 2360 Longest Cycle in a Graph.

## Edge cases

- Several mutual pairs (they add up).
- A big cycle against pairs with long chains.

## Related problems

- 2360.
