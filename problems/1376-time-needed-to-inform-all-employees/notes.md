## The task

A company forms a tree: `manager[i]` is the boss of employee `i`, and the head has no boss. When a manager
gets urgent news, it takes them `informTime[manager]` minutes to tell **all** their direct reports at once.
How many minutes until everyone knows?

## Background

**The news flows down the tree.** An employee learns the news at the time their manager learned it plus the
manager's inform time. So the time for each employee is the sum of inform times along the path from the
head. Everyone knows when the **slowest** path is done: take the largest of these times.

**Build the tree from the parent array.** For each employee, add them to their manager's list of reports.
Then walk from the head (BFS or DFS), carrying the time.

**Related:** 743 (network delay time: the same "longest arrival time", but on a general graph with
Dijkstra), 1377, 104.

## Approaches

### 1. Build the reports-to tree and walk it from the head, adding each manager's inform time; the answer is the largest total

**Complexity.** O(n) time and space.

<!-- code: bfs_from_head -->

## The general form

*Arrival time in a tree = sum of delays along the path; finish time = the largest one.*

- 1376 Time Needed to Inform All Employees.
- 743 Network Delay Time.
- 104 Maximum Depth of Binary Tree.

## Edge cases

- Only the head (0).
- The head is not employee 0.
- A long chain versus a wide branch.

## Related problems

- 743, 104.
