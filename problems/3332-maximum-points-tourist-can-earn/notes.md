## The task

A tourist spends `k` days among `n` cities, starting in any city. Each day they stay (score `stayScore[day][c]`) or move to another city
(score `travelScore[p][c]`). Return the top total score.

## Background

**DP by day.** Keep the best score so far for ending in each city. A new day: stay in city `c`, or arrive from any other city `p`.

## Approaches

### 1. best[c] = top score so far when the tourist is in city c; each day either stay (add stayScore) or move from any city p (add travelScore[p][c]); start anywhere with 0

**Complexity.** O(k · n²).

<!-- code: day_by_day -->

## The general form

*Choices day by day with a location: DP over (day, location).*

- 3332 Maximum Points Tourist Can Earn.
- 1824 Minimum Sideway Jumps.

## Edge cases

- One city (always stay).

## Related problems

- 1824.
