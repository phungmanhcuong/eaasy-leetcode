## The task

Given distinct positive integers and a target, count the sequences of these numbers (each usable any number of
times) that sum to the target. **Different orders count as different sequences.**

## Background

Despite the name, this counts **ordered** sequences (compositions), not combinations. That decides the
recurrence.

**Classify by the last number.** Every sequence that sums to `t` ends with some number `x`; removing it leaves a
sequence for `t − x`, and different `x` give different sequences:

```text
ways(0) = 1                      (the empty sequence)
ways(t) = Σ over x ≤ t of ways(t − x)
```

With numbers {1, 2} this is the Fibonacci recurrence of problem 70 (climbing stairs): the problem is "climbing
stairs with an arbitrary set of step sizes".

**Ordered versus unordered: the loop order.** Compare with problem 518 (Coin Change II), which counts
*combinations* (order ignored):

```text
377 (order matters):   for t in 1..target:   for x in nums:   ways[t] += ways[t − x]
518 (order ignored):   for x in nums:        for t in x..target:   ways[t] += ways[t − x]
```

With the total in the outer loop, every number may be the last one at every total: all orders are produced.
With the numbers in the outer loop, the numbers are introduced one at a time in a fixed order, so each multiset
is counted once. The same two lines, swapped: the most instructive pair in the knapsack family.

**Sizes.** The answer is guaranteed to fit in 32 bits, but intermediate `ways[t]` for totals that cannot lead to
the target may overflow in Java; they wrap around harmlessly and are never used for the final answer when the
guarantee holds. The top-down version sidesteps the question by computing only the totals that the target
actually depends on.

**The follow-up: negative numbers.** With a negative and a positive number together, a sequence can be extended
forever (`+1, −1, +1, −1, …`) and the count becomes infinite. The problem would need a limit on the length of a
sequence, which then becomes part of the DP state.

## Approaches

### 1. DP over totals: ways(t) = sum of ways(t - x) over the numbers

**Complexity.** O(target × n) time, O(target) space.

**Choose it when** asked this question.

<!-- code: dp_bottom_up -->

### 2. The same recurrence with a memo, visiting only reachable totals

**Complexity.** O(target × n) in the worst case; fewer states when the numbers are large.

**Choose it when** the numbers are sparse compared with the target.

<!-- code: memo_top_down -->

## The general form

See the knapsack table in [problem 322](../0322-coin-change/README.md). Counting variants:

| Problem | Counts | Outer loop |
|---|---|---|
| 377 Combination Sum IV, 70 Climbing Stairs, 2466 | ordered sequences | totals |
| 518 Coin Change II | multisets | items |
| 494 Target Sum, 416 | subsets (each item once) | items, totals downwards |
| 39 Combination Sum | list the multisets | backtracking with a start index |

## Edge cases

- No sequence exists.
- A single number (one way if it divides the target, else none).
- Numbers larger than the target.

## Related problems

- 518 Coin Change II, 70 Climbing Stairs, 322 Coin Change, 39 Combination Sum.
