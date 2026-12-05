## The task

Given two times `HH:MM:SS` on the same day (the second not earlier), return the number of seconds between them.

## Background

**Convert, then subtract.** Seconds since midnight = `hours · 3600 + minutes · 60 + seconds`.

## Approaches

### 1. Turn each time into seconds since midnight (hours * 3600 + minutes * 60 + seconds) and subtract

**Complexity.** O(1).

<!-- code: to_seconds -->

## The general form

*Time differences: convert to one unit first.*

- 3986 Number of Elapsed Seconds Between Two Times.
- 1736 Latest Time by Replacing Hidden Digits.

## Edge cases

- Equal times (0).

## Related problems

- 2224.
