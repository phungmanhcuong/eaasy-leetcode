## The task

Start from an array of zeros. One operation is either "add 1 to one element" or "double **every** element".
Return the fewest operations to reach `nums`.

## Background

**Look at the numbers in binary.** Building a number from 0 with "+1" and "×2" is like writing its bits from
left to right: "×2" shifts everything left, "+1" sets the new last bit.

- Each **1 bit** of each number needs its own "+1": that is the total count of 1 bits.
- **Doublings are shared**: one "×2" doubles every element at once. The number with the most bits needs
  `bits − 1` doublings, and the others can fit their bits into those same rounds.

So the answer is (total 1 bits) + (longest bit length − 1).

## Approaches

### 1. Each 1 bit of each number needs its own +1; the doublings are shared by all numbers, so only the longest number's bit length (minus 1) counts

**Complexity.** O(n · 32).

<!-- code: bits_and_doublings -->

## The general form

*Build numbers with "+1" and "×2": count 1 bits and the bit length.*

- 1558 Minimum Numbers of Function Calls to Make Target Array.
- 1342 Number of Steps to Reduce a Number to Zero.
- 991 Broken Calculator.

## Edge cases

- All zeros (0).
- A power of two (one "+1", then doublings).

## Related problems

- 1342, 991.
