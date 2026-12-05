## The task

An event runs from time 0 to `eventTime`, with meetings that do not overlap. You may move up to `k` meetings, keeping their length and their
order. Return the longest stretch of free time you can make.

## Background

**Look at the gaps.** With `n` meetings there are `n + 1` gaps (before the first, between each pair, after the last).

**Moving meetings merges gaps.** Sliding `k` neighbouring meetings to one side pushes their gaps together. So `k + 1` neighbouring gaps become
one free stretch. The answer is the largest sum of `k + 1` neighbouring gaps: a sliding window.

## Approaches

### 1. Moving k meetings (keeping their order) can push the free time between them together, so k + 1 neighbouring gaps merge into one; the answer is the largest sum of k + 1 neighbouring gaps

**Complexity.** O(n).

<!-- code: merge_k_plus_one_gaps -->

## The general form

*Rescheduling in order: think in gaps, and moving `k` items joins `k + 1` gaps.*

- 3439 Reschedule Meetings for Maximum Free Time I.
- 3440 Reschedule Meetings for Maximum Free Time II.

## Edge cases

- No free time at all (0).
- `k` at least the number of meetings.

## Related problems

- 3440.
