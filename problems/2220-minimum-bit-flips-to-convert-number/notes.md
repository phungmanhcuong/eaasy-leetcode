## The task

One flip changes one bit of `start`. Return the fewest flips to turn `start` into `goal`.

## Background

**XOR marks the differences.** `start XOR goal` has a 1 exactly where the two numbers differ, and each such bit needs one
flip. Count the 1s.

## Approaches

### 1. The bits that must flip are the ones where start and goal differ: count the 1s in start XOR goal

**Complexity.** O(1).

<!-- code: xor_popcount -->

## The general form

See [problem 461](../0461-hamming-distance/README.md): differences between bit patterns = 1s in the XOR.

- 2220 Minimum Bit Flips to Convert Number.
- 461 Hamming Distance.

## Edge cases

- Equal numbers (0).

## Related problems

- 461.
