## The task

An employee works on days 1 to `days`. Meetings cover ranges of days (they may overlap). Count the days with no meeting.

## Background

**Merge the meetings.** Sort by start day. A meeting that starts after the current block ends begins a new block; otherwise it extends the
block. Add up the lengths of the blocks and subtract from `days`.

## Approaches

### 1. Sort the meetings by start and merge overlapping ones; add up the days the merged meetings cover and subtract from the total

**Complexity.** O(m log m).

<!-- code: merge_meetings -->

## The general form

See [problem 56](../0056-merge-intervals/README.md): covered length of overlapping intervals: sort and merge.

- 3169 Count Days Without Meetings.
- 56 Merge Intervals.

## Edge cases

- One meeting covers everything (0).

## Related problems

- 56.
