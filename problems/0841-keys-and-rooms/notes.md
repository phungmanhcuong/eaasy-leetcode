## The task

There are `n` locked rooms; room 0 is open. Each room contains keys to other rooms. Decide whether every room
can be visited.

## Background

**A directed graph and one question: is every node reachable from node 0?** Rooms are nodes; a key to room `v`
found in room `u` is an edge `u → v`. Run any graph traversal from room 0 and compare the number of rooms
reached with `n`.

**The traversal template** (the same for DFS with a stack and BFS with a queue):

```text
seen = {0};  frontier = [0]
while frontier is not empty:
    take a room;  for each key in it:
        if the key's room is not seen:  mark it seen, add it to the frontier
```

- **Mark when adding**, not when removing: a room can be unlocked by several keys and must be queued once.
- The order of visiting is irrelevant for reachability; DFS and BFS differ only in the container.
- Cost: every room is processed once and every key examined once: O(rooms + keys).

**Directed, not symmetric.** Having a key to room `v` does not mean room `v` holds a key back: reachability
from 0 is not the same as "the graph is connected". Union-find, which models undirected connectivity, is the
wrong tool here.

**Related questions.** Reachability from **every** node (transitive closure: 1462), from a *minimum set* of
start nodes (1557: the nodes with no incoming edge), or in both directions (strong connectivity).

## Approaches

### 1. Depth-first search from room 0 with an explicit stack; all rooms must be reached

**Complexity.** O(rooms + keys) time, O(rooms) space.

**Choose it when** asked this question.

<!-- code: dfs_stack -->

### 2. Breadth-first search from room 0

**Complexity.** The same.

<!-- code: bfs_queue -->

## The general form

*Reachability from a source in a directed graph:*

- 841 Keys and Rooms.
- 1971 Find if Path Exists in Graph, 797 All Paths From Source to Target.
- 1557 Minimum Number of Vertices to Reach All Nodes (in-degree 0).
- 1462 Course Schedule IV (all pairs).
- 547 Number of Provinces (undirected components).

## Edge cases

- A room whose key is only inside itself or inside another unreachable room.
- Duplicate keys; keys to room 0.
- A single room.

## Related problems

- 1971 Find if Path Exists in Graph, 1557, 547 Number of Provinces, 200.
