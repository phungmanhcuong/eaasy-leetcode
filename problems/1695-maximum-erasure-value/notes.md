## The task

Erase one subarray whose numbers are all **different**; you score their sum. Return the best score.

## Background

**This is [problem 3](../0003-longest-substring-without-repeating-characters/README.md) with sums.** Grow a
window on the right. When the new number is already inside, shrink from the left until it is gone. All
numbers are positive, so the best window is simply the one with the largest sum seen.

## Approaches

### 1. Grow a window to the right; when a value repeats, shrink from the left until it is unique again; track the largest window sum

**Complexity.** O(n) time and space.

<!-- code: unique_window -->

## The general form

See [problem 3](../0003-longest-substring-without-repeating-characters/README.md): the longest (or heaviest)
window with no repeats.

- 1695 Maximum Erasure Value.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- All equal (a single number).
- All different (the whole array).

## Related problems

- 3.
