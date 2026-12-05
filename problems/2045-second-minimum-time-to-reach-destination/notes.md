## The task

Every edge takes `time` minutes. Each node has a traffic light that switches between green and red every `change`
minutes (all start green); you may only leave a node on green. Return the **second smallest** possible arrival time at
node `n` (strictly larger than the smallest).

## Background

**All edges take the same time,** and the waiting rule treats every path with the same number of edges the same way.
So the second-fastest arrival uses the **second-smallest number of edges** (strictly more than the smallest).

**BFS that remembers two distances per node.** A node is visited again only if the new edge count is strictly between
its best and second-best. Each node is queued at most twice.

**Then simulate the walk** for that many edges: before each edge, if the light is red, wait until it turns green.

## Approaches

### 1. BFS keeping the shortest and second-shortest number of edges to each node; all edges take the same time, so the second-fastest path is the one with the second-smallest edge count; then walk that many edges, waiting at red lights

**Complexity.** O(n + E).

<!-- code: two_distances -->

## The general form

*Second-best path: keep the two best values per node in the search.*

- 2045 Second Minimum Time to Reach Destination.
- 743 Network Delay Time.

## Edge cases

- The second-best path goes back and forth on one edge.

## Related problems

- 743.
