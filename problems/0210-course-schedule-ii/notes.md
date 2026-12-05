## The task

As in problem 207, courses have prerequisites `[a, b]` ("take `b` before `a`"). Return **an order** in which all
courses can be taken, or an empty array if it is impossible. Any valid order is accepted.

## Background

[Problem 207](../0207-course-schedule/README.md) decided whether a **topological order** exists. Both of its
algorithms produce one with almost no change.

**Kahn's algorithm produces the order as it runs.** The sequence in which courses are removed (each at a moment
when all its prerequisites are gone) is a valid order by construction. If fewer than all courses were removed,
there is a cycle and no order exists.

An implementation detail worth copying: the output array can **be** the queue. Courses are appended at the tail
when they become ready and read from the head when they are processed; what has been read is the finished
prefix of the order.

**Depth-first search produces it in reverse.** Record each course at the moment its search **finishes**
(postorder). When a course finishes, every course that depends on it (everything reachable along the edges) has
already finished. So in the list of finishing times, dependants come *before* what they depend on; reversing
the list puts every prerequisite first. Filling the output array from the back does the reversal on the fly.

*Why postorder and not preorder?* Recording a course on arrival fails on a diamond: with edges `0 → 1 → 3` and
`0 → 2 → 3`, a preorder visit `0, 1, 3, 2` places 3 before its prerequisite 2.

**Many answers.** A graph usually has several topological orders, so the tests check the properties: every
course exactly once, and every prerequisite before its dependant. When a specific order is needed (for example
the smallest in dictionary order), replace Kahn's queue by a priority queue.

## Approaches

### 1. Kahn's algorithm: the order in which courses become takeable

**Complexity.** O(V + E) time and memory.

**Choose it when** asked this question: no recursion, and the cycle test is a simple count.

<!-- code: kahn_bfs -->

### 2. Depth-first search: reverse of the finishing order

**Complexity.** O(V + E); recursion depth up to the longest dependency chain.

**Choose it when** a DFS is already in place; the same finishing order is the first step of Kosaraju's algorithm
for strongly connected components.

<!-- code: dfs_postorder -->

## The general form

See the table in problem 207. Once a topological order is available, problems on the DAG become one linear pass
in that order:

- longest path / earliest finishing time: 2050 Parallel Courses III, 1857 Largest Color Value in a Directed
  Graph, 329 Longest Increasing Path in a Matrix;
- counting paths: 1976-style counting after ordering;
- 444 Sequence Reconstruction: is the topological order **unique**? (Kahn's queue never holds two courses.)
- 1136 Parallel Courses: Kahn's algorithm level by level gives the minimum number of semesters.

## Edge cases

- No valid order (return an empty array).
- No prerequisites at all (any permutation).
- Independent components.
- A course with many prerequisites, and a prerequisite shared by many courses.

## Related problems

- 207 Course Schedule, 269 Alien Dictionary, 1136 Parallel Courses, 2050 Parallel Courses III.
