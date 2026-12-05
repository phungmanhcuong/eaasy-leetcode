## The task

Start with the list `1, 2, …, m`. For each query value: report its current position (starting at 0), then
move it to the front of the list.

## Background

**Just simulate.** With `m ≤ 1000` and up to `m` queries, finding a value and moving it costs O(m) each:
fine.

**Faster for big inputs:** put the values in a Fenwick tree over positions, with extra empty slots in front;
moving to the front then becomes "clear the old slot, fill the next free front slot", and positions are
prefix counts: O(log) per query.

**Move-to-front lists** are used in data compression (the bzip2 method).

## Approaches

### 1. Keep the list; for each query record its position and move it to the front

**Complexity.** O(q · m).

<!-- code: move_to_front -->

## The general form

*Simulate list operations; use a Fenwick tree when positions must be counted fast.*

- 1409 Queries on a Permutation With Key.
- 1389 Create Target Array in the Given Order.

## Edge cases

- The value is already in front (position 0).
- `m = 1`.

## Related problems

- 1389.
