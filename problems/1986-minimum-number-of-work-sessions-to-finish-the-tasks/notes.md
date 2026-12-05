## The task

Tasks (at most 14) each take some hours, and a work session lasts at most `sessionTime` hours. A task must be done
inside one session. Return the fewest sessions.

## Background

**State = which tasks are done.** For each set of finished tasks (a bitmask), keep the best pair
`(sessions used, hours used in the current session)`: fewer sessions first, then less time used in the last one
(more room left).

**Adding a task:** if it fits in the current session, add its time; otherwise open a new session with it.

**Why this pair is enough.** Fewer sessions is always better; with equal sessions, more free room in the current
session is always at least as good.

**Related:** 1723 (jobs on workers), 1655, 2305.

## Approaches

### 1. For every set of finished tasks keep the best (sessions used, time in the last session); add tasks one at a time, opening a new session when the current one would overflow

**Complexity.** O(2ⁿ · n).

<!-- code: mask_sessions -->

## The general form

*Pack small items into bins: bitmask DP over done items, keeping (bins used, room in the current bin).*

- 1986 Minimum Number of Work Sessions to Finish the Tasks.
- 1723 Find Minimum Time to Finish All Jobs.
- 698 Partition to K Equal Sum Subsets.

## Edge cases

- Everything fits in one session.
- Every task needs its own session.

## Related problems

- 1723, 698.
