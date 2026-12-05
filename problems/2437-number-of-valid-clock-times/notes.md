## The task

A time "hh:mm" has some digits replaced by `?`. How many real times (00:00 to 23:59) could it be?

## Background

**Only 1440 times exist.** Check each one against the pattern.

## Approaches

### 1. Try all 1440 times of the day and count those that match the pattern (a '?' matches any digit)

**Complexity.** O(1440).

<!-- code: try_every_time -->

## The general form

*Few possible answers: test each one.*

- 2437 Number of Valid Clock Times.
- 1736 Latest Time by Replacing Hidden Digits.

## Edge cases

- All question marks (1440).

## Related problems

- 1736.
