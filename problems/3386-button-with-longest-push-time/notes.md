## The task

Each event is (button, time). A press lasts from the previous event's time to its own time (the first from time 0). Return the button with the
longest press; on a tie, the smaller button index.

## Background

**One pass.** Compute each press time and keep the best.

## Approaches

### 1. Each press lasts from the previous event's time to its own time (the first press from time 0); keep the longest, breaking ties by the smaller button index

**Complexity.** O(n).

<!-- code: longest_gap -->

## The general form

*Durations from timestamps: differences of neighbours.*

- 3386 Button with Longest Push Time.
- 1629 Slowest Key.

## Edge cases

- One event.

## Related problems

- 1629.
