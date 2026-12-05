## The task

The numbers are all different. Rearrange them so that no number is the average of its two neighbours. Return any
such order.

## Background

**Alternate small and large.** Sort, then put the smaller half at even positions and the larger half at odd
positions. Every number in the larger half sits between two smaller numbers, so it is bigger than both and cannot
be their average; every number in the smaller half sits between two bigger ones.

**Checking.** Many orders work: the tests check the rule.

## Approaches

### 1. Sort, then alternate small and large halves; each middle number is then smaller (or larger) than both neighbours, so it cannot be their average

**Complexity.** O(n log n).

<!-- code: small_large_alternate -->

## The general form

*Make every element a local peak or valley: sort and interleave the two halves (wiggle order).*

- 1968 Array With Elements Not Equal to Average of Neighbors.
- 280 Wiggle Sort.
- 324 Wiggle Sort II.

## Edge cases

- Three numbers.

## Related problems

- 280, 324.
