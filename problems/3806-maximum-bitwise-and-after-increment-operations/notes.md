## The task

You may add 1 to numbers, at most `k` times in total. Then pick `m` numbers. Return the largest possible bitwise AND of the picked numbers.

## Background

**Highest bits first.** A higher bit is worth more than all lower bits together, so build the answer from the top bit down, keeping each bit if it
can still be reached together with the bits already kept.

**Testing a set of wanted bits.** For each number, find the smallest value at or above it that contains all wanted bits. If the highest wanted bit it
is missing is `p`, set bit `p`, clear everything below, and add the wanted lower bits back. The `m` cheapest numbers must fit within `k`.

## Approaches

### 1. Build the answer from the highest bit down; to test adding a bit, find for each number the cost to raise it to the smallest value containing all wanted bits, and check that the m cheapest costs fit in k

**Complexity.** O(31 · n log n).

<!-- code: bits_from_the_top -->

## The general form

*Maximise a bitwise result: decide bits from the top, checking each with a greedy cost.*

- 3806 Maximum Bitwise AND After Increment Operations.
- 2897 Apply Operations on Array to Maximize Sum of Squares.

## Edge cases

- `m = 1` (a single number raised).

## Related problems

- 2897.
