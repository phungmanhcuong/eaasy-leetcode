## The task

Tasks are done one after another, starting at time 0. Each log says who did a task and when it ended. Return the id of the
employee with the longest single task (the smallest id on ties).

## Background

**Each task starts when the previous one ends.** Its length is its end minus the previous end. Keep the longest, breaking
ties by the smaller id.

## Approaches

### 1. Each task lasts from the previous task's end to its own end; keep the longest one, with the smallest employee id on ties

**Complexity.** O(m).

<!-- code: longest_task -->

## The general form

*Lengths from end times: subtract the previous end.*

- 2432 The Employee That Worked on the Longest Task.
- 495 Teemo Attacking.

## Edge cases

- Ties in length.

## Related problems

- 495.
