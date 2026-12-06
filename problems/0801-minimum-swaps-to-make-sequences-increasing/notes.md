## The task

Two arrays of equal length are given. One operation swaps `nums1[i]` with `nums2[i]` (same index). Return the
minimum number of operations that makes **both** arrays strictly increasing (a solution is guaranteed).

## Background

**The decision at each index is binary** (swap or not), and whether it is legal depends only on what was done
at the **previous** index. That is a DP with two states per position:

```text
keep[i] = fewest swaps for positions 0 … i with position i NOT swapped
swap[i] = fewest swaps for positions 0 … i with position i swapped
```

**Two relations between consecutive columns.** Look at columns `i − 1` and `i` as they are given:

- **(A) in order as they stand:** `nums1[i−1] < nums1[i]` and `nums2[i−1] < nums2[i]`. Then doing the **same**
  thing at both columns works:

```text
keep[i] = keep[i−1]            swap[i] = swap[i−1] + 1
```

- **(B) in order crosswise:** `nums1[i−1] < nums2[i]` and `nums2[i−1] < nums1[i]`. Then doing **different**
  things works:

```text
keep[i] = swap[i−1]            swap[i] = keep[i−1] + 1
```

Both may hold: take the minimum over the applicable lines. At least one holds, since a solution exists.
Start with `keep[0] = 0`, `swap[0] = 1`; the answer is `min(keep[n−1], swap[n−1])`.

**Why two states are enough.** After fixing what happens at column `i`, the future only needs to know the two
values now at column `i`: nothing about earlier columns matters. *"Carry the last decision in the state"* is
the pattern of the stock problems (hold / cash), house robber (robbed / not), 926 and 1671.

**Symmetry check.** Swapping every column is always as valid as swapping none; the DP naturally finds the
cheaper of two complementary solutions (at most `n / 2` swaps are ever needed).

## Approaches

### 1. Two rolling values: fewest swaps with position i kept, and with position i swapped

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: keep_swap_dp -->

### 2. Top-down over (index, was the previous position swapped)

**Complexity.** O(n) time and space. Measured: the Java version runs out of stack at n = 100,000; use approach 1 on LeetCode.

**Choose it when** deriving the recurrence.

<!-- code: memo_recursion -->

## The general form

*DP over a sequence where each step has a binary choice constrained by the previous choice:*

- 801 Minimum Swaps To Make Sequences Increasing (kept / swapped).
- 714, 309 Stock problems (holding / not holding).
- 198 House Robber (robbed / skipped).
- 926 Flip String to Monotone Increasing (ends in 0 / ends in 1).
- 1186 Maximum Subarray Sum with One Deletion (deletion used / not used).

## Edge cases

- Already increasing (0).
- A column where only the crosswise order works (a forced difference from its neighbour).
- A column where both orders work (free choice).
- Long blocks where swapping the shorter side is cheaper.

## Related problems

- 926 Flip String to Monotone Increasing, 198 House Robber, 714, 1187 Make Array Strictly Increasing.
