## The task

In one move you may increment or decrement **one** element by 1. Return the minimum number of moves to make all
elements of the array equal.

## Background

**The cost of a target.** Bringing everything to a value `t` costs `Σ |nums[i] − t|`. The question is which `t`
minimises a **sum of absolute deviations**.

**The answer is the median, and here is why (pairing argument).** Sort the values and pair the smallest with
the largest, the second smallest with the second largest, and so on. For one pair `(a, b)` with `a ≤ b`:

```text
|a − t| + |b − t|  ≥  b − a,      with equality exactly when  a ≤ t ≤ b
```

A target inside **every** pair's interval achieves the minimum for all pairs simultaneously, and the intervals
are nested, so their common part is the innermost one: the **median** (any value between the two middle
elements when the count is even). The minimum total is the sum of the pairs' widths:

```text
moves = Σ over pairs ( a[n−1−i] − a[i] )
```

**Why not the mean.** The mean minimises the sum of **squared** deviations. With absolute values an outlier
counts only linearly, and moving the target towards it gains one unit from the outlier while losing one unit
from each of the many points left behind. `[1, 2, 100]`: median 2 costs 99; mean ≈ 34 costs 130.

**Derivative view.** Moving `t` one step to the right decreases the cost by 1 for every element to the right
and increases it by 1 for every element to the left; the cost stops falling when the two sides balance: at the
median.

**Finding the median** needs only selection, not a full sort: quickselect (problem 215) gives O(n) on average.
Sorting is simpler and usually fast enough.

Compare problem 453, where "increment n − 1 elements" turned out to mean "decrement one", and the target was
the minimum.

## Approaches

### 1. Sort; the cost is the sum of (largest - smallest) over pairs taken from both ends

**Complexity.** O(n log n) time.

**Choose it when** asked this question: it computes the answer without naming a target.

<!-- code: sort_pair_ends -->

### 2. Find the median with quickselect, then sum the distances to it

**Complexity.** O(n) on average.

**Choose it when** asked for linear time.

<!-- code: quickselect_median -->

## The general form

See the table in [problem 453](../0453-minimum-moves-to-equal-array-elements/README.md). *Minimise a sum of
absolute distances: take a median.*

- 462 Minimum Moves to Equal Array Elements II.
- 296 Best Meeting Point (medians of the rows and of the columns, independently).
- 2033 Minimum Operations to Make a Uni-Value Grid (median of values with the same remainder).
- 1703 Minimum Adjacent Swaps for K Consecutive Ones (median inside a sliding window).
- 2448 Minimum Cost to Make Array Equal (**weighted** median).

## Edge cases

- One element; all equal.
- An even number of elements (any middle target gives the same cost).
- Outliers.
- Totals above 32 bits during the summation.

## Related problems

- 453 Minimum Moves to Equal Array Elements, 296 Best Meeting Point, 2033, 215 Kth Largest Element in an Array.
