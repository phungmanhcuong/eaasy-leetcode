## The task

Change as few cells as possible so that every column has all-equal values and every two neighbouring columns have different values.
Values are digits 0 to 9.

## Background

**Choose one value per column.** Making column `c` all `v` costs (rows − how many cells already are `v`).

**DP from left to right.** `best[v]` is the cheapest total so far if the last column became `v`. The next column with value `v` adds its
cost to the best previous total with a **different** value. With 10 values that is 100 checks per column.

## Approaches

### 1. Every column becomes one value, and neighbouring columns must differ; for each column and value, the cost is the cells to change; best[c][v] = cost + the best previous column with a different value

**Complexity.** O(m · n + 100 n).

<!-- code: column_dp -->

## The general form

*Colour items in a row with "neighbours differ": DP over the last colour.*

- 3122 Minimum Number of Operations to Satisfy Conditions.
- 256 Paint House.

## Edge cases

- One column.

## Related problems

- 256.
