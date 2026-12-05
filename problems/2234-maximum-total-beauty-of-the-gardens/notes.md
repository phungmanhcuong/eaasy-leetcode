## The task

Gardens have some flowers each. You may plant up to `newFlowers` more. A garden with at least `target` flowers is
*complete*. The beauty is `full × (complete gardens)` plus `partial × (smallest incomplete garden)` (0 if all are
complete). Maximise the beauty.

## Background

**Cap at `target` and sort.** Flowers above `target` never help.

**Which gardens to complete?** Completing a garden that is already close to `target` is cheapest, so complete the
largest ones. Try every count: the top `n − j` gardens become complete, and the gardens `0..j−1` stay incomplete. The cost
of completing comes from prefix sums.

**Raising the minimum with what is left.** Pour the leftover flowers into the smallest gardens to lift them evenly. The
best level uses the `k` smallest gardens, where `k` is the largest count that can all be raised to `f[k − 1]`. Binary
search finds `k`; the level is then `(left + their sum) / k`, but it must stay below `target` (otherwise the garden would
be complete).

**Stop early.** As more gardens are completed, the cost only grows, so once it exceeds the budget, stop.

## Approaches

### 1. Sort the gardens (capped at target); try every number of complete gardens, made from the largest ones; spend the rest raising the smallest gardens as evenly as possible (prefix sums and binary search find how high the minimum can go, below target)

**Complexity.** O(n log n).

<!-- code: complete_from_the_top -->

## The general form

*Split a budget between "finish some" and "raise the lowest": try every count for the first part; prefix sums and
binary search price the second.*

- 2234 Maximum Total Beauty of the Gardens.
- 1838 Frequency of the Most Frequent Element.

## Edge cases

- All gardens already complete.
- It pays more to keep one garden incomplete.

## Related problems

- 1838.
