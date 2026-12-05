## The task

Each item has a value and a label. Choose **at most `numWanted`** items, **at most `useLimit` per label**,
maximising the total value.

## Background

**Greedy by value.** Consider the items from the most valuable down; take an item unless its label's quota
is exhausted; stop after `numWanted` items.

**Why greedy is optimal (exchange argument).** Suppose an optimal selection skips an item `x` that the
greedy takes. Either the optimal selection contains a less valuable item `y` with the **same label** (swap
`y` for `x`: the quotas are unaffected), or it has not exhausted that label; then it contains some item `y`
with value ≤ `x` (or has room for one more), and replacing `y` by `x` again breaks no constraint. The total
never decreases.

Formally, the feasible sets form a **matroid** (a partition matroid by label, truncated to size
`numWanted`), and for matroids the greedy algorithm by weight is optimal. That is the general reason "sort
and take if still allowed" works for quota-type constraints, and why it fails for knapsack-type
(weight-sum) constraints.

**Values are non-negative**, so taking more items never hurts; with negative values the loop would stop at
the first negative one.

## Approaches

### 1. Take items in decreasing order of value, skipping an item when its label has reached the limit

**Complexity.** O(n log n) time, O(n) space.

<!-- code: sort_and_take -->

## The general form

*Maximise a sum under per-group quotas and a total quota: greedy by value.*

- 1090 Largest Values From Labels.
- 1481 Least Number of Unique Integers after K Removals (greedy by count).
- 2163-style selections with heaps; 502 IPO (greedy with an unlock condition).
- 1383 Maximum Performance of a Team (sort by one key, heap on the other).
- 416 / 0-1 knapsack (where greedy fails: sum constraints).

## Edge cases

- All items share one label (at most `useLimit` are taken).
- `numWanted` larger than the number of usable items.
- Equal values with different labels.

## Related problems

- 1481, 502 IPO, 1383.
