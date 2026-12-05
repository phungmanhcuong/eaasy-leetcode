## The task

There are `2n` numbers (at most 14). In operation `i` (from 1 to `n`), pick two unused numbers `x` and `y` and
score `i · gcd(x, y)`. Return the best total score.

## Background

**Which numbers are used is all that matters.** A bitmask of 14 bits (16,384 states) says which numbers are
already paired. The number of the next operation follows from it: `(used numbers) / 2 + 1`.

**DP over the mask.** From each state, try every pair of unused numbers. Precompute all gcds once.

**Why not greedy?** Saving a big gcd for a later, more heavily weighted operation can be better, so the order
matters.

**Related bitmask DPs:** 1681, 1879, 1947.

## Approaches

### 1. dp[used] = best score after pairing the numbers in `used`; the next operation number is (pairs so far) + 1; try every pair of unused numbers

**Complexity.** O(2^(2n) · (2n)²) time, O(2^(2n)) space.

<!-- code: mask_dp_pairs -->

## The general form

*Pair up a small set of items with order-dependent scores: bitmask DP over "already used".*

- 1799 Maximize Score After N Operations.
- 1681 Minimum Incompatibility.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- One pair.
- Equal numbers.

## Related problems

- 1681, 1879.
