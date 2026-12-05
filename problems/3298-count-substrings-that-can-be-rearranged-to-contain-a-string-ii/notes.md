## The task

Same as [problem 3297](../3297-count-substrings-that-can-be-rearranged-to-contain-a-string-i/README.md), with up to 10⁶ letters.

## Background

**Sliding window, counting starts.** For a fixed end, if a start works, every earlier start works too. Move the start right while the window
still has enough of every letter. After that, the starts `0 … left − 1` are exactly the ones that work.

## Approaches

### 1. For each end, move the start right while the window still has enough of every letter; then every start before that point gives a good substring ending here

**Complexity.** O(n + m).

<!-- code: shrink_window -->

## The general form

See [problem 2799](../2799-count-complete-subarrays-in-an-array/README.md): count windows that contain "enough": shrink while still enough,
add the number of earlier starts.

- 3298 Count Substrings That Can Be Rearranged to Contain a String II.
- 76 Minimum Window Substring.

## Edge cases

- No good substring (0).

## Related problems

- 3297, 76.
