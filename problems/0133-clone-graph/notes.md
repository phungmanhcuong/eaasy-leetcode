## The task

Given a node of a connected undirected graph, where each node holds a value and a list of its neighbours, return
a deep copy of the whole graph.

## Background

**The map from old to new is also the visited set.** Problem 138 copied a list with random pointers through a map
`original → copy`. A graph needs the same map, and it needs a **traversal** to reach all nodes. One structure
serves both purposes: a node that has an entry in the map has been reached already.

```text
clone(node):
    if node in copyOf: return copyOf[node]          # visited: hand out the existing clone
    copy = new Node(node.val)
    copyOf[node] = copy                             # register first
    for each neighbour: copy.neighbours.append(clone(neighbour))
    return copy
```

**Register before recursing.** Graphs have cycles. If the clone is put into the map only *after* its neighbours
are processed, then on a cycle `A – B – A` the call for B asks for A's clone, finds none, and recurses into A
again: infinite recursion. Creating and registering the (still empty) clone first breaks the cycle: later
requests get the object, whose neighbour list is completed as the recursion unwinds. Handing out a reference to
an object that is not finished yet is a recurring technique for cyclic structures (deserialisation, garbage
collectors, memoised recursion on graphs).

**Every node once, every edge once.** Each node is cloned exactly once (the map guarantees it), and each
adjacency entry is copied once, when its owner is processed: O(V + E).

**DFS or BFS.** The order of the traversal does not matter for the result. Recursion depth in DFS can reach the
number of nodes (100 here); BFS uses a queue.

## Approaches

### 1. Depth-first search with a map from original to copy

**Complexity.** O(V + E) time, O(V) space for the map and the recursion.

**Choose it when** asked this question.

<!-- code: dfs_map -->

### 2. Breadth-first search with the same map

**Complexity.** O(V + E) time, O(V) space.

**Choose it when** recursion depth is a concern.

<!-- code: bfs_map -->

## The general form

See [problem 138](../0138-copy-list-with-random-pointer/README.md): *deep-copy a linked structure with a map from
original nodes to copies.* The traversal skeleton with a visited map is the base of most graph problems:

- 200 Number of Islands, 547 Number of Provinces: count components.
- 207 Course Schedule: detect a cycle (three states: unvisited, in progress, done).
- 785 Is Graph Bipartite: the map stores a colour.
- 399 Evaluate Division: the map stores a ratio to the root.

## Edge cases

- An empty graph (null input).
- A single node without neighbours.
- Cycles, including two nodes that point at each other.
- The clone must contain no node of the original and exactly one clone per original node.

## Related problems

- 138 Copy List with Random Pointer, 1490 Clone N-ary Tree, 200 Number of Islands, 207 Course Schedule.
