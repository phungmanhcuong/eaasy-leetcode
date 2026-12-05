## The task

Return the largest sum of a non-empty contiguous part of an integer array.

## Background

There are O(n²) subarrays. Three ways of organising them lead to linear time, and each is a pattern used far
beyond this problem.

**1. "Best one ending here" (Kadane's algorithm).** Group the subarrays by their **last** index. Let `cur[i]` be
the best sum of a subarray ending at `i`. Such a subarray is either `nums[i]` alone or the best one ending at
`i − 1` extended by `nums[i]`:

```text
cur[i] = max(cur[i-1], 0) + nums[i]
```

A negative running sum is never worth keeping: dropping it can only help. The answer is the largest `cur[i]`.
This is the first dynamic program most people meet, and its state definition ("ending at i", not "within the
first i") is the lesson: the state must make the next step expressible.

**2. Prefix sums.** `sum(l..r) = prefix[r] − prefix[l−1]`. For a fixed right end the best left end is the one
with the **smallest earlier prefix**. One pass keeping that minimum. This view extends to "sum equal to k" (560),
"sum divisible by k" (974) and circular arrays (918).

**3. Divide and conquer with a summary.** Split in the middle; the best subarray is in the left half, in the
right half, or crosses the middle. To combine in O(1), each half reports four numbers: total, best prefix, best
suffix, best subarray. The four-number summary is exactly what a **segment tree** stores to answer "best subarray
in a range" under updates.

## Approaches

### 1. Kadane: best sum ending at each index

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

> [!NOTE]
> `best` starts at `nums[0]`, not 0: with all values negative the answer is the largest single value, and an
> empty subarray is not allowed.

<!-- code: kadane -->

### 2. Prefix sums: current prefix minus the smallest earlier prefix

**Complexity.** Time O(n), space O(1). The minimum is updated *after* it is used, so the subarray is never empty.

**Choose it when** the problem has extra conditions on the subarray that are easier to express on prefix sums.

<!-- code: prefix_min -->

### 3. Divide and conquer with four values per segment

**Complexity.** T(n) = 2 T(n/2) + O(1) = O(n) time, O(log n) stack.

**Choose it when** the follow-up asks for it, or as the stepping stone to a segment tree (range queries with
point updates).

<!-- code: divide_conquer -->

## The general form

*Best contiguous part under an additive score:*

| Problem | State / twist |
|---|---|
| 53 Maximum Subarray | `cur = max(cur, 0) + x` |
| 152 Maximum Product Subarray | keep both the largest and the smallest product ending here (signs flip) |
| 918 Maximum Sum Circular Subarray | max(Kadane, total − minimum subarray) |
| 121 Best Time to Buy and Sell Stock | Kadane on the day-to-day differences |
| 1186 Maximum Subarray Sum with One Deletion | two states: no deletion yet / one used |
| 363 Max Sum of Rectangle No Larger Than K, 85 Maximal Rectangle | fix two rows, reduce to one dimension |

## Edge cases

- All values negative.
- A single element.
- A negative stretch that is worth crossing, and one that is not.

## Related problems

- 152 Maximum Product Subarray, 918 Maximum Sum Circular Subarray, 121 Best Time to Buy and Sell Stock,
  560 Subarray Sum Equals K.
