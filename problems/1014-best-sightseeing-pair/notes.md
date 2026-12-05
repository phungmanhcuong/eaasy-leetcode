## The task

The score of a pair of sightseeing spots `i < j` is `values[i] + values[j] + i − j` (the sum of the values
minus the distance). Return the maximum score.

## Background

**Separate the variables.** The score mixes `i` and `j`, but it regroups into two independent terms:

```text
score(i, j) = (values[i] + i) + (values[j] − j)
```

For a fixed `j`, the best partner is the `i < j` with the largest `values[i] + i`. That maximum can be
carried along a single left-to-right pass:

```text
best     = max(best, bestLeft + values[j] − j)
bestLeft = max(bestLeft, values[j] + j)             (update after using it: i < j)
```

**Alternative view: a decaying best.** Carry `cur = best (values[i] − (j − i))`: at each step it decreases
by 1 (one more unit of distance) and is compared with the new value. The same recurrence in different
clothes.

**The technique: rewrite `f(i, j)` as `g(i) + h(j)` and keep a running extreme of `g`.** It turns many
quadratic pair searches into linear scans:

- 121 Best Time to Buy and Sell Stock (`prices[j] − min prices[i]`),
- 1131 Maximum of Absolute Value Expression (four sign patterns),
- 1937 (points with a column-distance penalty, sweeps from both sides),
- 1499 (max value of equation, with a window constraint → monotonic deque).

## Approaches

### 1. Split the score into (values[i] + i) + (values[j] - j) and keep the best left term seen so far

**Complexity.** O(n) time, O(1) space.

<!-- code: running_best_left -->

## The general form

*Maximise `g(i) + h(j)` over `i < j`: one pass with the running maximum of `g`.*

- 1014 Best Sightseeing Pair.
- 121 Best Time to Buy and Sell Stock.
- 1131 Maximum of Absolute Value Expression.
- 1499 Max Value of Equation (plus a distance limit: monotonic deque).
- 1937 Maximum Number of Points with Cost.

## Edge cases

- Two spots.
- Equal values (adjacent spots win).
- Distant large values that outweigh the distance.

## Related problems

- 121 Best Time to Buy and Sell Stock, 1131, 1499.
