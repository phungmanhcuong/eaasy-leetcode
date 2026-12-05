## The task

A *ramp* is a pair `i < j` with `nums[i] ≤ nums[j]`; its width is `j − i`. Return the maximum width (0 if
there is no ramp).

## Background

**Which left ends can be optimal?** If `i' < i` and `nums[i'] ≤ nums[i]`, then `i'` is at least as good as
`i` for every right end. So the only useful left ends are the **strict prefix minima**: indices whose value
is smaller than everything before. They form a sequence with decreasing values: build it with one pass
(a "stack" that is only pushed).

**Which right end for each candidate?** The farthest `j` with `nums[j] ≥ nums[i]`. Scan `j` from the right:
while the candidate on top of the stack (the *rightmost, smallest-valued* one) satisfies
`nums[top] ≤ nums[j]`, record `j − top` and **pop** it: any later (smaller) `j` would give it a narrower
ramp. Candidates below the top have larger values but smaller indices; they are tested next against the same
`j`.

Each index is pushed and popped at most once: O(n).

**Alternative by sorting.** Sort the indices by value (ties by index). Sweeping in that order, all previously
seen indices have values `≤` the current one, so the best left partner is the **minimum index seen so far**.
O(n log n), and very short.

**This is not a classic "next greater" stack.** The stack is built completely first and consumed in a second
pass from the other side; the same two-phase pattern solves 1124 (longest well-performing interval, on prefix
sums) and "longest subarray with sum > 0".

## Approaches

### 1. Left candidates are the prefix minima (a decreasing stack); scan j from the right and pop every candidate it satisfies

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: candidates_stack -->

### 2. Sort the indices by value; sweeping them, the best partner of each index is the smallest index seen so far

**Complexity.** O(n log n) time.

**Choose it when** the shortest correct solution is preferred.

<!-- code: sort_indices -->

## The general form

*Farthest pair `i < j` with `a[i] ≤ a[j]` (or a condition on prefix sums):*

- 962 Maximum Width Ramp.
- 1124 Longest Well-Performing Interval (prefix sums, strict inequality).
- 1855 Maximum Distance Between a Pair of Values (two sorted arrays: two pointers).
- 121 Best Time to Buy and Sell Stock (maximise the value difference instead of the distance).
- 2863-style longest semi-decreasing subarray.

## Edge cases

- Strictly decreasing array (0).
- Equal values (a ramp).
- The widest ramp not starting at index 0.
- Two elements.

## Related problems

- 1124, 1855, 739 Daily Temperatures (the usual monotonic stack).
