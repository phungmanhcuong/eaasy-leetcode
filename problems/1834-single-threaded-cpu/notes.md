## The task

Tasks `[arrival time, processing time]` go to one CPU. When it is free, it picks the waiting task with the
shortest processing time (the smaller index on ties) and runs it to the end. Return the order in which tasks run.

## Background

**Simulate with a clock.** Sort the tasks by arrival. When the CPU is free:

1. add every task that has arrived by now to a min-heap ordered by `(processing time, index)`;
2. if nothing is waiting, jump the clock to the next arrival (the CPU is idle);
3. run the top task and move the clock forward by its processing time.

**Use 64-bit time**: the clock can pass 2³¹.

**Related:** 1701 (one server, first come first served), 1882 (several servers).

## Approaches

### 1. Sort tasks by arrival; keep tasks that have arrived in a min-heap by (processing time, index); when the CPU is free take the top, or jump the clock to the next arrival if nothing is waiting

**Complexity.** O(n log n) time, O(n) space.

<!-- code: ready_heap -->

## The general form

*Scheduling jobs as they arrive: sort by arrival, keep the ready jobs in a heap by priority, move a clock.*

- 1834 Single-Threaded CPU.
- 1882 Process Tasks Using Servers.
- 1701 Average Waiting Time.

## Edge cases

- The CPU idle between tasks.
- Several tasks with the same length (smaller index first).

## Related problems

- 1882, 1701.
