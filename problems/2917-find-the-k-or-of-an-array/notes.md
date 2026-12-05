## The task

The *K-or* of an array has bit `b` set exactly when at least `k` numbers have bit `b` set. Return it.

## Background

**Count each bit.** For every bit position, count the numbers that have it, and keep the bit if the count is at least `k`.

## Approaches

### 1. For each bit position, count how many numbers have it; the bit is in the answer if at least k numbers have it

**Complexity.** O(31 n).

<!-- code: bit_votes -->

## The general form

*Rules per bit: count each bit position separately.*

- 2917 Find the K-or of an Array.
- 2275 Largest Combination With Bitwise AND Greater Than Zero.

## Edge cases

- `k = 1` (plain OR).
- `k = n` (plain AND).

## Related problems

- 2275.
