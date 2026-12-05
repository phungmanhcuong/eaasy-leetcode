## The task

Cities are joined by roads that take some minutes. Each city you visit (including the first and the last)
charges a fee. Travel from city 0 to city `n − 1` within `maxTime` minutes, paying as little as possible. Return
the cost, or −1.

## Background

**Two things matter: time and money.** Plain Dijkstra only tracks one of them. But `maxTime` is small (at most
1,000), so track both: `best[t][v]` = the cheapest fees to be in city `v` after exactly `t` minutes.

**Fill it minute by minute.** For each time `t` and each road, arriving over that road comes from `t − (road time)`.
Every road takes at least 1 minute, so earlier times are always done first.

**Size.** 1,000 minutes × 1,000 roads = 10⁶ steps.

## Approaches

### 1. best[t][v] = cheapest fees to stand in city v after exactly t minutes; fill t from 0 up, trying every road; answer the cheapest best[t][n-1] for t up to maxTime

**Complexity.** O(maxTime · E) time, O(maxTime · n) space.

<!-- code: dp_time_city -->

## The general form

*Cheapest path with a time limit: add time to the state.*

- 1928 Minimum Cost to Reach Destination in Time.
- 787 Cheapest Flights Within K Stops.

## Edge cases

- Too little time (−1).
- A cheaper path that takes longer.

## Related problems

- 787.
