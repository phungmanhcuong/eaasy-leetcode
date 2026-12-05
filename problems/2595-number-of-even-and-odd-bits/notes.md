## The task

Count the 1-bits of `n` at even positions and at odd positions (position 0 is the lowest bit). Return `[even, odd]`.

## Background

**Walk the bits** from the lowest, keeping the position.

## Approaches

### 1. Walk the bits of n from the lowest; count the 1s at even positions and at odd positions separately

**Complexity.** O(log n).

<!-- code: count_bits -->

## The general form

*Bit questions: shift right one bit at a time.*

- 2595 Number of Even and Odd Bits.
- 191 Number of 1 Bits.

## Edge cases

- A power of 2.

## Related problems

- 191.
