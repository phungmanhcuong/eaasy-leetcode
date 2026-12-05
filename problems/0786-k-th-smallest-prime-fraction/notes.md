## The task

`arr` is a sorted array containing 1 and prime numbers, all distinct. Consider every fraction
`arr[i] / arr[j]` with `i < j`. Return the k-th smallest of them as `[numerator, denominator]`.

## Background

The fractions form an **implicit sorted structure**, like the matrix of problem 378 or the multiplication table
of 668: for a fixed numerator `arr[i]`, the fractions decrease as the denominator grows; for a fixed
denominator they increase with the numerator. Both standard techniques for "k-th smallest in an implicit
collection" apply.

**1. Binary search on the value.** Guess a threshold `x ∈ (0, 1)` and **count** the fractions `≤ x`:

- for each denominator `arr[j]`, the qualifying numerators are a prefix `arr[0 … i]`, and `i` only moves right
  as `j` increases: one two-pointer sweep, O(n);
- while counting, remember the **largest** fraction `≤ x` seen.

If the count is exactly `k`, that largest fraction is the answer. Otherwise halve the interval. All fractions
are distinct (the numbers are 1 and primes), and two different fractions with denominators ≤ 3·10⁴ differ by
at least about 10⁻⁹, so a threshold separating exactly `k` of them is found after a bounded number of halvings.

*Exact comparisons.* Decide "which fraction is larger" by cross-multiplication (`a·d` vs `c·b`), never by
comparing floating-point quotients; the threshold itself may be a `double`, because only its position between
fractions matters.

**2. Heap merge.** For each numerator index `i`, the list `arr[i]/arr[n−1] < arr[i]/arr[n−2] < … <
arr[i]/arr[i+1]` is sorted. Merge these lists with a min-heap: start with the smallest of each, pop `k − 1`
times, each time pushing the next fraction of the same list. O((n + k) log n); `k` can be as large as n²/2, so
this is slower for large `k` but exact and simple.

## Approaches

### 1. Binary search a threshold x in (0, 1); count the fractions below it with two pointers and remember the largest one

**Complexity.** O(n) per step, about 30-60 steps.

**Choose it when** `k` may be large.

<!-- code: binary_search_on_value -->

### 2. Each numerator starts a sorted list of fractions; merge the lists with a heap and pop k times

**Complexity.** O((n + k) log n) time, O(n) space.

**Choose it when** `k` is small or exactness without thresholds is preferred.

<!-- code: heap_merge -->

## The general form

See the table in [problem 668](../0668-kth-smallest-number-in-multiplication-table/README.md).

- 786 K-th Smallest Prime Fraction (count with two pointers; real-valued threshold).
- 719 Find K-th Smallest Pair Distance (integer threshold).
- 378 Kth Smallest Element in a Sorted Matrix, 373 Find K Pairs with Smallest Sums (heap merge).
- 1439 Find the Kth Smallest Sum of a Matrix With Sorted Rows.
- 4 Median of Two Sorted Arrays (k-th of two lists by partitioning).

## Edge cases

- `k = 1` (`arr[0] / arr[n − 1]`) and the largest `k` (a fraction of two neighbours `arr[i] / arr[i + 1]`, not
  necessarily the last pair: in `[1, 2, 3, 5]` it is 2/3, not 3/5).
- Two elements (one fraction).
- Fractions that are very close to each other (exact comparison).

## Related problems

- 719 Find K-th Smallest Pair Distance, 378, 373 Find K Pairs with Smallest Sums, 668.
