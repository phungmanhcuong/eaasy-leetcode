## The task

Design a tiny database. Tables have names and a fixed number of columns.

- `ins(name, row)`: add a row with the next id (ids start at 1 and are never reused); return false if the table does not
  exist or the row has the wrong number of columns.
- `rmv(name, rowId)`: delete a row (if it exists).
- `sel(name, rowId, columnId)`: return one cell, or `"<null>"` if the table, row or column does not exist.
- `exp(name)`: return every row as `"id,cell1,cell2,…"` in increasing id order.

## Background

**One map per table** from row id to the row. Keep the next id per table separately, so deleted ids are not reused. Rows
are inserted with increasing ids, so an insertion-ordered (or sorted) map already lists them in id order.

**Check before acting.** Every method first checks that the table (and row, and column) exist.

## Approaches

### 1. Keep, per table, its column count, the next row id, and a sorted map from row id to row; each call checks that the table, row and column exist before acting

**Complexity.** O(log r) per call (Java), O(r · c) for an export.

<!-- code: map_of_rows -->

## The general form

*Small storage engines: maps keyed by id, counters for new ids, and validation on every call.*

- 2408 Design SQL.
- 2043 Simple Bank System.

## Edge cases

- A table that does not exist.
- Selecting a deleted row.
- A row with the wrong number of columns.

## Related problems

- 2043.
