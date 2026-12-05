## The task

Alice starts on stair 1 with `jump = 0`. Each move is either:

- go down one stair (not twice in a row, and not from stair 0), or
- go up `2^jump` stairs, then `jump` increases by 1.

Count the ways to end on stair `k` (any number of moves).

## Background

**Count by the number of up-jumps `j`.** The up-jumps add `1 + 2 + … + 2^(j−1) = 2^j − 1`. To end on `k`, the number of down-steps must be
`d = 1 + (2^j − 1) − k`.

**Where the downs go.** The `j` up-jumps make `j + 1` gaps (before, between, after). Downs cannot be next to each other, so each gap gets
at most one down: `C(j + 1, d)` ways.

Add over all `j`. Once `2^j` is far above `k`, `d` is too big, so about 32 values of `j` are enough.

## Approaches

### 1. After j up-jumps you have climbed 2^j - 1; so the number of down-steps is d = 2^j - k, and they can go in any of the j + 1 gaps, at most one per gap: C(j + 1, d) ways; add over j

**Complexity.** O(log k).

<!-- code: jumps_and_downs -->

## The general form

*Count move sequences: fix how many of the "big" moves happen, then place the small moves in the gaps.*

- 3154 Find Number of Ways to Reach the K-th Stair.
- 70 Climbing Stairs.

## Edge cases

- `k = 0` (you must end with a down-step).

## Related problems

- 70.
