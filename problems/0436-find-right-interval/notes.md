## The task

Intervals have **distinct start points**. The *right interval* of interval `i` is the interval `j` whose start
is the **smallest start that is ≥ end of `i`** (`j` may be `i` itself). For every interval return the index of
its right interval, or −1.

## Background

"The smallest value ≥ x" is a **lower bound** query: sort once, binary search per query (problem 35).

**Two things to keep straight.**

1. **Search the starts, with the ends as queries.** Only the start points form the sorted search space.
2. **Answers are original indices.** Sorting destroys positions, so sort **pairs (start, original index)**, or
   sort an array of indices by start. This "sort an index array, not the data" (an *argsort*) is the routine
   device whenever results must refer to the input order; problem 315 and 1 (two-sum with sorting) use it too.

**The lower-bound loop** returns the first position whose start is `≥ end`; if that position is past the end of
the array, there is no right interval.

**The intervals' own shape is irrelevant.** Unlike the scheduling problems (435, 56), nothing here depends on
overlaps: each interval contributes one key (its start) and one query (its end).

An ordered map (`TreeMap.ceilingEntry`) does the same lookup; a two-pointer sweep works as well after sorting
the ends too, since larger ends have larger answers.

## Approaches

### 1. Sort the starts with their indices; lower bound of each end

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sorted_starts_binary_search -->

### 2. For each interval scan all others for the smallest qualifying start

**Complexity.** O(n²): too slow for n = 2·10⁴ in Python (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

*For each query, the nearest key on one side:* sort the keys, binary search.

- 436 Find Right Interval (smallest start ≥ end).
- 475 Heaters (nearest heater on either side).
- 1146 Snapshot Array, 981 Time Based Key-Value Store (latest version ≤ a time).
- 2300 Successful Pairs of Spells and Potions (first potion ≥ a threshold).
- 1235 Maximum Profit in Job Scheduling (last job that ends ≤ this start).

## Edge cases

- A single interval (−1 unless start ≥ end).
- An interval that is its own right interval (`[1, 1]`).
- No start large enough.
- Input not sorted in any way.

## Related problems

- 35 Search Insert Position, 475 Heaters, 981 Time Based Key-Value Store, 435 Non-overlapping Intervals.
