## The task

A 12-hour time `"HH:MM"` (from 00:00 to 11:59) has some digits replaced by `?`. Fill them in to get the latest valid time.

## Background

**Try every time.** There are only 720 of them. Go from 11:59 down and return the first one that matches the known digits.

## Approaches

### 1. There are only 720 times from 11:59 down to 00:00; try them from the latest and return the first one that fits the pattern

**Complexity.** O(1).

<!-- code: latest_first -->

## The general form

*Few possible answers: try them in order of preference.*

- 3114 Latest Time You Can Obtain After Replacing Characters.
- 1736 Latest Time by Replacing Hidden Digits.

## Edge cases

- All digits unknown (11:59).

## Related problems

- 1736.
