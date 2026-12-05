## The task

Tiles form a circle. A group of `k` neighbouring tiles is *alternating* if every two neighbours in it have different colours. Count the
alternating groups (one for each starting tile).

## Background

**Unroll the circle.** Walk the tiles once, then `k − 1` more to cover groups that wrap past the end. Each window of `k` tiles ending at
position `i` (for `i` from `k − 1` to `n + k − 2`) is one group, and each group is counted exactly once.

**Run length.** Keep how many tiles in a row alternate up to `i`. The window ending at `i` is alternating when that run is at least `k`.

## Approaches

### 1. Walk around the circle once plus k - 1 extra tiles, keeping the length of the current alternating run; every time the run is at least k at a tile that ends a window, count one group

**Complexity.** O(n + k).

<!-- code: run_over_circle -->

## The general form

*Windows on a circle: walk `n + k − 1` positions with `% n`.*

- 3208 Alternating Groups II.
- 3206 Alternating Groups I.

## Edge cases

- `k = n` (the whole circle, counted once per start).

## Related problems

- 3206.
