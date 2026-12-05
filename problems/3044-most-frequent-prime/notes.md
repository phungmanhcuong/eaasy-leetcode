## The task

From any cell, walk in a straight line in one of 8 directions, reading the digits as a number as you go. Among all such numbers above 10
that are prime, return the one that appears most often (the larger one on ties), or −1.

## Background

**Just try everything.** The grid is at most 6 × 6, so the walks are short and the numbers have at most 6 digits. Build each number digit
by digit, test it for being prime, and count it.

## Approaches

### 1. From every cell, walk in each of the 8 directions, building the number digit by digit; count each number above 10 that is prime; return the most frequent, preferring the larger on ties

**Complexity.** O(m · n · max(m, n) · √V).

<!-- code: eight_directions -->

## The general form

*Read numbers along lines in a small grid: walk each direction, build the number digit by digit.*

- 3044 Most Frequent Prime.
- 2761 Prime Pairs With Target Sum.

## Edge cases

- A 1 × 1 grid (no number above 10: −1).

## Related problems

- 2761.
