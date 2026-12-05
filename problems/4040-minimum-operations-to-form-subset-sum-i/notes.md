## The task

One operation doubles an element or halves it (rounding down); for each element, all doublings come before all halvings. Return the fewest operations
so that some subset adds up to exactly `sum`, or −1.

## Background

**What one element can become.** Doubling `a` times and then halving `b` times gives `x · 2^(a − b)` when `a ≥ b` (the halvings just undo doublings),
or `floor(x / 2^(b − a))` otherwise. So the useful targets are `x · 2^t` for `t` operations and `floor(x / 2^t)` for `t` operations; nothing reaches
them more cheaply.

**Knapsack.** Each element is either left out (free) or used as one of its targets at that target's cost. A DP over totals `0 .. sum` keeps the fewest
operations for each total.

## Approaches

### 1. With all doublings before all halvings, an element x can become x * 2^t (t doublings) or floor(x / 2^t) (t halvings), and nothing else is cheaper; run a knapsack over the sum where each element is skipped or used as one of these values at its cost

**Complexity.** O(n · S · 22), at most about 22 targets per element.

<!-- code: options_knapsack -->

## The general form

*Each item has a few versions with a price: a knapsack where each item picks one version or is skipped.*

- 4040 Minimum Operations to Form Subset Sum I.
- 4041 Minimum Operations to Form Subset Sum II.

## Edge cases

- `sum` already reachable with no changes (0).
- An odd gap that no doubling can fill (−1).

## Related problems

- 4041, 416.
