## The task

Find **three non-overlapping subarrays of length `k`** with the maximum total sum. Return their starting
indices; among equally good answers, the lexicographically smallest.

## Background

**Step 1: window sums.** `window[i]` = sum of `nums[i … i + k − 1]`, by a sliding sum or prefix sums. The
problem becomes: choose indices `a + k ≤ b`, `b + k ≤ c` maximising `window[a] + window[b] + window[c]`.

**Step 2: fix the middle.** For a fixed middle window `b`, the left and right windows are independent of each
other: the best `a` is simply the best window in `[0, b − k]`, the best `c` the best window in
`[b + k, end]`. Precompute both for every position:

```text
left[i]  = index of the largest window among 0 … i        (prefix argmax)
right[i] = index of the largest window among i … end      (suffix argmax)
```

Then one loop over `b` evaluates `window[left[b−k]] + window[b] + window[right[b+k]]`: O(n) overall.

**Step 3: ties decide the lexicographic order.**

- `left` is filled left to right and replaced only on a **strictly** larger sum → the earliest index wins;
- `right` is filled right to left and replaced on **greater or equal** → the earliest index wins again;
- the loop over `b` goes left to right and updates only on a strictly larger total.

These three comparison choices are the entire tie-breaking logic, and each one matters.

**"Fix the middle element"** is a general device for triples: once the middle is fixed, the two sides separate
and can be answered from prefix / suffix tables (334 increasing triplet, 1525, 2909, 2874).

**The one-pass variant** slides three adjacent windows together and maintains the best single window seen so
far, and the best pair ending just before the third window: the same recurrence with O(1) memory.

**General k-windows.** For `m` subarrays instead of 3, use `dp[j][i]` = best sum of `j` windows within the
first `i` elements, with back-pointers for the indices (problem 1031 for two windows of different lengths, 2209
and 1043-style partition DPs).

## Approaches

### 1. Window sums; for each middle window combine the best window to its left and to its right

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: best_left_and_right -->

### 2. Slide three adjacent windows together, keeping the best one-window and two-window prefixes

**Complexity.** O(n) time, O(1) space.

**Choose it when** constant memory is wanted.

<!-- code: three_sliding_windows -->

## The general form

*Choose a few non-overlapping pieces: fix the middle, or DP over (pieces used, position).*

- 689 Maximum Sum of 3 Non-Overlapping Subarrays (fix the middle; prefix and suffix argmax).
- 1031 Maximum Sum of Two Non-Overlapping Subarrays (best first window so far + current second window).
- 123 Best Time to Buy and Sell Stock III (best transaction on the left + on the right).
- 2054 Two Best Non-Overlapping Events.
- 1477 Find Two Non-overlapping Sub-arrays Each With Target Sum.

## Edge cases

- Exactly `3k` elements (one choice).
- Many ties (the smallest indices).
- The best windows packed at the end, or far apart.

## Related problems

- 1031 Maximum Sum of Two Non-Overlapping Subarrays, 123 Best Time to Buy and Sell Stock III, 643, 2054.
