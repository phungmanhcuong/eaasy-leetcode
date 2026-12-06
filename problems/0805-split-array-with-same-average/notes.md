## The task

Decide whether an array (up to 30 numbers) can be split into two **non-empty** parts with the **same
average**.

## Background

**The condition, simplified.** Let `n` be the length and `S` the total. If a part `A` with `k` elements has
the same average as the rest, both equal the overall average:

```text
sum(A) / k = S / n        ⇔        sum(A) = S · k / n
```

So the question is a **subset sum with a prescribed count**: is there `k` in `1 … n − 1` and a subset of `k`
elements with sum `S·k/n` (which must be an integer)? By symmetry (A or its complement) it is enough to try
`k ≤ n/2`.

**A cheap early exit.** If `S·k mod n ≠ 0` for every `k ≤ n/2`, the answer is false without any search (this
alone settles many inputs).

**Approach 1: reachable sums per subset size.** `sums[k]` = set of sums obtainable with exactly `k` elements.
Process the elements one at a time, updating `k` downwards (the 0/1-knapsack order):

```text
for x in nums:   for k = n/2 … 1:   sums[k] ∪= { s + x : s ∈ sums[k − 1] }
```

Then test `S·k/n ∈ sums[k]`. With values ≤ 10⁴ the sums are below 3 · 10⁵, so each set is bounded; a bitset
per sum (bit `k` = "reachable with k elements") is the compact variant.

**Approach 2: meet in the middle.** Subtract the average from every element; to stay in integers, use
`x·n − S`. A part has the right average **iff its shifted sum is 0**. So: *find a non-empty proper subset with
shifted sum 0.* 2³⁰ subsets are too many, but splitting the array into two halves of 15 gives 2¹⁵ sums each:
look for a sum `s` on the right whose negation occurs on the left.

Care is needed to exclude the empty set and the full set:

- a non-empty subset with sum 0 **inside one half** is already an answer;
- otherwise combine non-empty **proper** subsets of each half (the pair "whole left + whole right" is the full
  set, whose sum is always 0, and must not count; "whole left + part of the right" would imply a zero-sum
  subset inside the right half, already handled).

Meet in the middle turns `2ⁿ` into `2^(n/2)` whenever a condition on a subset splits into independent
contributions of two halves (1755, 2035, 956).

## Approaches

### 1. For each subset size k up to n/2 keep the set of reachable sums; look for sum = total * k / n

**Complexity.** O(n/2 · n · number of distinct sums).

**Choose it when** asked this question.

<!-- code: sums_by_subset_size -->

### 2. Shift every value by the average (times n); find a non-empty proper subset with sum 0 using two halves

**Complexity.** O(2^(n/2)) time and space in Python, independent of the size of the values. The Java version adds each subset's bits one by one: O(n · 2^(n/2)) time.

**Choose it when** the values are large and `n` is small.

<!-- code: meet_in_the_middle -->

## The general form

*Subset selection with a sum target on ~30-40 elements: DP over sums, or meet in the middle.*

- 805 Split Array With Same Average (sum and count).
- 416 Partition Equal Subset Sum (sum only).
- 1755 Closest Subsequence Sum, 2035 Partition Array Into Two Arrays to Minimize Sum Difference (meet in the
  middle with sorting / binary search).
- 494 Target Sum, 1049 Last Stone Weight II.
- 956 Tallest Billboard (difference as the state).

## Edge cases

- A single element (no split).
- No `k` with an integer target sum (immediate false).
- All elements equal (any split works).
- The only zero-sum "subset" being the whole array (must not count).

## Related problems

- 416 Partition Equal Subset Sum, 1755 Closest Subsequence Sum, 2035, 698.
