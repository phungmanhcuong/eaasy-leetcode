## The task

An undirected graph has some edges with known positive weights and some with weight −1 (unknown). Give every unknown edge a
weight from 1 to 2 · 10⁹ so that the shortest path from `source` to `destination` is exactly `target`. Return the edges
with their weights, or `[]` if impossible. Any valid answer is accepted.

## Background

**The shortest possible distance.** Set every unknown edge to 1 and run Dijkstra. If even that distance is above `target`,
it is impossible. Call these distances `first[v]`, and let `delta = target − first[destination]` be how much we must add.

**The second run sets the unknown edges.** Run Dijkstra again. When an unknown edge `x – y` is used for the first time,
give it the weight that makes the path "source → x → y → destination" cost exactly `target`, assuming the rest from `y`
onwards stays as short as in the first run:

```text
weight = delta + first[y] - second[x]     (but at least 1)
```

This lengthens the shortest path by exactly the missing amount and never makes any path shorter than `target`.

**Afterwards:** if the second run's distance to `destination` is not exactly `target`, the known edges alone already form a
shorter path: impossible. Unknown edges that were never used get the biggest weight, so they cannot create a shortcut.

**Checking.** The checker rebuilds the graph from the answer and confirms that the shortest path equals `target`.

## Approaches

### 1. First Dijkstra with every unknown edge set to 1 gives the shortest possible distances; if that is already above target, give up; a second Dijkstra fixes each unknown edge as it is first used, making it just long enough that the path through it reaches the target exactly; unused unknown edges become huge

**Complexity.** O(n² + E) with a simple Dijkstra (`n ≤ 100`).

<!-- code: two_runs -->

## The general form

*Choose edge weights to hit an exact shortest distance: one run for the lower bound, a second run that stretches edges as
they are used.*

- 2699 Modify Graph Edge Weights.
- 743 Network Delay Time.

## Edge cases

- Known edges already give a path shorter than `target` (`[]`).
- No unknown edges at all.

## Related problems

- 743.
