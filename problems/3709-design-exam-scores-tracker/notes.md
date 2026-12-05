## The task

Record exam scores at increasing times, and answer "total score of exams taken between `startTime` and `endTime`".

## Background

**Times arrive sorted.** Keep the times and the running totals of the scores. A range total is the running total up to `endTime` minus the running
total before `startTime`; binary search finds both positions.

## Approaches

### 1. Records come in time order, so keep the times and running score totals in two lists; a range total is a difference of running totals found by binary search

**Complexity.** O(log n) per query.

<!-- code: times_and_prefix_sums -->

## The general form

*Append-only data with range sums: prefix sums plus binary search.*

- 3709 Design Exam Scores Tracker.
- 303 Range Sum Query - Immutable.

## Edge cases

- A range with no exams (0).

## Related problems

- 303.
