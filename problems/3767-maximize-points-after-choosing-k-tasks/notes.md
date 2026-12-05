## The task

Every task is done with technique 1 or technique 2, earning `technique1[i]` or `technique2[i]` points. At least `k` tasks must use technique 1. Return
the most points.

## Background

**Start with the best choice for each task.** If at least `k` tasks already use technique 1, that is the answer.

**Otherwise switch the cheapest.** Each task on technique 2 costs `technique2[i] − technique1[i]` points to switch. Switch the cheapest ones until `k`
tasks use technique 1.

## Approaches

### 1. Give each task its better technique first; if fewer than k tasks use technique 1, switch the tasks that lose the least by changing to technique 1

**Complexity.** O(n log n).

<!-- code: best_then_fix -->

## The general form

*"At least k of one kind": take the best per item, then fix the shortfall with the cheapest switches.*

- 3767 Maximize Points After Choosing K Tasks.
- 1029 Two City Scheduling.

## Edge cases

- `k = 0`.

## Related problems

- 1029.
