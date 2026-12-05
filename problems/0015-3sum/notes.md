## The task

Return every set of three values from the list that adds up to 0. Each triple is listed once, whatever the number
of ways to pick it; the order of the triples and inside a triple is free.

## Background

Two ideas carry this problem.

**1. Reduce k-sum to (k−1)-sum.** Fix the first value `a`. What remains is Two Sum with target `−a` on the rest of
the list. Two Sum on *sorted* data takes linear time with two pointers (see problem 1, approach 2), so the whole
run is n × O(n) = O(n²). No algorithm much faster than n² is known for 3Sum; the question whether one exists is a
well-known open problem, and many geometry problems are classified as "3Sum-hard".

**2. Remove duplicates by position, not by a set of results.** After sorting, equal values are neighbours. A triple
is reported once if each of its three roles skips over equal neighbours:

- first value: skip `nums[i] == nums[i-1]`;
- second and third value: after a hit, move both pointers past all equal values.

This costs no memory and no hashing of triples, and the same rule works for every "list each combination once"
problem (4Sum, Combination Sum II, Subsets II, Permutations II).

## Approaches

### 1. Sort, fix one value, two pointers

Sort. For each index `i` (skipping repeated values), run two pointers on the part to its right: `lo` just after
`i`, `hi` at the end. A sum below 0 needs a larger value, so `lo` moves up; above 0, `hi` moves down; on 0, record
the triple and move both pointers past their equal neighbours.

**Why no triple is missed.** For a fixed first value, when `sum < 0` the value at `lo` cannot pair with anything at
or below `hi` (all of them are ≤ the current `hi` value, so the sum would be even smaller): dropping `lo` is safe.
The mirror argument holds for `hi`.

**Early stop.** When `nums[i] > 0` all three values are positive and the loop can end.

**Complexity.** Time O(n²): the sort is O(n log n) and each `i` costs one O(n) pointer walk. Extra space is what
the sort uses.

**Choose it when** asked for 3Sum; this is the standard answer.

<!-- code: sort_two_pointers -->

### 2. Fix one value, hash set for the pair

Keep the outer loop, and solve the inner Two Sum with a set of the values seen so far to the right of `i`, as in
problem 1. Sorting is kept because it makes skipping duplicates simple.

**Complexity.** Time O(n²), space O(n) for the set. In practice it is slower than two pointers because of hashing.

**Choose it when** you want to show the direct link to Two Sum, or when the inner data cannot be walked from both
ends.

<!-- code: hash_set -->

## The general form

**k-sum:** sort; fix `k − 2` values with nested loops, each skipping repeated values; finish with two pointers.
Time O(n^(k−1)). Written once as a recursive function `kSum(start, k, target)` it solves 3Sum, 4Sum (18) and any
k.

Variants that keep the same skeleton and change only what happens at a pointer step:

- **Closest sum (16):** track the best distance to the target instead of testing for equality.
- **Count triples with sum below a target (259):** when `sum < target`, all `hi − lo` pairs with this `lo` count at
  once.
- **Triangle count (611):** fix the largest side, count pairs with `a + b > c` the same way.

## Edge cases

- Many equal values (`[0, 0, 0, 0]` gives one triple).
- No triple at all; all positive or all negative.
- A triple that uses the same value twice (`[-1, -1, 2]`).

## Related problems

- 1 Two Sum, 167 Two Sum II: the inner step.
- 16 3Sum Closest, 18 4Sum, 259 3Sum Smaller, 611 Valid Triangle Number.
