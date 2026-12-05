## The task

A segment with no `1`s costs `flatCost`; otherwise it costs (length) · (number of `1`s) · `encCost`. Starting from the whole string, you may split any
even-length segment into two equal halves, as often as you like. Return the least total cost.

## Background

**Keep or halve.** A segment's best cost is the smaller of its own cost and, when its length is even, the best costs of its two halves added
together. Prefix counts of `1`s give any segment's count in O(1).

**Size of the work.** Each level of halving covers the string once, and there are at most log n levels.

## Approaches

### 1. The best cost of a segment is the smaller of its own cost and (if its length is even) the best costs of its two halves added; recurse with prefix counts of ones

**Complexity.** O(n log n) at worst (O(n) total segments in practice).

<!-- code: halve_or_keep -->

## The general form

*Repeated halving with a choice at each level: recursion over the halving tree.*

- 3864 Minimum Cost to Partition a Binary String.
- 2318 Number of Distinct Roll Sequences.

## Edge cases

- Odd length (no split possible).

## Related problems

- 241.
