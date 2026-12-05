## The task

Using swaps of neighbours, arrange the array as: numbers below `a`, then numbers from `a` to `b`, then numbers above `b`. Return the fewest swaps,
modulo 10⁹ + 7.

## Background

**Only the three labels matter.** Label each number low, middle or high. Keeping the original order inside each group is never worse.

**Swaps = wrong-order pairs.** A neighbour swap fixes at most one pair that is in the wrong order (for example, a high number before a low one), and
sorting fixes them all. So the answer is the number of such pairs. Walking left to right with counts of the middle and high numbers seen so far counts
them in one pass. There can be about 5 · 10⁹ pairs, so use 64-bit integers before the modulo.

## Approaches

### 1. Label each number low (< a), middle (a..b) or high (> b); the fewest neighbour swaps that sort the labels equals the number of pairs that are in the wrong order, which one pass counts with running totals

**Complexity.** O(n).

<!-- code: count_label_inversions -->

## The general form

*Fewest neighbour swaps to sort = number of inversions; with few distinct labels, count them with running totals.*

- 3994 Minimum Adjacent Swaps to Partition Array.
- 2340 Minimum Adjacent Swaps to Make a Valid Array.

## Edge cases

- Already in order (0).

## Related problems

- 2340.
