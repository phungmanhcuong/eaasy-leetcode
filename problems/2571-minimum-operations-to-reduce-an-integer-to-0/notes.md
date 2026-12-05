## The task

One operation adds or subtracts a power of 2. Return the fewest operations to bring `n` down to 0.

## Background

**Work from the lowest bit up.**

- A lone 1 (the next bit is 0): subtract it, one step.
- A run of two or more 1s: adding 1 at the bottom turns the whole run into 0s and carries a single 1 upwards. One step
  instead of one per bit.
- 0 bits cost nothing; just move on.

## Approaches

### 1. Look at the lowest bits: a single 1 is cleared by subtracting it (1 step); a run of two or more 1s is cleared by adding 1 at its bottom, which carries it into one higher 1 (1 step); zeros are free

**Complexity.** O(log n).

<!-- code: runs_of_ones -->

## The general form

*Signed powers of 2: a run of 1s is cheaper to clear with one carry than bit by bit.*

- 2571 Minimum Operations to Reduce an Integer to 0.
- 397 Integer Replacement.

## Edge cases

- A power of 2 (1 step).

## Related problems

- 397.
