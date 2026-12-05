## The task

A taxi drives from point 1 to point `n` and never turns back. A ride `[start, end, tip]` earns `end − start + tip`;
the taxi carries one passenger at a time. Return the most money it can earn.

## Background

**DP over the points.** `best[p]` = the most money when arriving at point `p`. Either nothing ends at `p`
(`best[p − 1]`), or some ride ends here: `best[start] + earnings`. A new ride may start at the very point where
the last one ended.

The points go up to 10⁵, so a loop over them is fine. (Sorting rides by end and binary searching also works, like
[problem 1235](../1235-maximum-profit-in-job-scheduling/README.md).)

## Approaches

### 1. best[p] = most money on arriving at point p; best[p] = best[p - 1], or for each ride ending at p, best[start] + earnings

**Complexity.** O(n + rides).

<!-- code: dp_by_end_point -->

## The general form

*Weighted non-overlapping intervals on a short line: DP over the points.*

- 2008 Maximum Earnings From Taxi.
- 1235 Maximum Profit in Job Scheduling.
- 1751 Maximum Number of Events That Can Be Attended II.

## Edge cases

- Rides that touch (end = next start).

## Related problems

- 1235, 1751.
