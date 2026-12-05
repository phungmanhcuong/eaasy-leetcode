## The task

A grid marks servers with 1. Two servers can talk if they are in the **same row or the same column**.
Return how many servers can talk to at least one other server.

## Background

**A server is lonely only if it is the only one in its row and the only one in its column.** So count the
servers in every row and every column first (one pass), then check each server (second pass):

```text
counts it  ⇔  rowCount > 1  or  colCount > 1
```

**No graph search needed.** Communication here means "shares a line directly", not "connected through a
chain". (If chains counted, the answer would be the size of all groups with more than one server, found by
union-find over rows and columns, as in 947.)

**Row and column counters** also solve 1252 (odd cells), 73 (set matrix zeroes), 2482, 1582 (special
positions).

## Approaches

### 1. Count servers per row and per column; a server communicates iff its row or its column has at least two

**Complexity.** O(m · n) time, O(m + n) space.

<!-- code: row_column_counts -->

## The general form

*Questions about cells that share a row or a column: precompute per-row and per-column counts.*

- 1267 Count Servers that Communicate.
- 1582 Special Positions in a Binary Matrix.
- 1252 Cells with Odd Values in a Matrix.
- 947 Most Stones Removed with Same Row or Column (connections through chains).

## Edge cases

- No servers.
- A single server.
- Servers on the diagonal only (none can talk).

## Related problems

- 1582, 947, 1252.
