## The task

Servers have weights; task `j` arrives at second `j` and takes `tasks[j]` seconds. Each task goes to the free server
with the smallest weight (then the smallest index). If no server is free, the task waits for the first one to free
up. Return which server handles each task.

## Background

**Two heaps.** Free servers ordered by `(weight, index)`; busy servers ordered by the time they become free. Before
each task, move every server that has finished back to the free heap. If none is free, jump the clock to the
earliest finish time.

**Waiting tasks keep their order**: the clock never goes backwards, so a waiting task is assigned as soon as a
server frees up, before later tasks.

## Approaches

### 1. Keep free servers in a heap by (weight, index) and busy ones by (free time, weight, index); at second j free the finished servers; if none is free, jump to the earliest finish time

**Complexity.** O((n + m) log n).

<!-- code: free_and_busy -->

## The general form

*Assign jobs to machines over time: a heap of free machines by priority, a heap of busy ones by finish time.*

- 1882 Process Tasks Using Servers.
- 1606 Find Servers That Handled Most Number of Requests.
- 1834 Single-Threaded CPU.

## Edge cases

- All servers busy (the task waits).

## Related problems

- 1606, 1834.
