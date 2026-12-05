## The task

You may add at most two new edges (no repeated edges, no self-loops) to an undirected graph. Can every node then have an
even degree?

## Background

**Only odd-degree nodes need help.** A new edge changes the degree of its two ends. Two new edges touch at most four nodes,
so there can be at most four odd nodes. (Their number is always even.)

- **0 odd nodes:** done.
- **2 odd nodes `a`, `b`:** add the edge `a – b` if it does not exist yet. Otherwise connect both to some third node `c`
  that is joined to neither; `c` gets 2 more, staying even.
- **4 odd nodes:** pair them up with two new edges; try the three possible pairings.
- **More:** impossible.

## Approaches

### 1. Only nodes with odd degree matter, and at most two new edges can fix at most four of them: with 0 it is done; with 2 join them directly or through a third node; with 4 try the three ways to pair them; otherwise it is impossible

**Complexity.** O(n + E).

<!-- code: odd_degree_cases -->

## The general form

*Parity puzzles on degrees: only the odd nodes matter; a few added edges allow only a few cases.*

- 2508 Add Edges to Make Degrees of All Nodes Even.
- 1615 Maximal Network Rank.

## Edge cases

- The two odd nodes are already connected.
- Six or more odd nodes (false).

## Related problems

- 1615.
