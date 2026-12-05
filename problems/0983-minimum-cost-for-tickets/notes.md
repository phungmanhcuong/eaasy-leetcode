## The task

You travel on the given days of a year. Passes for 1, 7 and 30 consecutive days cost `costs[0]`, `costs[1]`,
`costs[2]`. Return the minimum cost that covers every travel day.

## Background

**DP over time: decide which pass covers the last day.** Let `cost[d]` be the minimum cost to cover all
travel days up to day `d`.

- If `d` is **not** a travel day: `cost[d] = cost[d − 1]`.
- If it is: the pass covering day `d` may be assumed to **end on day `d`** (shifting a pass later never
  uncovers earlier travel days that could not be handled otherwise... more precisely, an optimal solution
  exists in which the pass covering `d` ends at `d`), so

```text
cost[d] = min( cost[d − 1] + costs[0],  cost[d − 7] + costs[1],  cost[d − 30] + costs[2] )
```

with `cost` of a non-positive day equal to 0.

**Do not assume the prices are "sensible".** A 7-day pass may be cheaper than a 1-day pass; the `min` over
all three handles it without special cases.

**By travel index instead of by calendar day.** `cost[i]` = cheapest for the first `i` travel days. The
pass ending on `days[i]` covers travel days back to the first one later than `days[i] − 7` (or `− 30`). Those
boundaries only move forward: two pointers, O(n) regardless of the calendar's length. This version is the
one that scales when days are large numbers.

**Off-by-one to watch.** A 7-day pass ending on day `d` covers `d − 6 … d`: day `d − 7` is **not** covered
(`[1, 8]` needs two passes; `[1, 7]` needs one).

**The same shape**: 322 (coin change: `min` over a few look-backs), 91 (decode ways), 1235 (weighted job
scheduling: look-back by binary search), 2008.

## Approaches

### 1. DP over calendar days: on a travel day take the cheapest of a 1-, 7- or 30-day pass ending today

**Complexity.** O(D) time and space for last day `D ≤ 365`.

**Choose it when** asked this question.

<!-- code: dp_by_calendar_day -->

### 2. DP over the travel days with two pointers marking the first day covered by a 7-day and a 30-day pass

**Complexity.** O(n) time and space.

**Choose it when** the day numbers could be large.

<!-- code: dp_by_travel_index -->

## The general form

*Cover points on a line with intervals of a few fixed lengths at minimum cost: DP over the last point.*

- 983 Minimum Cost For Tickets.
- 322 Coin Change (look-backs by amount).
- 1235 Maximum Profit in Job Scheduling (look-back by binary search).
- 2189-style and 746 Min Cost Climbing Stairs (two look-backs).
- 1326 Minimum Number of Taps to Open to Water a Garden (interval cover).

## Edge cases

- A single travel day (the cheapest of the three passes).
- Longer passes cheaper than shorter ones.
- Days exactly 7 or 30 apart (not covered by one pass).
- Travel on day 365.

## Related problems

- 322 Coin Change, 1235, 746 Min Cost Climbing Stairs.
