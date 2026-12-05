## The task

Return the values of a binary tree level by level, each level from left to right, as a list of lists.

## Background

**Breadth-first search.** A queue hands nodes back in the order they were added, so adding the children of each
node visited produces the order "all of depth 0, then all of depth 1, …". BFS visits nodes in order of
**distance from the start**, which is why it also finds shortest paths in unweighted graphs.

**Knowing where a level ends.** A plain BFS yields one flat sequence. To cut it into levels, use this fact: *at
the moment a level starts, the queue holds exactly the nodes of that level.* Record `size = queue.size()` and
process exactly `size` nodes; everything added meanwhile belongs to the next level. This "snapshot the size"
loop is the template for every level-based problem.

An equivalent form keeps two lists, the current level and the next one, and swaps them; in Python that is a list
comprehension.

**Depth-first can do it too.** Levels are just a grouping by depth, and a depth-first walk knows each node's
depth. Carry the depth as a parameter and append the value to `res[depth]`. Visiting the left child before the
right keeps every level in left-to-right order, although the levels are filled in an interleaved way.

| | Memory | Good for |
|---|---|---|
| BFS | the widest level `w` (up to n/2) | stopping at the first level that satisfies something |
| DFS | the height `h` (up to n) | when a recursive walk is already there |

## Approaches

### 1. Breadth-first with a queue, one level per loop pass

**Complexity.** Every node enters and leaves the queue once: O(n) time, O(w) space.

**Choose it when** asked this question.

<!-- code: bfs_queue -->

### 2. Depth-first, carrying the depth

**Complexity.** O(n) time, O(h) stack.

**Choose it when** you prefer recursion; the test `depth == len(res)` creates each level's list at its first
node.

<!-- code: dfs_depth -->

## The general form

*Do something once per level:* the size-snapshot loop, with a different action on the level's nodes.

| Problem | Per level |
|---|---|
| 102 Level Order Traversal | collect the values |
| 107 Level Order Traversal II | the same, levels reversed at the end |
| 103 Zigzag Level Order | reverse every other level |
| 199 Right Side View | the last node |
| 637 Average of Levels, 515 Largest Value in Each Row | fold the values |
| 116 / 117 Populating Next Right Pointers | link neighbours |
| 111 Minimum Depth | stop at the first leaf |
| 994 Rotting Oranges, 1091 Shortest Path in Binary Matrix | the same loop on a grid: levels are time steps or distances |

## Edge cases

- Empty tree (an empty list, not `[[]]`).
- A chain: every level has one node.
- Missing nodes inside a level.

## Related problems

- 103 Zigzag Level Order Traversal, 107 Level Order Traversal II, 199 Right Side View, 104 Maximum Depth,
  429 N-ary Tree Level Order Traversal.
