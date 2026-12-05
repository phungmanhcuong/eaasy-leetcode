## The task

Sort the numbers by how many 1s their binary form has (fewest first); break ties by the value itself.

## Background

**Sort by two keys.** The first key is the number of 1 bits (`Integer.bitCount`, `bin(x).count("1")`), the
second is the value.

**Counting 1 bits by hand.** `x & (x − 1)` removes the lowest 1 bit; count how many times you can do that
before `x` becomes 0.

**Related:** 191 (number of 1 bits), 338 (counting bits), 1636, 1122.

## Approaches

### 1. Sort by (number of 1 bits, value)

**Complexity.** O(n log n).

<!-- code: sort_by_bits -->

## The general form

*Sort by a computed key with a tie-break.*

- 1356 Sort Integers by The Number of 1 Bits.
- 1636 Sort Array by Increasing Frequency.
- 191 Number of 1 Bits.

## Edge cases

- Zero (no 1 bits).
- Ties (sorted by value).
- Duplicates.

## Related problems

- 191, 1636.
