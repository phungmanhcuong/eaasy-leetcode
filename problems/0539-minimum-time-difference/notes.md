## The task

Given a list of clock times in `"HH:MM"` format, return the smallest difference in minutes between any two of
them. The clock is circular: 23:59 and 00:00 are one minute apart.

## Background

**Normalise.** Convert each time to minutes since midnight (`HH·60 + MM`): the strings become integers in
`0 … 1439` and the problem is about points on a circle of circumference 1440.

**Closest pair on a line: sort, then look at neighbours** (problem 530). The minimum difference between any two
values is attained by two adjacent values in sorted order.

**On a circle there is one more pair of neighbours.** The largest and the smallest value are adjacent **across
midnight**: their distance is `first + 1440 − last`. Forgetting this pair is the standard error
(`["23:59", "00:00"]` must give 1, not 1439).

No further "circular distance" formula is needed: every other pair of sorted neighbours is closer directly than
the long way round.

**A bounded universe: buckets and the pigeonhole principle.** There are only 1440 distinct times.

- More than 1440 inputs → two are equal → the answer is 0 at once.
- Otherwise mark the times in an array of 1440 flags (a duplicate is detected while marking) and scan the flags
  in order: the times come out sorted without a comparison sort. O(n + 1440).

Both ideas (*the range is tiny, so count instead of sorting*; *more items than slots forces a collision*) are
worth checking for whenever values come from a small fixed domain: clock times, letters, digits, ages, scores.

## Approaches

### 1. Convert to minutes, sort, compare neighbours and the wrap-around pair

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sort_minutes -->

### 2. Mark the 1440 minutes of the day; scan them in order

**Complexity.** O(n + 1440) time, O(1440) space.

**Choose it when** the input is large (up to 2·10⁴ times here) or linear time is requested.

<!-- code: minute_buckets -->

## The general form

See [problem 530](../0530-minimum-absolute-difference-in-bst/README.md) (closest pair by adjacency in sorted
order). Circular versions and bounded domains:

- 539 Minimum Time Difference (circle of 1440 minutes).
- 1344 Angle Between Hands of a Clock, 2515 (circular distance `min(d, total − d)`).
- 1200 Minimum Absolute Difference, 164 Maximum Gap (line; buckets for the maximum gap).
- 217 Contains Duplicate, 1437 (pigeonhole or bounded-range shortcuts).

## Edge cases

- The same time twice (0).
- The closest pair straddling midnight.
- Exactly 12 hours apart (720 either way).
- Unsorted input.

## Related problems

- 530 Minimum Absolute Difference in BST, 1200 Minimum Absolute Difference, 164 Maximum Gap, 1344.
