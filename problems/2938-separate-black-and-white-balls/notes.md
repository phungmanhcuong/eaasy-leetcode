## The task

Black balls are `1`, white balls are `0`. One step swaps two neighbours. Return the fewest steps to move all black balls to the
right.

## Background

**Count the crossings.** In the end, every 0 is left of every 1. So each pair "1 before 0" must swap once, and one swap fixes
exactly one such pair. Count the pairs: walk once, and at every 0 add the number of 1s seen so far.

## Approaches

### 1. Each 0 must swap past every 1 that is to its left; walk once, counting the 1s seen, and add that count at every 0

**Complexity.** O(n).

<!-- code: count_ones_before -->

## The general form

*Fewest neighbour swaps to sort = the number of out-of-order pairs.*

- 2938 Separate Black and White Balls.
- 1703 Minimum Adjacent Swaps for K Consecutive Ones.

## Edge cases

- Already sorted (0).
- Results above 32 bits.

## Related problems

- 1703.
