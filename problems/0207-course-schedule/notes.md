## The task

There are `numCourses` courses, and pairs `[a, b]` meaning "course `b` must be taken before course `a`". Decide
whether all courses can be finished.

## Background

**Model it as a directed graph.** Courses are nodes; "b before a" is an edge `b → a`. All courses can be taken
exactly when there is an order of the nodes in which every edge points forward: a **topological order**. Such an
order exists if and only if the graph has **no directed cycle** (a cycle is a set of courses each waiting for
another). So the question is *cycle detection in a directed graph*, and there are two classic algorithms.

**1. Kahn's algorithm (peel off the sources).** A course with no remaining prerequisites can be taken now. Take
it, which may free other courses; repeat. Keep for each course the number of prerequisites still open (its
*in-degree*) and a list of courses that currently have none.

```text
ready = all courses with in-degree 0
while ready is not empty:
    take a course c;  for each course d that needs c:  in-degree[d] −= 1;  if it reaches 0, d is ready
```

If the process takes all courses, an order exists (the order in which they were taken). If it stops early, the
remaining courses all have an open prerequisite among themselves: they contain a cycle.

**2. Depth-first search with three states.** In an *undirected* graph, reaching a visited node means a cycle. In
a *directed* graph that is false: a diamond (`0 → 1 → 3`, `0 → 2 → 3`) reaches 3 twice without any cycle. What
signals a cycle is an edge to a node that is **on the current path** of the search. Hence three states:

| State | Meaning |
|---|---|
| 0 not visited | untouched |
| 1 in progress | on the current recursion path |
| 2 finished | fully explored, no cycle reachable from it |

An edge to a state-1 node is a *back edge*: a cycle. Reaching a state-2 node is harmless and need not be
explored again, which keeps the search linear.

**Building the graph.** Read the pair carefully: `[a, b]` means `b → a`. The adjacency list is built once; using
the edge list directly inside the search makes every step O(E).

## Approaches

### 1. Kahn's algorithm: repeatedly take a course with no open prerequisites

**Complexity.** Every node enters the ready list once and every edge is examined once: O(V + E) time and memory.

**Choose it when** asked this question; it is iterative and also produces the order (problem 210).

<!-- code: kahn_bfs -->

### 2. Depth-first search with three states to find a cycle

**Complexity.** O(V + E). The recursion can be as deep as the longest chain of prerequisites.

**Choose it when** you prefer DFS; recording nodes as they finish gives a topological order in reverse.

<!-- code: dfs_colours -->

## The general form

*Order tasks under "before" constraints, or detect that it is impossible:* topological sorting.

| Problem | What is asked |
|---|---|
| 207 Course Schedule | is there an order |
| 210 Course Schedule II | one order |
| 269 Alien Dictionary | derive the constraints from sorted words, then order |
| 310 Minimum Height Trees, 2603: peel leaves | the same peeling on undirected trees |
| 329 Longest Increasing Path in a Matrix, 2050 Parallel Courses III | longest path in a DAG: DP in topological order |
| 802 Find Eventual Safe States | nodes not leading into a cycle |
| 1203 Sort Items by Groups Respecting Dependencies | two levels of ordering |

## Edge cases

- No prerequisites.
- A self-contained cycle in one part of the graph while the rest is fine.
- A diamond (shared prerequisites) is not a cycle.
- Repeated prerequisite pairs.

## Related problems

- 210 Course Schedule II, 802 Find Eventual Safe States, 269 Alien Dictionary, 329 Longest Increasing Path in a
  Matrix.
