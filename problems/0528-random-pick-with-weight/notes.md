## The task

Given positive integer weights `w`, implement `pickIndex()`, which returns index `i` with probability
`w[i] / sum(w)`.

## Background

**The raffle picture.** Give index `i` exactly `w[i]` tickets, numbered consecutively:

```text
w = [1, 3, 2]        tickets:   0 | 1 2 3 | 4 5
                     index:     0 |   1   |  2
```

Draw one ticket uniformly from `0 … total − 1` and return the index that owns it. An index with more tickets is
proportionally more likely: exactly the required distribution.

**Finding the owner: prefix sums + binary search.** Index `i` owns the tickets from `prefix[i−1]` up to
`prefix[i] − 1`, where `prefix[i] = w[0] + … + w[i]`. The owner of ticket `t` is the **first index whose prefix
sum is greater than `t`**: an upper-bound binary search on the (increasing) prefix array. O(n) to build,
O(log n) per pick.

**Boundary care.** With tickets numbered from 0, the comparison is `prefix[i] > t` (`bisect_right`). With a
target drawn from `1 … total`, it becomes `prefix[i] ≥ t` (`bisect_left`). Mixing the two conventions makes one
index slightly too likely and another too unlikely: an error that only a statistical test reveals.

**The method by name: inverse transform sampling.** The prefix sums are the cumulative distribution function;
drawing a uniform number and locating it in the CDF produces a sample from the distribution. Problem 478 did
the same for a continuous distribution (the `√u` for the radius).

**Alternatives.** A linear scan of the weights (no preprocessing beyond the total) costs O(n) per pick. The
*alias method* answers in O(1) per pick after O(n) preprocessing. If weights change over time, a Fenwick tree
supports both update and pick in O(log n).

## Approaches

### 1. Prefix sums of the weights; binary search for a random point in the total

**Complexity.** O(n) to build, O(log n) per pick.

**Choose it when** asked this question.

<!-- code: prefix_binary_search -->

### 2. The same prefix sums, located by a linear scan

**Complexity.** O(n) per pick.

**Choose it when** there are few weights or few picks.

<!-- code: prefix_linear_scan -->

## The general form

See the selection table in [problem 398](../0398-random-pick-index/README.md). *Weighted random choice: locate
a uniform number in the cumulative weights.*

- 528 Random Pick with Weight.
- 497 Random Point in Non-overlapping Rectangles (weights = point counts, then a position inside).
- 710 Random Pick with Blacklist, 519 Random Flip Matrix (uniform over a restricted set).
- 1898-style and 875-style problems (the same binary search on prefix / monotone functions without randomness).
- 381 (weights = multiplicities, by storing every copy).

## Edge cases

- A single index (always returned).
- Very unequal weights.
- The first and the last index (the boundary tickets `0` and `total − 1`).
- Large totals (up to 10⁹ here: within 32 bits).

## Related problems

- 497 Random Point in Non-overlapping Rectangles, 398 Random Pick Index, 710 Random Pick with Blacklist, 35.
