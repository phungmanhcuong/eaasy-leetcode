## The task

Tasks are labelled with letters; each takes one time unit. Two tasks **of the same type** must be separated by
at least `n` time units (the CPU may idle). Return the minimum total time to finish all tasks.

## Background

**The most frequent task dictates the schedule.** Suppose the largest count is `max`, for task A. Its copies
must be at least `n + 1` slots apart, which creates a **frame**:

```text
A _ _ | A _ _ | A _ _ | A               (n = 2, max = 4)
└ round ┘
```

`max − 1` rounds of length `n + 1`, followed by the last A: `(max − 1)·(n + 1) + 1` slots. If several task
types are tied for the maximum, each needs a slot in the final partial round:

```text
frame = (max − 1) · (n + 1) + (number of types with count max)
```

**Everything else fits into the gaps.** Other tasks have fewer copies, so their copies can be dealt out one per
round into the empty slots without ever violating the cooldown. Two cases:

- the gaps suffice: the schedule has length `frame`, with some idle slots;
- there are **more tasks than gaps**: the rounds are simply made longer (extra tasks are inserted into the
  rounds, which only increases the distance between equal tasks). Then no idle slot is needed and the length
  is the number of tasks.

```text
answer = max( frame, number of tasks )
```

**The greedy behind it,** and the simulation that needs no formula: at every time unit run the **available**
task type with the **most copies remaining** (a max-heap), and park it in a queue until its cooldown ends.
Running the most frequent type whenever possible keeps the long chains from piling up at the end. The
simulation costs O(result · log 26) and generalises to variants where the formula does not (different
durations, priorities).

**The method.** *Let the scarcest resource or the most demanding item fix a skeleton, then show that the rest
fits* is a recurring way to obtain closed forms for scheduling and rearrangement problems (767 Reorganize
String: possible iff `max ≤ ⌈len / 2⌉`; 1054 Distant Barcodes; 358 Rearrange String k Distance Apart).

## Approaches

### 1. The most frequent task builds a frame of (max - 1) * (n + 1) slots; the answer is max(frame + ties, number of tasks)

**Complexity.** O(number of tasks) to count; O(1) space.

**Choose it when** asked this question and you can give the frame argument.

<!-- code: frame_formula -->

### 2. Simulate: always run the available task with the most remaining copies

**Complexity.** O(result · log 26) time.

**Choose it when** the schedule itself is wanted, or the rules are more complicated.

<!-- code: heap_simulation -->

## The general form

*Arrange items so that equal ones are at least a given distance apart:*

| Problem | Asked for | Tool |
|---|---|---|
| 621 Task Scheduler | minimal length with idles | frame formula / heap simulation |
| 767 Reorganize String | any arrangement with no equal neighbours | heap, or fill even positions with the most frequent |
| 358 Rearrange String k Distance Apart | arrangement with distance k | heap + cooldown queue |
| 1054 Distant Barcodes | arrangement, guaranteed to exist | fill alternate positions |
| 2365 Task Scheduler II | fixed order, minimal days | last-day map |

## Edge cases

- `n = 0` (no constraint: the number of tasks).
- A single task type (all gaps idle).
- Several types tied for the maximum count.
- So many different tasks that no idle time is needed.

## Related problems

- 767 Reorganize String, 358 Rearrange String k Distance Apart, 1054 Distant Barcodes, 2365.
