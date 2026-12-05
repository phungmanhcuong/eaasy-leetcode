## The task

Split the array into consecutive blocks so that the blocks' XORs go `target1, target2, target1, …`. Count the ways, modulo 10⁹ + 7.

## Background

**Blocks from prefix XORs.** A block from `j + 1` to `i` has XOR `prefix[i] ^ prefix[j]`.

**Count by the number of blocks so far.** If the blocks so far are even in number, the next must be `target1`; if odd, `target2`. Keep two maps from a
prefix XOR to the number of ways to have cut there with an even or odd count. At position `i`, a block ending here with XOR `target1` comes from a cut
with prefix `prefix[i] ^ target1` and an even count, and similarly for `target2`.

## Approaches

### 1. A block (j, i] has XOR prefix[i] ^ prefix[j]; count partitions ending at i with an odd or even number of blocks, looking up earlier prefixes with the needed XOR in two maps (one per parity)

**Complexity.** O(n).

<!-- code: xor_partition_counts -->

## The general form

*Count partitions with a rule on each block: DP over cut points, with maps keyed by prefix values.*

- 3811 Number of Alternating XOR Partitions.
- 1712 Ways to Split Array Into Three Subarrays.

## Edge cases

- No valid partition (0).

## Related problems

- 1442.
