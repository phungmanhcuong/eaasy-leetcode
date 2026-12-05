## The task

Give each of the jobs (at most 12) to one of `k` workers. A worker's time is the sum of their jobs. Minimise
the largest worker time.

## Background

**Try assignments, but skip the ones that cannot matter.** Plain backtracking tries `k¹²` assignments, far too
many. Three simple rules make it fast:

1. **Biggest jobs first.** Big jobs fix the answer early, so bad branches are cut sooner.
2. **Equal loads are interchangeable.** If two workers have the same load, giving the job to either leads to
   the same result: try only one of them. In particular, try only **one** empty worker.
3. **Stop when it cannot beat the best.** If the current maximum is already at least the best answer found,
   give up on this branch.

**Other ways:** binary search on the answer with a "can it fit?" check, or a bitmask DP over the jobs
(`O(k · 3ⁿ)`).

**Related:** 698 (partition into k equal subsets), 473 (matchsticks to square), 2305.

## Approaches

### 1. Give jobs (largest first) to workers one by one; skip a worker whose load equals one already tried for this job, stop after trying one empty worker, and cut branches that cannot beat the best

**Complexity.** Exponential in the worst case, but fast for 12 jobs thanks to the pruning.

<!-- code: assign_with_pruning -->

## The general form

*Split items into k groups to minimise the largest group: backtracking with symmetry rules, or bitmask DP.*

- 1723 Find Minimum Time to Finish All Jobs.
- 698 Partition to K Equal Sum Subsets.
- 2305 Fair Distribution of Cookies.

## Edge cases

- One worker (the sum).
- As many workers as jobs (the largest job).

## Related problems

- 698, 2305.
