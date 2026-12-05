## The task

A subarray is *turbulent* if the comparison sign between consecutive elements **alternates** (`< > < >` or
`> < > <`). Return the length of the longest turbulent subarray.

## Background

**Look at the signs of the differences.** Turbulent ⇔ consecutive differences are non-zero and alternate in
sign. So the question is the longest run of alternating signs.

**Two running lengths (a tiny DP).** For each position keep

- `up` = longest turbulent subarray ending here whose last step was a rise,
- `down` = the same for a fall.

```text
arr[i] > arr[i−1]:   up = down + 1,  down = 1
arr[i] < arr[i−1]:   down = up + 1,  up = 1
arr[i] = arr[i−1]:   up = down = 1
```

**Sliding-window form.** Keep the start of the current window. An equal pair restarts the window at `i`; two
steps in the same direction restart it at `i − 1` (the last pair alone is still turbulent: length 2).

**Typical mistakes.** Treating equal neighbours as a continuation; resetting to length 1 instead of 2 when a
direction repeats.

**Contiguous vs. subsequence.** The same `up` / `down` idea without the resets (keeping the best so far)
solves the **subsequence** version, 376 (wiggle subsequence). Runs with resets: 1567, 845 (longest mountain),
53 (Kadane).

## Approaches

### 1. Track the longest turbulent run ending here with a rise, and the one ending with a fall

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: up_down_lengths -->

### 2. Sliding window over the signs of consecutive differences: extend while the sign flips, restart otherwise

**Complexity.** O(n) time, O(1) space.

<!-- code: window_of_alternating_signs -->

## The general form

*Longest run with a pattern between neighbours: lengths "ending here" in each state.*

- 978 Longest Turbulent Subarray (alternating signs, contiguous).
- 376 Wiggle Subsequence (the same states, not contiguous).
- 845 Longest Mountain in Array (up then down).
- 1567 Maximum Length of Subarray With Positive Product (two states by sign).
- 674 Longest Continuous Increasing Subsequence.

## Edge cases

- One element (1).
- All elements equal (1).
- Monotone arrays (2).
- An equal pair in the middle (splits the array).

## Related problems

- 376 Wiggle Subsequence, 845 Longest Mountain in Array, 674.
