## The task

Choose as many numbers as possible such that their bitwise AND is greater than 0. Return how many.

## Background

**The AND is above 0 when some bit is set in every chosen number.** So for each bit, all the numbers that have that bit
can be chosen together. Count them per bit and take the largest count.

## Approaches

### 1. An AND is above 0 when all chosen numbers share some bit; for each bit, count the numbers that have it; the answer is the largest count

**Complexity.** O(24 · n).

<!-- code: count_bits -->

## The general form

*AND conditions: think one bit at a time.*

- 2275 Largest Combination With Bitwise AND Greater Than Zero.
- 191 Number of 1 Bits.

## Edge cases

- No two numbers share a bit (1).

## Related problems

- 191.
