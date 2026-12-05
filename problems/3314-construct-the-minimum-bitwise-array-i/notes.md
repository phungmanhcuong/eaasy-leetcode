## The task

For each prime `x`, find the smallest `a` with `a OR (a + 1) = x`, or −1.

## Background

**What `a OR (a + 1)` does.** Adding 1 flips the trailing 1s of `a` to 0 and its lowest 0 to 1. ORing with `a` keeps all of them: the result is
`a` with its lowest 0 bit turned on.

**Going backwards.** `x` ends in a block of 1s. Any `a` that works is `x` with one bit of that block turned off, and turning off the **top** bit
of the block gives the smallest `a`. An even `x` (only 2 here) has no block, so there is no answer.

## Approaches

### 1. a OR (a + 1) fills in the lowest 0 bit of a; so to get x, take x and clear the highest bit of its block of trailing 1s; x = 2 (no trailing 1s) has no answer

**Complexity.** O(n · log x).

<!-- code: trailing_ones -->

## The general form

*`a | (a + 1)` turns on the lowest 0 bit; `a & (a − 1)` turns off the lowest 1 bit.*

- 3314 Construct the Minimum Bitwise Array I.
- 3315 Construct the Minimum Bitwise Array II.

## Edge cases

- `x = 2` (−1).

## Related problems

- 3315.
