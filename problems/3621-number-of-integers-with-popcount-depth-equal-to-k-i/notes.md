## The task

Repeatedly replace `x` by the number of 1 bits in its binary form until it becomes 1. The number of steps is `x`'s *depth* (1 has depth 0). Count the
numbers from 1 to `n` with depth exactly `k`.

## Background

**One step down.** After one step, `x` becomes its bit count `c` (at most 50 or so). So `depth(x) = 1 + depth(c)` for `x > 1`.

**Count by bit count.** For every `c` with depth `k − 1`, count the numbers up to `n` with exactly `c` set bits. Walk `n`'s bits from the top: at
each 1 bit, put a 0 there instead, and any choice of the remaining bits below is smaller than `n` (a binomial coefficient).

**One exception.** For `k = 1`, the number 1 has bit count 1 (depth 0) but its own depth is 0, so remove it.

## Approaches

### 1. A number's depth is 1 + the depth of its bit count (and 1 has depth 0), so for each bit count c whose depth is k - 1, count the numbers up to n with exactly c set bits (combinatorics on n's bits); k = 1 must leave out the number 1 itself

**Complexity.** O(log² n).

<!-- code: numbers_with_c_bits -->

## The general form

*"How many numbers up to n have exactly c set bits": walk n's bits and add binomial coefficients.*

- 3621 Number of Integers With Popcount-Depth Equal to K I.
- 3624 Number of Integers With Popcount-Depth Equal to K II.

## Edge cases

- `k = 0` (only the number 1).
- `k = 1` (powers of two except 1).

## Related problems

- 3624, 600.
