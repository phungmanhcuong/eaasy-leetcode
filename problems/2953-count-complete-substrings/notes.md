## The task

A substring is *complete* if every letter in it appears exactly `k` times, and every two neighbouring letters are at most 2 apart in
the alphabet. Count the complete substrings.

## Background

**Cut at big jumps.** If two neighbours are more than 2 apart, no complete substring can contain both. So cut the word there and
handle each piece on its own.

**Fix the number of different letters `d`.** Then a complete substring has length exactly `d · k`. So for each `d` from 1 to 26, slide
a window of that length. Keep a count per letter, and how many letters have exactly `k`. The window is complete when that number
is `d` (those `d` letters fill all `d · k` places).

## Approaches

### 1. Cut the word wherever neighbours differ by more than 2; inside a piece, a complete substring with d different letters has length exactly d * k; for each d from 1 to 26 slide a window of that length and check that every letter in it appears exactly k times

**Complexity.** O(26 · 26 · n) at most; O(26 n) with a smarter check.

<!-- code: windows_by_letter_count -->

## The general form

*"Every letter exactly k times": fix how many different letters there are, which fixes the window length.*

- 2953 Count Complete Substrings.
- 395 Longest Substring with At Least K Repeating Characters.

## Edge cases

- Letters far apart in the alphabet (only single letters count when `k = 1`).

## Related problems

- 395.
