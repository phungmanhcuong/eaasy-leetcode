## The task

Count the substrings in which at least one letter appears at least `k` times.

## Background

**Keep the window "not yet good".** Grow the window to the right. Only the new letter can reach `k` copies. When it does, move the start right
until it is below `k` again. Every start before the new start made a good substring with this end, so add that number.

## Approaches

### 1. Adding a letter can only push that letter to k copies; when it does, move the start right until it drops below k again; every start before the new start gives a good substring

**Complexity.** O(n).

<!-- code: shrink_on_k -->

## The general form

See [problem 2799](../2799-count-complete-subarrays-in-an-array/README.md): count windows that are "good enough": shrink while good, add
the starts before the left edge.

- 3325 Count Substrings With K-Frequency Characters I.
- 1358 Number of Substrings Containing All Three Characters.

## Edge cases

- `k = 1` (every substring).

## Related problems

- 1358.
