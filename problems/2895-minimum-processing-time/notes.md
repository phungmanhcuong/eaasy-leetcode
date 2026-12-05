## The task

Each processor has 4 cores and becomes free at `processorTime[i]`. Each core runs one task. Assign all `4n` tasks so that the
time when everything is done is as early as possible.

## Background

**Pair early with long.** A processor's 4 tasks all start when it is free, so it finishes at (free time) + (its longest task).
Give the 4 longest tasks to the processor that is free first, the next 4 to the next one, and so on. Swapping any two tasks
against this order can only make some finish time later.

## Approaches

### 1. Each processor has 4 cores; give the 4 longest tasks to the processor that is free first, the next 4 to the next one, and so on; the answer is the latest finishing time

**Complexity.** O(n log n).

<!-- code: early_gets_long -->

## The general form

*Minimise the latest finish: sort one side up and the other side down, and pair them.*

- 2895 Minimum Processing Time.
- 1877 Minimize Maximum Pair Sum in Array.

## Edge cases

- Equal free times.

## Related problems

- 1877.
