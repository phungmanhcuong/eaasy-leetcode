## The task

Tasks form a tree rooted at 0. A leaf finishes at its base time. A parent finishes at `latest + (latest − earliest) + base`, where `latest` and
`earliest` are its children's largest and smallest finish times. Return the root's finish time.

## Background

**Children first.** A BFS from the root lists parents before children; walking that list backwards handles every child before its parent, with no
recursion (the tree can be 10⁵ deep).

## Approaches

### 1. Order the tasks so children come before parents (reverse BFS order), then apply the rule: a leaf finishes at its base time, a parent at latest + (latest - earliest) + its base time

**Complexity.** O(n).

<!-- code: children_first -->

## The general form

*Values computed from children: process nodes in reverse BFS order.*

- 3965 Finish Time of Tasks I.
- 1376 Time Needed to Inform All Employees.

## Edge cases

- One task (its base time).
- A long chain (no deep recursion).

## Related problems

- 1376.
