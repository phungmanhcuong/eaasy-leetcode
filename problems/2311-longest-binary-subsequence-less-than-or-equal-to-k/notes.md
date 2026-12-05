## The task

Return the length of the longest subsequence of a binary string that, read as a binary number, is at most `k`. Leading
zeros are allowed.

## Background

**Keep every 0.** A 0 adds nothing to the value, whatever its place.

**Take 1s from the right.** A 1 near the right end adds little (`2⁰`, `2¹`, …), one further left adds much more. Going
from the right, take a 1 whenever the value stays at most `k`. Once a 1 does not fit, no 1 further left will fit either
(but 0s still do).

A subtle point: when a 1 is skipped, the bits kept to its right keep their places, because place values come from the
position in the original string read from the right, and we keep every 0 to the right as well.

## Approaches

### 1. Every 0 can be kept (it never adds value); then take 1s from the right end while the value stays at most k, since 1s further right add less

**Complexity.** O(n).

<!-- code: zeros_and_low_ones -->

## The general form

*Keep as many items as possible under a value limit: cheap items first (here: zeros, then low bits).*

- 2311 Longest Binary Subsequence Less Than or Equal to K.
- 1689 Partitioning Into Minimum Number Of Deci-Binary Numbers.

## Edge cases

- All zeros.
- A long string (only the last ~30 bits can be 1s).

## Related problems

- 1689.
