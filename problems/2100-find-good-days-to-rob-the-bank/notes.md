## The task

`security[i]` is the number of guards on day `i`. Day `i` is good for a robbery if, for the `time` days before it, the
number of guards never went up, and for the `time` days after it, it never went down. Return all good days.

## Background

**Count runs from both sides.** From the left, count how many days in a row (ending at `i`) the number did not go up.
From the right, count how many days in a row (starting at `i`) it did not go down. A day is good when both counts are
at least `time`.

## Approaches

### 1. Count, for each day, how many days in a row before it the guards did not go up, and how many days in a row after it they did not go down; a day is good when both counts are at least time

**Complexity.** O(n).

<!-- code: runs_both_sides -->

## The general form

*"Sorted for k steps on each side": run lengths from the left and from the right.*

- 2100 Find Good Days to Rob the Bank.
- 845 Longest Mountain in Array.

## Edge cases

- `time = 0` (every day).

## Related problems

- 845.
