## The task

A single-threaded CPU runs `n` functions (ids `0 … n − 1`). A log lists, in chronological order, when each call
**started** (at the beginning of a time unit) and **ended** (at the end of a time unit), as
`"id:start|end:timestamp"`. Calls nest (including recursion). Return each function's **exclusive time**: the
time spent in it, not counting the calls it made.

## Background

**The log replays a call stack.** A `start` pushes a function; an `end` pops the one on top (logs are well
formed, so the id always matches). At any moment exactly one function is running: **the one on top of the
stack**. So the time between two consecutive log lines belongs to whatever was on top during that interval.

**Account for time interval by interval.** Keep `prev`, the moment since which the current top has been
running:

```text
start at t:   the top (if any) ran during [prev, t)      → + (t − prev);   push;  prev = t
end at t:     the top ran during [prev, t] inclusive      → + (t − prev + 1);  pop;  prev = t + 1
```

**The off-by-one is the whole difficulty.** Timestamps name time units. A start stamp `t` means "from the
beginning of unit `t`", an end stamp `t` means "until the **end** of unit `t`". So `start:0 … end:0` lasts one
unit, an ending call contributes `+ 1`, and the caller resumes at `t + 1`. Converting end stamps to the
half-open form (`t + 1`) makes every interval `[from, to)` and removes the special case.

**Why not compute durations per call and subtract the children?** That works too (push the start time, on `end`
compute the total and subtract it from the parent), but it needs per-frame bookkeeping. Charging each elapsed
interval to the top of the stack is simpler and handles recursion without thought.

This is how a sampling-free profiler attributes self time, and the same stack discipline as evaluating nested
brackets (problems 394, 726).

## Approaches

### 1. Simulate the call stack; between two log lines the function on top was running

**Complexity.** O(L) time for `L` log lines, O(depth) space.

<!-- code: call_stack -->

## The general form

*Replay a log of nested start/end events with a stack and attribute the time between events:*

- 636 Exclusive Time of Functions.
- 394 Decode String, 726 Number of Atoms (nested brackets with multipliers).
- 1598 Crawler Log Folder, 71 Simplify Path (depth of nesting from operations).
- 253 Meeting Rooms II, 732 My Calendar III (overlapping intervals that are **not** nested: sweep line
  instead of a stack).
- 2015 / 1229-style interval accounting.

## Edge cases

- A call that starts and ends in the same time unit (1 unit).
- Recursive calls of the same function.
- Gaps between top-level calls (idle time is charged to nobody).
- A child that starts in the same unit as its parent (the parent gets 0 for that part).

## Related problems

- 394 Decode String, 726 Number of Atoms, 20 Valid Parentheses, 1598 Crawler Log Folder.
