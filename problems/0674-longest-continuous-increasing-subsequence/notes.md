## The task

Return the length of the longest **contiguous** strictly increasing run in an array.

## Background

**Contiguous makes it a one-pass scan.** Compare with problem 300 (longest increasing *subsequence*, elements
may be skipped: O(n log n) with real work). For a contiguous run, the only question at each element is whether
it continues the run that ends just before it:

```text
nums[i] > nums[i − 1]   → the run grows by one
otherwise               → a new run of length 1 starts at i
```

This is the simplest DP there is: `run[i]` depends only on `run[i − 1]`, so one variable suffices (the shape of
Kadane's algorithm, problem 53).

**Two ways to hold the state.** A **counter** of the current run's length, or the **anchor** index where the
run began (length = `i − anchor + 1`). The anchor form is the degenerate sliding window: the left edge jumps
directly to `i` when the condition breaks, because no window crossing a break can be valid.

**Strictness.** Equal neighbours end the run (`>` not `≥`).

## Approaches

### 1. Count the length of the current increasing run, resetting when it breaks

**Complexity.** O(n) time, O(1) space.

<!-- code: run_counter -->

### 2. Remember where the current run started; the window is [anchor, i]

**Complexity.** O(n) time, O(1) space.

**Choose it when** the run's position is wanted too.

<!-- code: window_anchor -->

## The general form

*Longest run with a property between neighbours: one pass with a counter that resets.*

- 674 Longest Continuous Increasing Subsequence.
- 485 Max Consecutive Ones (run of equal values).
- 978 Longest Turbulent Subarray (alternating comparisons: two counters).
- 845 Longest Mountain in Array (an increasing run followed by a decreasing one).
- 1446 Consecutive Characters; 300 (the non-contiguous relative).

## Edge cases

- A single element.
- All equal (1).
- The longest run at the very start or the very end.

## Related problems

- 300 Longest Increasing Subsequence, 673, 485 Max Consecutive Ones, 978 Longest Turbulent Subarray.
