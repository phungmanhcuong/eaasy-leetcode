## The task

Exactly `k` times, choose an index and negate its value (the same index may be chosen repeatedly). Return
the largest possible sum of the array.

## Background

**Each flip changes the sum by `−2x`.** So:

1. flipping a **negative** number helps, most for the most negative: flip negatives in increasing order
   while flips remain;
2. when no negatives are left (all values ≥ 0) and `r` flips remain: flips on the same element cancel in
   pairs. If `r` is even, nothing changes; if odd, one value must end up negated: choose the one with the
   **smallest absolute value** (cost `2 · min`).

The smallest absolute value is taken over the array **after** step 1 (it may be a former negative).

**Equivalent one-rule greedy.** "Negate the current minimum, `k` times" does the same thing: while negatives
exist the minimum is the most negative; afterwards the minimum is the smallest value, which then flips back
and forth. A min-heap implements it in O(k log n); with `k ≤ 10⁴` that is fine, and it needs no case
analysis.

**Counting sort variant.** Values lie in [−100, 100]: a count array replaces the sort, O(n + range).

**Exchange argument.** Any optimal sequence can be rearranged so that flips first cancel in pairs, then
target the most negative values: swapping a flip from a less negative to a more negative element never
lowers the sum.

## Approaches

### 1. Sort; flip negatives from the most negative while flips remain; an odd remainder is spent on the smallest absolute value

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: sort_and_flip -->

### 2. Min-heap: negate the current minimum k times

**Complexity.** O(n + k log n) time.

**Choose it when** the single rule is preferred over the case analysis.

<!-- code: negate_minimum_k_times -->

## The general form

*Spend k unit operations where each gains the most; leftovers cancel by parity.*

- 1005 Maximize Sum Of Array After K Negations.
- 2530 Maximal Score After Applying K Operations (max-heap, apply and reinsert).
- 1962 Remove Stones to Minimize the Total.
- 1975 Maximum Matrix Sum (parity of the number of negatives).
- 2233 Maximum Product After K Increments (raise the minimum).

## Edge cases

- More flips than negatives, with even and with odd remainder.
- A zero in the array (absorbs any remainder).
- Fewer flips than negatives.
- A single element.

## Related problems

- 1975 Maximum Matrix Sum, 2530, 1962.
