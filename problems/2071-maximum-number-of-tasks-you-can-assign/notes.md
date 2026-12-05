## The task

Each task needs some strength; each worker has a strength and can do one task. There are `pills`, each adding
`strength` to one worker (at most one pill per worker). Return the most tasks that can be done.

## Background

**Binary search the number of tasks `k`.** If `k` tasks can be done, so can fewer. And for a fixed `k`, it is always
best to try the `k` **easiest** tasks with the `k` **strongest** workers.

**Checking a fixed `k` greedily.** Go through the chosen workers from weakest to strongest. Keep a deque of the tasks
this worker could do **with** a pill (tasks only join it, since workers get stronger).

- If the **easiest** open task needs no pill, the worker does it for free.
- Otherwise the worker must take a pill. Then give them the **hardest** task they can now reach: the easier tasks are
  better saved for the stronger workers that come later, who may do them without a pill.
- If nothing is open, or no pills are left, `k` is not possible.

## Approaches

### 1. Binary search how many tasks k can be done; check k by pairing the k easiest tasks with the k strongest workers: go from the weakest of those workers up; give a worker the easiest open task without a pill if possible, otherwise give a pill and the hardest task they can then do

**Complexity.** O(n log n + m log m + (n + m) log n).

<!-- code: search_and_greedy -->

## The general form

*"Most items that can be matched": binary search the count, check with a greedy over sorted items.*

- 2071 Maximum Number of Tasks You Can Assign.
- 826 Most Profit Assigning Work.

## Edge cases

- Pills that do not help.
- More workers than tasks.

## Related problems

- 826.
