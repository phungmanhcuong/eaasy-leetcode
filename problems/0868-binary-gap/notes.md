## The task

Return the longest distance between two **adjacent 1 bits** in the binary representation of `n` (two 1s with
only 0s between them; the distance is the difference of their positions), or 0 if there are fewer than two 1s.

## Background

**Scan the bits, remember the last marker.** The standard bit loop: `n & 1` reads the lowest bit, `n >>= 1`
moves on, a counter tracks the position. Whenever a 1 is met, the gap to the previous 1 is a candidate; then
this position becomes the previous one.

"Largest gap between consecutive markers" is the one-variable scan that also solves 849 (seats), 1437 (ones at
least k apart) and the maximum distance between equal elements.

**Distance, not the count of zeros.** Positions 0 and 2 are at distance 2 (one zero between them); adjacent
ones are at distance 1.

**Alternatives.** Convert to a binary string and collect the indices of the 1s; or isolate the lowest set bit
repeatedly (`n & −n`, then clear it with `n &= n − 1`) and compare the positions.

## Approaches

### 1. Walk through the bits remembering the position of the previous 1

**Complexity.** O(log n) time, O(1) space.

<!-- code: scan_bits -->

### 2. The same on the binary string

**Complexity.** O(log n) time and space.

<!-- code: binary_string -->

## The general form

*Scan the bits of an integer with a running state:*

- 868 Binary Gap (previous 1).
- 693 Binary Number with Alternating Bits (previous bit).
- 191 Number of 1 Bits, 338 Counting Bits.
- 1437 Check If All 1's Are at Least Length K Places Away (the same scan on an array).
- 485 Max Consecutive Ones.

## Edge cases

- A single 1 bit (0).
- Adjacent ones (1).
- The gap between the highest and the lowest bit.

## Related problems

- 693 Binary Number with Alternating Bits, 191 Number of 1 Bits, 849.
