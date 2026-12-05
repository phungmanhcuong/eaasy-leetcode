## The task

Return true if the binary form of `n` has exactly one place where two neighbouring bits are both 1.

## Background

**Shift and AND.** `n & (n >> 1)` has a 1 in each place where a bit of `n` and the bit above it are both 1. Count those 1s.

Three 1s in a row count as two pairs, so 7 (`111`) gives false.

## Approaches

### 1. n & (n >> 1) has a 1 exactly where two neighbouring bits of n are both 1; the answer is whether it has exactly one 1

**Complexity.** O(1).

<!-- code: and_with_shift -->

## The general form

*Patterns of neighbouring bits: combine the number with a shifted copy of itself.*

- 3950 Exactly One Consecutive Set Bits Pair.
- 693 Binary Number with Alternating Bits.

## Edge cases

- Three or more 1s in a row (more than one pair).

## Related problems

- 693.
