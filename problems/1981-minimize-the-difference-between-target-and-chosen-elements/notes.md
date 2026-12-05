## The task

Pick one number from each row of the matrix. Make the sum as close as possible to `target`; return the smallest
`|sum − target|`.

## Background

**Track which sums are possible.** After each row, the set of reachable sums is "every old sum plus every number of
the row". Sums stay small (at most 70 · 70 = 4,900), so a yes/no table works.

**Prune the sums above the target.** Adding more rows only makes a sum bigger. So among sums already above the
target, only the **smallest** one can ever be the best answer; drop the rest. This keeps the set small.

## Approaches

### 1. Keep the set of sums reachable by picking one number per row; sums far above the target are never useful, so only the smallest sum above it is kept

**Complexity.** O(m · n · S) for `S` possible sums.

<!-- code: reachable_sums -->

## The general form

*"Which totals are reachable?": a set (or bitset) of sums, updated row by row; prune what can never help.*

- 1981 Minimize the Difference Between Target and Chosen Elements.
- 416 Partition Equal Subset Sum.
- 1755 Closest Subsequence Sum.

## Edge cases

- Every sum above the target.
- One row.

## Related problems

- 416, 1755.
