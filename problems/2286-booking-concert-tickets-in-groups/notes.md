## The task

A hall has `n` rows of `m` seats. Groups book seats:

- `gather(k, maxRow)`: `k` people want to sit **together in one row**, in a row no later than `maxRow`. Use the earliest
  such row and the leftmost free seats; return `[row, first seat]`, or `[]` if impossible.
- `scatter(k, maxRow)`: `k` people may sit anywhere in rows `0..maxRow`. Fill the earliest rows first (leftmost seats);
  return whether it was possible.

Seats in a row are always filled from the left.

## Background

**A segment tree over the rows**, storing for each range the **most free seats** in any one row and the **total free
seats**.

- `gather` walks down the tree to the first row (no later than `maxRow`) with at least `k` free seats, skipping any range
  whose best row has too few.
- `scatter` first checks the total of rows `0..maxRow`. If it is enough, it fills rows one by one from the first row
  that is not full yet. Each row becomes full at most once, so over all calls this is cheap.

## Approaches

### 1. A segment tree over rows stores the most free seats and the total free seats in each range; gather walks down to the first row with enough free seats; scatter checks the total, then fills rows from the first non-full one

**Complexity.** O(log n) per gather; amortised O(log n) per scatter.

<!-- code: segment_tree_seats -->

## The general form

*"The first position with enough room" and "total room in a prefix": a segment tree storing max and sum.*

- 2286 Booking Concert Tickets in Groups.
- 307 Range Sum Query - Mutable.

## Edge cases

- Not enough room in the allowed rows.
- A gather that has to skip a nearly full row.

## Related problems

- 307.
