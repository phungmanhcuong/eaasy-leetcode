## The task

Return the length of the longest run of consecutive 1s in a binary array.

## Background

**The run ending here.** Keep the length of the run of ones that ends at the current element: it grows by 1 on
a 1 and drops to 0 on a 0. The answer is the largest value it ever takes. This "value for the best thing ending
at the current position" is the simplest instance of the idea behind Kadane's algorithm (53), longest
increasing runs (674) and the counting of problem 413.

**Update the best inside the loop**, on every element (or at least whenever the run grows). Updating only when
a 0 ends a run is the classic mistake: a run that reaches the end of the array is never recorded.

**The window view.** Remember the index of the most recent 0; the run ending at `i` has length `i − lastZero`.
This form is the starting point of the follow-ups, where a limited number of zeros may be inside the window:

- 487 Max Consecutive Ones II (one 0 may be flipped): remember the last **two** zeros;
- 1004 Max Consecutive Ones III (k flips): a sliding window with a count of zeros;
- 1493 (delete one element): the same as 487 minus one.

## Approaches

### 1. Count the current run, reset at every 0

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: running_count -->

### 2. Remember where the last 0 was; the run length is the distance to it

**Complexity.** O(n) time, O(1) space.

**Choose it when** leading into the follow-ups with flips.

<!-- code: run_boundaries -->

## The general form

See the window table in [problem 424](../0424-longest-repeating-character-replacement/README.md). Longest runs:

- 485 Max Consecutive Ones (no bad elements allowed).
- 487, 1004, 1493 (up to k bad elements: sliding window).
- 674 Longest Continuous Increasing Subsequence, 1446 Consecutive Characters (other run conditions).
- 2414, 2110 (count or measure runs with the "ending here" variable).

## Edge cases

- No ones (0).
- All ones (the whole array).
- The longest run at the very end.

## Related problems

- 487 Max Consecutive Ones II, 1004 Max Consecutive Ones III, 1446 Consecutive Characters, 53 Maximum Subarray.
