## The task

Each city has some power stations. A station powers every city within distance `r`. You may build `k` more stations
anywhere. Maximise the smallest power of any city.

## Background

**Binary search the target minimum power `P`.** If `P` is reachable, so is anything smaller.

**Checking one target greedily.** Go from left to right. When a city is short, it needs new stations within distance `r`.
The best place is as far **right** as possible (at city `i + r`), because cities to the left are already fine and the
station then also helps the most cities to come. A difference array tracks where the added power stops counting.

**Existing power** for each city is a window sum, from prefix sums.

## Approaches

### 1. Binary search the minimum power P; check it left to right: when a city is short of P, add the missing stations as far right as possible (at city + r) so they help the most later cities, tracking added power with a difference array

**Complexity.** O(n log(sum + k)).

<!-- code: search_min_power -->

## The general form

*Raise the weakest point by placing range-effects: greedy left to right, placing each effect as far right as it can reach.*

- 2528 Maximize the Minimum Powered City.
- 1871 Jump Game VII.

## Edge cases

- `k = 0`.
- `r = 0` (each station only powers its own city).

## Related problems

- 1871.
