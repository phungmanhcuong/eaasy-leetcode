## The task

In a 0/1 grid you can move only right or down, through 1s, from the top-left to the bottom-right. You may flip at most one
cell (not the two ends). Can you make the end unreachable?

## Background

**One flip is enough exactly when every path shares a cell** (other than the two ends). So the question is: are there two
paths with no cell in common?

**Find two paths that share no cell.** Search for a path, preferring "down" first, and erase every cell the search
touches. Then search again from the start. If the second search also reaches the end, there are two paths sharing no
middle cell, so one flip cannot cut both. If either search fails, the answer is yes.

The first path hugs the lower-left side, which leaves the most room for a second path on the upper-right side.

## Approaches

### 1. Find one path from the top-left to the bottom-right, erasing the cells it visits; then look for a second path; if either search fails, one flip (or none) disconnects the grid

**Complexity.** O(m · n).

<!-- code: two_dfs -->

## The general form

*"Can one removal cut every path?": look for two paths that share nothing.*

- 2556 Disconnect Path in a Binary Matrix by at Most One Flip.
- 1568 Minimum Number of Days to Disconnect Island.

## Edge cases

- Already disconnected.

## Related problems

- 1568.
