## The task

The numbers are a permutation of 1 to `n`. Count the quadruplets `i < j < k < l` with
`nums[i] < nums[k] < nums[j] < nums[l]`.

## Background

**Build it up with one pass over the newest index.** For every `j`, keep `pairs[j]` = the number of `(i, k)` seen so far
that fit the pattern around `j` (`i < j < k` and `nums[i] < nums[k] < nums[j]`).

When a new index `x` arrives, look at each earlier `j`:

- if `nums[j] < nums[x]`, then `x` can be the `l` for every pair counted at `j`: add `pairs[j]` to the answer;
- otherwise `x` is a new `k` for `j`. Its partners `i` are the earlier indexes before `j` with a value below `nums[x]`; a
  running count while walking `j` from left to right gives exactly that.

The values are distinct, so there are no ties.

## Approaches

### 1. Walk k from left to right; for each earlier j, if nums[j] < nums[k] then k can be the l of every (i, j, k') counted for j so far; otherwise k is a new k for j, adding the number of earlier i with nums[i] < nums[k]

**Complexity.** O(n²) time, O(n) space.

<!-- code: pairs_per_j -->

## The general form

*Count patterns of 4 indexes: keep counts of partial patterns per index, extend them as new elements arrive.*

- 2552 Count Increasing Quadruplets.
- 1395 Count Number of Teams.

## Edge cases

- Sorted input (0).

## Related problems

- 1395.
