## The task

Attacks happen at the given (non-decreasing) times. Each attack poisons the target for `duration` seconds,
starting at the attack; a new attack **resets** the timer instead of adding to it. Return the total number of
poisoned seconds.

## Background

**The total length of a union of intervals.** Attack `t` covers the half-open interval `[t, t + duration)`. All
intervals have the **same length** and arrive **sorted by start**, which reduces the general "merge intervals"
(problem 56) to one line per attack.

**View 1: each attack contributes until it is interrupted.** The poison of attack `i` lasts `duration` seconds
unless attack `i + 1` arrives sooner; then it contributes only the gap between them, and the next attack takes
over. So the contribution is

```text
min(duration, t[i+1] − t[i])
```

and the last attack contributes the full `duration`.

**View 2: count only new seconds.** Keep `poisonedUntil`, the end of the covered time so far. A new attack adds
the part of its interval that lies beyond that point: `(t + duration) − max(t, poisonedUntil)`.

Both are the same computation; the second is the general merge-intervals scan specialised to equal lengths, and
it carries over to intervals of different lengths by replacing the assignment with a `max`.

**Half-open intervals** make the arithmetic exact: `[1, 3)` and `[3, 5)` touch without overlapping, and their
lengths add up to 4 without any ±1 corrections.

## Approaches

### 1. Each attack adds min(duration, gap to the next attack)

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: cap_by_next_attack -->

### 2. Keep the time until which the poison lasts; add only the part beyond it

**Complexity.** O(n) time, O(1) space.

**Choose it when** you want the form that generalises to intervals of different lengths.

<!-- code: track_poison_end -->

## The general form

See the interval table in [problem 435](../0435-non-overlapping-intervals/README.md). *Total covered length of
intervals sorted by start:*

- 495 Teemo Attacking (equal lengths).
- 56 Merge Intervals (produce the merged intervals).
- 1272 Remove Interval, 2158-style painting problems (count only newly covered parts).
- 836 / 223 Rectangle overlap and area (the 2-D version with inclusion-exclusion).
- 2848 Points That Intersect With Cars (small coordinates: mark and count).

## Edge cases

- A single attack.
- Attacks closer together than the duration.
- Poison ending exactly when the next attack arrives (no overlap, no gap).
- Repeated attack times.

## Related problems

- 56 Merge Intervals, 435 Non-overlapping Intervals, 252 Meeting Rooms, 1450.
