## The task

Given an unsorted array of integers, return the length of the longest run of consecutive values (`x, x+1, x+2,
…`) that can be formed from its elements. Positions do not matter. Required time: O(n).

## Background

Sorting solves it in O(n log n): consecutive values become neighbours. The O(n) requirement asks for hashing,
and the difficulty is to use the hash set **without doing quadratic work**.

**The naive use of a set is O(n²).** "For every value, count upwards while the next value is present" walks the
same run again from each of its members: for the input `1, 2, …, n` that is n + (n−1) + … + 1 steps.

**Count each run once, from its start.** A value `x` is the **start** of a run exactly when `x − 1` is absent.
Count upwards only from starts. Every run is then walked exactly once, so the total number of inner-loop steps
over the whole algorithm is at most `n`, although a loop sits inside a loop. This is amortised analysis again
(compare the sliding window of problem 3): bound the *total* work of the inner loop, not its work per outer
round.

"Find the canonical representative and do the work only there" is the reusable idea: here the representative of
a run is its smallest value.

**Iterate over the set, not the array.** With many duplicates of a start value (`[1, 1, 1, …, 2, 3, …]`), looping
over the array would walk the same run once per duplicate and become quadratic again. The set has each value
once.

**Another view: connected components.** Join every value with its successor if present; runs are the components
of that graph, and the answer is the largest component. Union-find computes it in near-linear time. It is more
machinery than this problem needs, but it is the method that survives when values **arrive over time** and the
answer is asked after each insertion.

## Approaches

### 1. Hash set: count only from the start of each run

**Complexity.** Expected O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: hash_set_starts -->

### 2. Sort, then scan

Equal neighbours are skipped; a neighbour larger by one extends the run; anything else restarts it.

**Complexity.** O(n log n) time. It misses the required bound, but is the reference version and often as fast in
practice.

<!-- code: sort_scan -->

### 3. Union-find: join each value with its successor

**Complexity.** O(n · α(n)) with path compression and union by size, where α is the inverse Ackermann function
(at most 4 for any real input).

**Choose it when** values are inserted online, or to practise union-find on a problem whose answer is easy to
check.

<!-- code: union_find -->

## The general form

*Group values that are "adjacent" under some rule, without sorting:*

- 128 Longest Consecutive Sequence: `x` with `x + 1`; work only at run starts.
- 2274 Maximum Consecutive Floors Without Special Floors, 228 Summary Ranges: the sorted relatives.
- 352 Data Stream as Disjoint Intervals, 2276 Count Integers in Intervals: runs maintained under insertions.
- 721 Accounts Merge, 547 Number of Provinces, 200 Number of Islands: components by union-find or search.
- 41 First Missing Positive: another O(n) problem about consecutive integers, solved in place.

## Edge cases

- Empty array: 0.
- Duplicates (they must not extend a run, nor cost extra passes).
- Negative values and values at the ends of the integer range (`x + 1` must not overflow).
- A run given in reverse order.

## Related problems

- 41 First Missing Positive, 298 Binary Tree Longest Consecutive Sequence, 352 Data Stream as Disjoint Intervals,
  547 Number of Provinces.
