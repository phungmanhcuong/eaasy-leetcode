## The task

Return the largest number of vowels in any substring of length `k`.

## Background

**Fixed-size sliding window.** Moving the window one step adds one letter on the right and removes one on the
left, so the vowel count changes by at most 1 each step. O(n) instead of recounting every window.

## Approaches

### 1. Slide a window of length k, adding the vowel that enters and removing the one that leaves

**Complexity.** O(n) time, O(1) space.

<!-- code: window_count -->

## The general form

*Best window of fixed length: update the window's value as it slides.*

- 1456 Maximum Number of Vowels in a Substring of Given Length.
- 643 Maximum Average Subarray I.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- No vowels (0).
- `k` equal to the length.

## Related problems

- 643, 1423.
