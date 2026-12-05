## The task

The *distance* between two points is `(x1 XOR x2) + (y1 XOR y2)`. Count the pairs of points at distance exactly `k`.

## Background

**`k` is small** (at most 100). Split it as `k = a + b`. If the x part is `a`, the partner's x must be `x XOR a`; if the y part
is `b`, the partner's y must be `y XOR b`. XOR can be undone this way.

**Count with a map.** For each point, try all `k + 1` splits and look up how many earlier points sit exactly at the partner
position. Then add the point to the map.

## Approaches

### 1. k is at most 100, so try every split k = a + b; a partner of (x, y) must be (x XOR a, y XOR b); count earlier points with a map

**Complexity.** O(n · k).

<!-- code: try_each_split -->

## The general form

*"Pairs at distance k" with a small k: try every way to split k, then look up the partner.*

- 2857 Count Pairs of Points With Distance k.
- 1. Two Sum.

## Edge cases

- `k = 0` (equal points pair up).

## Related problems

- 1.
