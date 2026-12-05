## The task

A subarray is *stable* if it is non-decreasing. For each query `[l, r]`, count the stable subarrays inside `nums[l..r]`.

## Background

**Count by the end.** A stable subarray ending at `j` may start anywhere in the non-decreasing run that contains `j`, from the run's start up to `j`.
Prefix sums of these counts answer "all ends in a range" quickly.

**The run that holds `l`** is cut by the query: its subarrays can only start at `l` or later, giving `1 + 2 + … + len` of them. Every later run lies
fully inside the query (up to `r`) and uses the prefix sums.

## Approaches

### 1. A non-decreasing subarray ending at j can start anywhere in j's run; precompute where each run starts and prefix sums of run lengths; in a query, the indexes in the run holding l only count back to l (a simple series), and the rest use the prefix sums

**Complexity.** O(n + q).

<!-- code: runs_and_prefix_sums -->

## The general form

*Count "good" subarrays inside many ranges: count by end position with prefix sums, and fix the first, cut-off block by hand.*

- 3748 Count Stable Subarrays.
- 2393 Count Strictly Increasing Subarrays (paid; not in this repo).

## Edge cases

- Equal neighbours (still non-decreasing).

## Related problems

- 3738.
