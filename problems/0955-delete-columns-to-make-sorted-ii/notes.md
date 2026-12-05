## The task

Equal-length strings are written one per row. Delete the minimum number of **columns** so that the remaining
rows are in lexicographic (non-decreasing) order.

## Background

**Lexicographic order is decided column by column, left to right.** After keeping some columns, each pair of
adjacent rows is in one of two states:

- **resolved**: some kept column already made the upper row strictly smaller. Whatever follows cannot change
  that;
- **tied**: equal on all kept columns so far. The next kept column must not put the upper row above the lower
  one.

**Greedy.** For each column from the left:

- if it has `upper > lower` for some **tied** pair, it **must** be deleted (keeping it would break the order
  no matter what comes later);
- otherwise **keep** it and mark as resolved every pair where it has `upper < lower`.

**Why keeping is always right.** A column that breaks nothing can only help: it may resolve pairs, which
relaxes the constraints on later columns. Deleting it gains nothing. So the forced deletions are exactly the
necessary ones.

**The subtle point.** A deleted column must not resolve any pair (case 6): update the flags only after
deciding to keep the column.

**Only adjacent rows** need tracking: the list is sorted iff every neighbouring pair is ordered.

Compare the three problems of the series in [problem 944](../0944-delete-columns-to-make-sorted/README.md).

## Approaches

### 1. Scan the columns left to right; keep a column unless it breaks a pair of adjacent rows that is still tied

**Complexity.** O(rows · columns) time, O(rows) space.

<!-- code: greedy_with_resolved_pairs -->

## The general form

*Greedy over positions with a set of constraints that become permanently satisfied:*

- 955 Delete Columns to Make Sorted II.
- 944 (columns independent), 960 (rows individually sorted: DP).
- 953 Verifying an Alien Dictionary (the same pairwise comparison, no deletions).
- 1727-style column decisions; 406 for multi-key orderings.

## Edge cases

- A single row (0).
- Equal rows (never resolved, never violated).
- A column that would resolve pairs but must be deleted.
- A column with descents only in already resolved pairs (kept).

## Related problems

- 944 Delete Columns to Make Sorted, 960 Delete Columns to Make Sorted III, 953.
