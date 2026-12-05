## The task

A computer can run any number of tasks at once. Each task needs `duration` seconds (not necessarily in a row) within its
window `[start, end]`. Return the fewest seconds the computer must be on.

## Background

**Handle tasks by deadline.** For each task, count the seconds in its window that are already on: it can share them. If it
needs more, switch on the **latest** free seconds in its window. Later tasks end later, so seconds near the end of this
window are the most likely to be shared with them.

Times go up to 2,000, so a simple array of seconds is enough.

## Approaches

### 1. Sort tasks by end time; for each task, count the seconds already switched on in its window, and switch on any missing seconds as late as possible, so later tasks can share them

**Complexity.** O(n log n + n · T).

<!-- code: run_late -->

## The general form

*Cover requirements over intervals with shared resources: by deadline, place new resources as late as possible.*

- 2589 Minimum Time to Complete All Tasks.
- 757 Set Intersection Size At Least Two.

## Edge cases

- Tasks that do not overlap.

## Related problems

- 757.
