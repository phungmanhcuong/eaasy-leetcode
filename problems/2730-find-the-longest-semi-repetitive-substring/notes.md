## The task

A string of digits is *semi-repetitive* if it has at most one place where two neighbouring digits are equal. Return the
length of the longest semi-repetitive substring.

## Background

**Sliding window with at most one equal pair.** Remember where the latest equal pair is. When a second one appears, the
window must lose the first pair: move the left end to the second digit of that first pair.

## Approaches

### 1. Slide a window that contains at most one place where two neighbouring digits are equal; when a second such place appears, move the left end just past the first one

**Complexity.** O(n).

<!-- code: one_pair_window -->

## The general form

*Longest window with at most k "bad spots": sliding window that remembers the bad spots.*

- 2730 Find the Longest Semi-Repetitive Substring.
- 1004 Max Consecutive Ones III.

## Edge cases

- All digits the same (2).

## Related problems

- 1004.
