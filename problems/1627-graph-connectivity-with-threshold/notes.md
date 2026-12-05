## The task

Cities are numbered `1 … n`. Two cities are joined by a road when they share a divisor **greater than**
`threshold`. For each query, can the two cities reach each other (possibly through other cities)?

## Background

**Checking every pair of cities is too slow** (10⁴ cities, 10⁸ pairs).

**Join by divisor instead.** All multiples of some `z > threshold` share the divisor `z`, so they are all
connected with each other. Joining `z` with each of its multiples is enough to put them in one group. Do this
for every `z` above the threshold with union-find.

**Cost.** `n/z` multiples for each `z`, which adds up to about `n · log n` joins (the harmonic series).

Then each query is just "same group?".

**Related:** 952 (largest component by common factor), 2709.

## Approaches

### 1. For every z above the threshold, join z with all its multiples; two cities are connected when they end up in the same group

**Complexity.** O(n log n · α(n) + q) time, O(n) space.

<!-- code: union_multiples -->

## The general form

*Connections through shared divisors: for each divisor, union it with its multiples.*

- 1627 Graph Connectivity With Threshold.
- 952 Largest Component Size by Common Factor.
- 2709 Greatest Common Divisor Traversal.

## Edge cases

- `threshold = 0` (everything is connected through 1).
- A threshold so high that no roads exist.

## Related problems

- 952, 2709.
