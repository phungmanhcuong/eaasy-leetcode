## The task

Sort a permutation using swaps of two neighbouring unlocked positions. You may also unlock up to `k` locked positions (each unlock counts as one
operation). Return the fewest operations, or −1.

## Background

**Swaps are fixed.** Every neighbour swap fixes exactly one out-of-order pair, so sorting always takes exactly (number of inversions) swaps.

**Which locks can stay?** A locked position never takes part in a swap, so no value can cross it. It can stay locked only if it already holds its final
value and the positions before it hold exactly the smaller values, so that nothing needs to cross. Every other locked position must be unlocked. If
there are more of those than `k`, sorting is impossible.

The answer is inversions + (locks that must go). Inversions are counted with a Fenwick tree.

## Approaches

### 1. Neighbour swaps needed to sort are the inversion count no matter what; a locked index blocks swaps, so it can stay locked only if it already holds its own value and everything before it holds exactly the smaller values; unlock every other locked index (if there are at most k of them)

**Complexity.** O(n log n).

<!-- code: count_bad_locks -->

## The general form

*Sorting with neighbour swaps: the cost is the inversion count; obstacles only decide whether it is possible.*

- 4099 Minimum Operations to Sort with Locked Indices.
- 1585 Check If String Is Transformable With Substring Sort Operations.

## Edge cases

- A locked position holding its own value, but with a bigger value before it (it must be unlocked).

## Related problems

- 315.
