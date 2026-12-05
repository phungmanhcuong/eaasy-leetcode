## The task

Place the numbers 1 to `k` in a `k × k` grid (one per number, the rest 0). Row rules `[a, b]` say `a` must be in a higher
row than `b`; column rules say `a` must be in a column left of `b`. Return any such grid, or an empty grid if it is
impossible.

## Background

**Rows and columns do not affect each other.** Give each number its own row and its own column (there are exactly `k` of
each). The row rules then only decide the order of the rows: a topological sort of the row rules gives each number's
row. The same for columns.

**Impossible** exactly when the rules for rows or for columns contain a cycle.

**Checking.** Any valid grid is accepted.

## Approaches

### 1. The row rules and the column rules are independent: a topological order of the row rules gives each number its row, one of the column rules gives its column; a cycle in either means no answer

**Complexity.** O(k + number of rules).

<!-- code: two_topo_sorts -->

## The general form

See [problem 207](../0207-course-schedule/README.md): "a before b" rules: a topological order, or a cycle.

- 2392 Build a Matrix With Conditions.
- 207 Course Schedule.

## Edge cases

- A cycle in the rules.
- Repeated rules.

## Related problems

- 207.
