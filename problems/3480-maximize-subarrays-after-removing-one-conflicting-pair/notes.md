## The task

Take the numbers 1 to `n` in order. Each conflicting pair `(a, b)` forbids subarrays that contain both `a` and `b`. Remove exactly one pair, then
count the subarrays that contain no remaining pair. Return the largest count.

## Background

**Count by the start.** For a subarray starting at `l`, the pairs that can block it have their smaller number `a ≥ l`. The subarray may go up to
just before the smallest `b` among them. So it has `min_b − l` valid ends.

**Which pair to drop?** Dropping a pair only matters at a start `l` where that pair has the smallest `b`. Then the limit moves out to the second
smallest `b`, so it gains `second − smallest` there. If two pairs share the smallest `b`, dropping one gains nothing.

**One sweep.** Go from `l = n` down to 1, adding the pairs with `a = l`, and keep the smallest and second smallest `b`. Add up the base count and
each pair's total gain. The answer is the base count plus the best gain.

## Approaches

### 1. For a start l, a subarray may reach up to just before the smallest b among pairs (a, b) with a >= l; sweep l from right to left keeping the smallest and second smallest b; dropping the pair with the smallest b gains (second - smallest) at that start; add the gains per pair and take the best

**Complexity.** O(n + p).

<!-- code: best_pair_to_drop -->

## The general form

*"Remove one item to get the best result": find where each item is the only thing that matters, and add up its gain there.*

- 3480 Maximize Subarrays After Removing One Conflicting Pair.
- 2444 Count Subarrays With Fixed Bounds.

## Edge cases

- Pairs written with the bigger number first.
- Two identical pairs (dropping one does not help).

## Related problems

- 2444.
