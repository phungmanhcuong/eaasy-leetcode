## The task

For each index `i`, find the shortest subarray starting at `i` whose bitwise OR equals the OR of everything from `i` to the
end.

## Background

**Each bit must be picked up somewhere.** The full OR from `i` has a bit exactly when some number at or after `i` has it.
To include that bit, the subarray must reach the **nearest** such number.

**Going from the right,** keep the nearest index of each of the 31 bits. The answer for `i` stretches to the farthest of
those nearest indexes (at least to `i` itself).

## Approaches

### 1. Going from the right, remember the nearest position of each bit; the smallest subarray starting at i must reach the farthest of those positions (for the bits that appear from i on)

**Complexity.** O(32 · n).

<!-- code: last_bit_positions -->

## The general form

*OR over ranges: think per bit; track where each bit last appeared.*

- 2411 Smallest Subarrays With Maximum Bitwise OR.
- 898 Bitwise ORs of Subarrays.

## Edge cases

- Zeros (length 1).

## Related problems

- 898.
