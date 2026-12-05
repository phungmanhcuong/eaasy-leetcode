## The task

Each employee record has an `id`, an `importance` value and the ids of the **direct** subordinates. Given the
list of all employees and one id, return the total importance of that employee and all direct and indirect
subordinates.

## Background

**The records form a tree, referenced by id.** Subordinates are given as ids, not as objects, and the list is
in no particular order. Looking an employee up by scanning the list costs O(n) each time, O(n²) in total.

**Step 1: build an index.** A hash map `id → employee` makes every reference an O(1) lookup. This is the
recurring first move whenever data arrives as records that point to each other by key (rows with a
`parent_id`, files with folder ids, nodes named by labels).

**Step 2: traverse the subtree.** The total for an employee is their own importance plus the totals of the
direct subordinates: a recursive sum (DFS), or a queue of ids (BFS). The order is irrelevant; each employee has
exactly one manager, so no "visited" set is needed (the structure is a tree, not a general graph).

**Only the subtree of the given id counts**: managers above and colleagues beside are never touched, because
traversal follows subordinate links only.

**Importance may be negative**: the sum cannot be pruned or assumed monotone.

## Approaches

### 1. Index the employees by id; sum the importance of the subtree recursively

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: map_then_dfs -->

### 2. The same with a queue of ids

**Complexity.** O(n) time and space.

**Choose it when** the hierarchy may be deep.

<!-- code: map_then_bfs -->

## The general form

*Records that reference each other by id: index first, then traverse.*

- 690 Employee Importance (sum over a subtree).
- 1376 Time Needed to Inform All Employees (longest weighted path down the manager tree).
- 582 Kill Process (collect a subtree from a parent array).
- 133 Clone Graph, 138 Copy List with Random Pointer (a map from original to copy).
- 2049 Count Nodes With the Highest Score (subtree sizes from a parent array).

## Edge cases

- An employee without subordinates.
- Negative importance.
- The employee list in arbitrary order.
- An id in the middle of the hierarchy (only what is below counts).

## Related problems

- 1376 Time Needed to Inform All Employees, 582 Kill Process, 339 Nested List Weight Sum.
