## The task

Each event has a start, an end (both included) and a value. Choose at most two events that do not overlap; maximise
the sum of their values.

## Background

**Fix the earlier event.** The second event must start strictly after the first one ends. Sort events by start time;
binary search finds the first event that starts late enough, and every event from there on is allowed.

**The best of "everything from there on"** is a suffix maximum, computed once from the right.

## Approaches

### 1. Sort events by start; keep the best value among events starting at or after each position (suffix maximum); for each event, binary search the first event that starts after it ends

**Complexity.** O(n log n).

<!-- code: sort_and_best_before -->

## The general form

*Pick two non-overlapping intervals: sort, binary search the next allowed one, use a suffix maximum.*

- 2054 Two Best Non-Overlapping Events.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- One event alone is best.
- An event starting exactly when another ends (they overlap).

## Related problems

- 1235.
