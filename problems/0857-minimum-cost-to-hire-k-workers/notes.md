## The task

Hire exactly `k` workers. Each has a `quality` and a minimum `wage`. Within the hired group everyone must be
paid **in proportion to quality**, and each at least their minimum wage. Return the least total cost.

## Background

**Turn the two rules into one number per group.** Paying in proportion to quality means there is a single
**rate** `r` (money per unit of quality) for the whole group: worker `i` receives `r · quality[i]`. The minimum
wage of worker `i` requires `r ≥ wage[i] / quality[i]`. So the cheapest valid rate for a group is the
**largest ratio** in it:

```text
cost(group) = ( max over the group of wage[i] / quality[i] )  ×  ( Σ quality[i] )
```

**Fix the limiting element.** Sort the workers by ratio. If worker `i` is the one with the largest ratio in
the group, the other `k − 1` members come from the workers with a smaller-or-equal ratio (those before `i` in
sorted order), and to minimise the cost they should have the **smallest qualities**:

```text
for each i in order of ratio:   cost = ratio[i] × (sum of the k smallest qualities among workers 0 … i)
```

(If worker `i` itself is not among those `k` smallest, the computed value is an over-estimate of a group that
was already evaluated at a lower rate, so including it does no harm.)

**Maintaining "the k smallest so far".** A **max-heap** of size `k`: push each quality, and when the heap
exceeds `k`, pop the **largest**. Keep the running sum. O(n log n) overall.

**The pattern: product of a maximum and a sum.** *Sort by the quantity that enters as max (or min), sweep, and
keep the best k of the other quantity in a heap*: 1383 (maximum performance of a team: min efficiency × sum of
speeds), 2542 (maximum subsequence score), 502 (IPO).

**Comparing ratios exactly.** `w₁/q₁ < w₂/q₂ ⇔ w₁·q₂ < w₂·q₁` avoids floating-point ties in the sort.

## Approaches

### 1. Sort by wage/quality; for each ratio as the pay rate keep the k smallest qualities seen so far in a max-heap

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: ratio_sort_quality_heap -->

### 2. For every worker as the one who sets the rate, pick the k - 1 cheapest eligible others

**Complexity.** O(n² log n) time (marked slow); the idea before the heap.

<!-- code: try_each_captain -->

## The general form

*Optimise (extreme of one attribute) × (sum of another) over groups of k: sort by the first, heap on the
second.*

- 857 Minimum Cost to Hire K Workers (max ratio × sum of qualities, minimise).
- 1383 Maximum Performance of a Team (min efficiency × sum of speeds, maximise).
- 2542 Maximum Subsequence Score.
- 502 IPO (affordable projects by capital, best profit by heap).
- 630 Course Schedule III (deadline order, drop the longest).

## Edge cases

- `k = 1` (the smallest wage).
- `k = n` (the largest ratio times the total quality).
- A worker with a low ratio but a huge quality (not worth including).
- Equal ratios.

## Related problems

- 1383 Maximum Performance of a Team, 2542 Maximum Subsequence Score, 502 IPO.
