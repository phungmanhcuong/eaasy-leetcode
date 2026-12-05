## The task

Same as [problem 3243](../3243-shortest-distance-after-road-addition-queries-i/README.md), with up to 10⁵ cities and queries, and one extra
promise: no two new roads cross (never `u₁ < u₂ < v₁ < v₂`).

## Background

**The route is a chain of jumps.** Because roads never cross, the shortest route just follows the longest jump available from each city. Keep
`next[i]` for every city still on the route.

**Adding road `u → v`:**

- If `u` was already skipped (it lies inside an earlier road), the new road is nested inside it and changes nothing.
- If `next[u] ≥ v`, the route already jumps at least that far.
- Otherwise every city strictly between `u` and `v` drops off the route, and the distance drops by one for each.

Each city is removed at most once, so all queries together take O(n + q).

## Approaches

### 1. New roads never cross, so the shortest route is a chain of jumps; keep next[i] for the cities still on that chain; a new road u -> v removes every city strictly between u and v from the chain (each city is removed once), unless u is already skipped

**Complexity.** O(n + q).

<!-- code: jump_list -->

## The general form

*Shortcuts that never cross: keep a "next" pointer per item and delete skipped items once.*

- 3244 Shortest Distance After Road Addition Queries II.
- 3243 Shortest Distance After Road Addition Queries I.

## Edge cases

- A road nested inside an earlier one.

## Related problems

- 3243.
