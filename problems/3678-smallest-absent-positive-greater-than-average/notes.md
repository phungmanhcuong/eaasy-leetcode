## The task

Return the smallest positive whole number that is strictly greater than the average of `nums` and does not appear in `nums`.

## Background

**Start just above the average, then step up.** Compare `x · n > sum` to avoid fractions. Then skip numbers that appear in the array (at most `n` of
them).

## Approaches

### 1. Start at the smallest positive whole number above the average (x * n > sum) and move up until a number not in the array is found

**Complexity.** O(n).

<!-- code: first_free_above_average -->

## The general form

*"Smallest missing number above a bound": a set and a short upward scan.*

- 3678 Smallest Absent Positive Greater Than Average.
- 41 First Missing Positive.

## Edge cases

- A negative average (start at 1).

## Related problems

- 41.
