## The task

Return the length of the shortest non-empty contiguous subarray whose sum is **at least `k`**, or −1. The
array may contain **negative numbers**.

## Background

**Why the sliding window of problem 209 fails.** With non-negative numbers, extending a window never lowers
its sum and shrinking never raises it: two pointers work. With negative numbers the sum is not monotone in
either direction: a window that is too small may become large enough after passing a dip, and shrinking from
the left may *increase* the sum.

**Prefix sums turn windows into pairs.** With `P[i]` = sum of the first `i` elements, the task is:

```text
find  i < j  with  P[j] − P[i] ≥ k  and  j − i minimal
```

**Which start indices `i` are worth remembering?** Scan `j` from left to right, keeping a deque of candidates
with two pruning rules:

1. **Pop from the front when it succeeds.** If `P[j] − P[front] ≥ k`, record `j − front` and discard the
   front: any later `j` would give a longer window with the same start.
2. **Pop from the back when it is dominated.** If `P[back] ≥ P[j]`, then `j` is a better start than `back` for
   every future end: it is later (shorter windows) **and** has a smaller-or-equal prefix (larger sums).

Rule 2 keeps the prefix sums in the deque **strictly increasing**, which is why rule 1 only needs to look at
the front (the smallest prefix, the most likely to succeed). Each index enters and leaves once: **O(n)**.

**The heap variant.** Keep all earlier `(prefix, index)` pairs in a min-heap; for each `j`, pop while the
smallest prefix satisfies `P[j] − prefix ≥ k` (rule 1 only). A start is popped at the **first** end that
satisfies it: if `P[j] − P[i] ≥ k`, every smaller prefix qualifies too and is popped before it. So each start
reports its shortest window. Dominated entries stay in the heap, which costs time but not correctness.
O(n log n).

**Overflow.** Prefix sums reach 10⁵ · 10⁵ = 10¹⁰: 64-bit.

**The monotonic deque over prefix sums** is the tool whenever "sum of a window" must be optimised without
monotone window behaviour: 239 (window maximum), 1425, 1499, 918 (circular maximum subarray).

## Approaches

### 1. Prefix sums with an increasing deque of candidate start indices

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: monotonic_deque -->

### 2. Min-heap of (prefix sum, index): pop every start that already satisfies the current end

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the deque's second rule is hard to recall.

<!-- code: min_heap_of_prefixes -->

## The general form

*Best pair (i, j) over prefix sums with a constraint on P[j] − P[i]:*

| Problem | Constraint / goal | Structure over earlier prefixes |
|---|---|---|
| 209 Minimum Size Subarray Sum | non-negative numbers | two pointers |
| 862 Shortest Subarray with Sum at Least K | any numbers, shortest | monotonic deque |
| 560 Subarray Sum Equals K | exact sum, count | hash map of prefix counts |
| 53 Maximum Subarray | largest sum | running minimum prefix |
| 327 Count of Range Sum | sum in a range, count | merge sort / ordered structure |

## Edge cases

- A single element ≥ k (length 1).
- No subarray reaches k, including all-negative arrays (−1).
- A negative dip inside the best window, or at its start (where dropping the dip shortens it).
- Sums beyond 32 bits.

## Related problems

- 209 Minimum Size Subarray Sum, 560 Subarray Sum Equals K, 239 Sliding Window Maximum, 918.
