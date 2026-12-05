## The task

The length is a power of two. Repeat until one number is left: make a new array of half the length, where position `i`
gets the min of the pair `(2i, 2i + 1)` if `i` is even, and the max if `i` is odd.

## Background

**Simulate.** Each round halves the array, so the total work is `n + n/2 + n/4 + … < 2n`.

## Approaches

### 1. Build each new array from pairs: even positions take the min of their pair, odd positions the max; repeat until one number is left

**Complexity.** O(n).

<!-- code: halve_rounds -->

## The general form

*Tournament-style halving: simulate round by round.*

- 2293 Min Max Game.
- 1823 Find the Winner of the Circular Game.

## Edge cases

- One number.

## Related problems

- 1823.
