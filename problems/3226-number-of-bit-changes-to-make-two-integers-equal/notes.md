## The task

You may change any 1 bit of `n` into 0. Return the fewest changes to turn `n` into `k`, or −1.

## Background

**Bits can only be turned off.** So every 1 in `k` must already be a 1 in `n` (`n & k == k`). Then the changes are exactly the bits where they
differ.

## Approaches

### 1. You can only turn 1 bits into 0; so k must use only bits that n has, and the answer is how many bits differ

**Complexity.** O(1).

<!-- code: remove_ones -->

## The general form

*"Is A a subset of B?" in bits: `A & B == A`.*

- 3226 Number of Bit Changes to Make Two Integers Equal.
- 2220 Minimum Bit Flips to Convert Number.

## Edge cases

- Already equal (0).

## Related problems

- 2220.
