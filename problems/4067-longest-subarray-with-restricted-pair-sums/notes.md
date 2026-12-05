## The task

A subarray is valid if no three different positions in it hold numbers with `a + b = c`. Return the longest valid subarray.

## Background

**Sliding window.** Removing numbers never creates a bad triple, so the longest valid subarray ending at each position can be found with a window that
only moves right.

**Only the new number can break it.** The window was valid before adding `v`, so any bad triple uses `v`: either `v` is the sum of two numbers inside,
or `v` plus a number inside equals another number inside. Values are at most 500, so with a count per value each check takes about 500 steps. Two
copies of the same value are needed when a triple uses that value twice (like `1 + 1 = 2`).

## Approaches

### 1. A smaller piece of a valid subarray is still valid, so slide a window; a new number can only break the rule together with numbers already inside, so check (with value counts, values are at most 500) whether it is the sum of two numbers inside, or plus one number inside makes another, and shrink from the left until it is fine

**Complexity.** O(n · 500).

<!-- code: window_with_value_counts -->

## The general form

*Longest window with no "bad" combination: slide, and test only combinations that use the new element.*

- 4067 Longest Subarray With Restricted Pair Sums.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- Equal numbers (`1, 1, 2` is a bad triple).

## Related problems

- 3.
