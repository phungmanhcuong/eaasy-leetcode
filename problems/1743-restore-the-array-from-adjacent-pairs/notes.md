## The task

An array of distinct numbers was lost, but every pair of neighbours `[a, b]` is known (in any order). Rebuild
the array (either direction is fine).

## Background

**The array is a path.** Every number has two neighbours, except the two ends, which have one.

**Start at an end and walk.** Find a number with only one neighbour. Then repeatedly step to the neighbour you
did not just come from.

**Checking.** The array can be returned in either direction: the tests check that every neighbour pair is
right.

## Approaches

### 1. Build neighbour lists; an end of the array has only one neighbour; start there and keep stepping to the neighbour you did not come from

**Complexity.** O(n) time and space.

<!-- code: start_at_an_end -->

## The general form

*Rebuild a chain from its links: start at an end (one link) and follow the links.*

- 1743 Restore the Array From Adjacent Pairs.
- 1436 Destination City.

## Edge cases

- Two numbers.
- Negative numbers.

## Related problems

- 1436.
