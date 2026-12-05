## The task

There are `n` chocolate types; buying type `i` costs `nums[i]`. One operation (costing `x`) rotates the prices: every type
takes the price of the next index. You must buy one chocolate of every type. Return the least total cost.

## Background

**Fix the number of rotations `k`.** Doing all rotations first and buying each type at the best moment is never worse. With
`k` rotations, type `i` can be bought at any of the prices `nums[i], nums[i + 1], …, nums[i + k]` (wrapping around), so at
the cheapest of them.

**Try every `k` from 0 to `n − 1`.** Keep the cheapest price seen so far for each type; each new rotation adds one more price
to compare. More than `n − 1` rotations never help.

## Approaches

### 1. Try doing k rotations for k = 0..n-1; after k rotations each type can be bought at the cheapest of the k + 1 prices it has had; keep that running minimum per type and add k * x

**Complexity.** O(n²).

<!-- code: running_min_per_type -->

## The general form

*A paid "shift" operation: fix how many shifts you use, keep running minimums.*

- 2735 Collecting Chocolates.
- 2607 Make K-Subarray Sums Equal.

## Edge cases

- Rotations too expensive (k = 0).

## Related problems

- 2607.
