## The task

Like [problem 3546](../3546-equal-sum-grid-partition-i/README.md), but after the cut you may also remove one cell from one of the two parts, as
long as that part stays in one connected piece. Can the two sums be made equal?

## Background

**Which cell to remove?** After a cut, if the sums differ by `d`, the bigger part must lose a cell worth exactly `d`.

**Will the part stay in one piece?**

- A part at least 2 rows tall and 2 columns wide stays connected after losing any one cell.
- A single row (or single column) only stays connected if the removed cell is at one of its two ends.
- A single cell cannot lose its only cell.

**Fast lookups.** Move the cut down one row at a time, keeping a count of the values in the top part and in the bottom part. Vertical cuts are the
same after turning the grid on its side.

## Approaches

### 1. Try every horizontal cut (and every vertical one, by turning the grid); if the sums differ by d, the bigger part must lose one cell worth exactly d and stay in one piece; a part at least 2 wide and 2 tall stays in one piece after losing any cell, while a single row or column may only lose an end cell; value counts kept for the top and bottom parts answer 'is there such a cell'

**Complexity.** O(m · n).

<!-- code: cut_then_remove_one -->

## The general form

*"Cut, then fix the difference with one change": running sums plus a count map to look up the needed value.*

- 3548 Equal Sum Grid Partition II.
- 3546 Equal Sum Grid Partition I.

## Edge cases

- A part that is one row or one column.
- A part that is a single cell.

## Related problems

- 3546.
