## The task

All numbers are powers of two. One operation splits a number `2ᵇ` into two copies of `2ᵇ⁻¹`. Return the fewest operations so
that some subsequence adds up to `target`, or −1.

## Background

**If the total is too small, it is impossible.** Splitting never changes the total. Otherwise it is always possible.

**Go through the bits of `target` from the lowest.** For each bit `b` that `target` needs:

- If we have a piece of size `2ᵇ`, use it.
- Otherwise take the nearest bigger piece `2ʲ` and halve it down to `2ᵇ`. That takes `j − b` operations and leaves one spare
  piece of each size from `2ᵇ` to `2ʲ⁻¹`.

**Small leftovers can still help.** Two unused pieces of size `2ᵇ` together act like one piece of `2ᵇ⁺¹` (no split needed,
we just use both). So after each bit, move half of the leftover count up to the next bit.

## Approaches

### 1. Count how many of each power of two we have; go from the lowest bit up: if target needs this bit, use a piece of this size, or else split the nearest bigger piece down (one operation per halving); leftover pieces pair up into the next bit

**Complexity.** O(n + 31²).

<!-- code: bit_greedy -->

## The general form

*Powers of two and a target sum: work bit by bit from the bottom, carrying leftovers up and splitting from above only when
needed.*

- 2835 Minimum Operations to Form Subsequence With Target Sum.
- 2571 Minimum Operations to Reduce an Integer to 0.

## Edge cases

- Total below `target` (−1).
- One huge piece split all the way down.

## Related problems

- 2571.
