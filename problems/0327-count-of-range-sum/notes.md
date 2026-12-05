## The task

Count the ranges `[i, j]` (`i ≤ j`) of an array whose sum lies between `lower` and `upper`, inclusive.

## Background

**Step 1: turn range sums into pairs of prefix sums.** With `P[0] = 0` and `P[k] = nums[0] + … + nums[k−1]`,
the sum of `nums[i … j]` is `P[j+1] − P[i]`. So the task is:

```text
count pairs  a < b  (indices into P)  with   lower ≤ P[b] − P[a] ≤ upper
```

This is problem 560 with a **range** instead of a single target. A hash map of counts can answer "how many
earlier prefixes equal `P[b] − k`", and cannot answer "how many earlier prefixes lie in an interval". That needs
*order*: O(n²) pair checking is too slow for n = 10⁵.

**Step 2a: merge sort (problem 315's method).** Sort `P` with merge sort. At a merge step the left half holds
earlier indices and the right half later ones, and both halves are sorted. For each left value `p` the right
values that qualify are those in `[p + lower, p + upper]`: a **contiguous window** of the sorted right half. As
`p` increases the window's two ends only move right, so all windows of one merge step cost O(length) in total
(two pointers). Pairs inside a half are counted in the recursion. The counting is done **before** the merge
disturbs the halves.

**Step 2b: a Fenwick tree over values.** Scan the prefixes in index order, keeping the earlier ones in a
Fenwick tree indexed by **rank** (the values are huge: compress them, as in problem 315). For the current `p`,
count the stored values in `[p − upper, p − lower]`, then insert `p`. The two interval ends are located by
binary search in the sorted list of prefix values; they need not be prefix values themselves.

**Overflow.** Prefix sums of 10⁵ values up to 2³¹ in size need 64 bits, and so do `p − lower` and `p − upper`.

## Approaches

### 1. Merge sort on the prefix sums, counting pairs with a two-pointer window during the merge

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: merge_sort_prefix -->

### 2. Fenwick tree over the compressed prefix sums

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the same "count earlier values in an interval" query must be answered online, in index
order.

<!-- code: fenwick_tree -->

## The general form

See the table in [problem 315](../0315-count-of-smaller-numbers-after-self/README.md): *count pairs `a < b`
whose values satisfy an order condition.* Recognise the reduction chain:

```text
"ranges with sum in …"  →  pairs of prefix sums  →  for each element, count earlier elements in a value interval
```

- sum equals k: hash map (560);
- sum in an interval, or a one-sided inequality: merge sort / Fenwick tree (327, 493, 2426);
- non-negative numbers only: a sliding window suffices (713, 209), because prefix sums are then monotone.

## Edge cases

- A single element.
- All zeros with the range [0, 0] (every range counts: n(n+1)/2).
- Sums that overflow 32 bits.
- `lower == upper`.

## Related problems

- 315 Count of Smaller Numbers After Self, 493 Reverse Pairs, 560 Subarray Sum Equals K, 307 Range Sum Query -
  Mutable.
