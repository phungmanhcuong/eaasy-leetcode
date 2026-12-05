## The task

You may change at most `k` answers (T ↔ F). Return the longest block of equal answers you can make.

## Background

**This is [problem 1004](../1004-max-consecutive-ones-iii/README.md) twice.** For a block of all T, the window may
contain at most `k` F's (they get flipped); likewise for all F. Run a sliding window for each and take the better.

## Approaches

### 1. For each letter (T and F), find the longest window with at most k of the other letter (those get flipped); take the better

**Complexity.** O(n).

<!-- code: window_per_letter -->

## The general form

See [problem 1004](../1004-max-consecutive-ones-iii/README.md): the longest window with at most k "bad" items.

- 2024 Maximize the Confusion of an Exam.
- 1004 Max Consecutive Ones III.
- 424 Longest Repeating Character Replacement.

## Edge cases

- `k` large enough to flip everything.

## Related problems

- 1004, 424.
