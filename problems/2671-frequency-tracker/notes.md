## The task

Design a tracker with three actions: add a number, delete one copy of a number, and ask "does any number appear exactly
`frequency` times?"

## Background

**Two maps.**

- One map counts how often each number appears.
- A second map counts how many numbers have each frequency.

When a number's count goes from 2 to 3, it leaves the "2" group and joins the "3" group. So every action is O(1), and the
question is a single lookup in the second map.

## Approaches

### 1. Keep how often each number appears, and how many numbers have each frequency; adding or deleting a number moves it from one frequency to the next

**Complexity.** O(1) per call.

<!-- code: two_maps -->

## The general form

*"Does anything have count k?": keep a count of the counts.*

- 2671 Frequency Tracker.
- 1224 Maximum Equal Frequency.

## Edge cases

- Deleting a number that is not there (nothing changes).

## Related problems

- 1224.
