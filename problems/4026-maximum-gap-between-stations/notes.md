## The task

Assign each worker a station with the same letter, with station indices increasing in worker order. The gap is the largest jump between the stations
of two neighbouring workers. Return the largest possible gap.

## Background

**Stretch one gap.** To make the jump between workers `i − 1` and `i` as big as possible, push workers `0 .. i − 1` as far left as possible and workers
`i .. n − 1` as far right as possible. The leftmost matching gives the earliest station for each worker, and the rightmost matching gives the latest.
These two placements never conflict: the earliest station of worker `i − 1` is always before the latest station of worker `i`.

Try every gap and keep the largest `late[i] − early[i − 1]`.

## Approaches

### 1. Match the workers to stations as early as possible from the left and as late as possible from the right; the widest gap between workers i - 1 and i puts everyone before the gap as early as possible and everyone after it as late as possible

**Complexity.** O(n + m).

<!-- code: early_then_late -->

## The general form

*Subsequence matches with freedom: the leftmost and rightmost matchings bound every other matching.*

- 4026 Maximum Gap Between Stations.
- 3302 Find the Lexicographically Smallest Valid Sequence.

## Edge cases

- One worker (gap 0).

## Related problems

- 3983, 392.
