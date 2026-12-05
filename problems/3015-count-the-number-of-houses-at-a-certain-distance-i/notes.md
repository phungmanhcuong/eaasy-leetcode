## The task

Houses 1 to `n` stand on a street; neighbours are joined by a road, and there is one extra road between house `x` and house `y`. For
each `k`, count the ordered pairs of houses whose shortest distance is `k`.

## Background

**Only two ways to go.** Between houses `i` and `j`, either walk along the street (`|i − j|` steps), or walk to one end of the extra
road, take it, and walk on from the other end. Take the shorter one. With at most 100 houses, check every pair.

## Approaches

### 1. The houses are at most 100, so for every pair take the shorter of walking along the street and using the extra road from x to y; count ordered pairs by distance

**Complexity.** O(n²).

<!-- code: pair_distances -->

## The general form

*A path with one shortcut: distance = min(direct, via the shortcut in either direction).*

- 3015 Count the Number of Houses at a Certain Distance I.
- 1782 Count Pairs Of Nodes.

## Edge cases

- `x = y` (the extra road changes nothing).

## Related problems

- 1782.
