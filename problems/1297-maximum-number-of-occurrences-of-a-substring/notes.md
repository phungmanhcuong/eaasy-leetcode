## The task

Count how often each substring occurs (overlaps allowed), considering only substrings with

- at most `maxLetters` different letters, and
- length between `minSize` and `maxSize`.

Return the highest count.

## Background

**Longer substrings never occur more often than their beginnings.** Every time a substring of length `L > minSize`
appears, its first `minSize` letters appear at the same place. That shorter substring also has at most as
many different letters, so it is valid too. So the best count is always achieved by some substring of
length exactly `minSize`. `maxSize` does not matter at all.

**Then it is easy.** Slide a window of length `minSize` over the string, keep the number of different
letters in it, and count each valid window in a hash map. Return the largest count.

**Lesson.** Before searching over a range of sizes, check whether one end of the range is always at least as
good. Here the shortest allowed length wins.

**Related:** 187 (repeated DNA sequences: fixed-length windows), 1044, 340.

## Approaches

### 1. Only substrings of length minSize need to be counted; slide a window of that length, keep the distinct-letter count, and tally the valid ones

**Complexity.** O(n · minSize) time (building the substrings), O(n · minSize) space.

<!-- code: count_min_size_windows -->

## The general form

*Count fixed-length substrings with a sliding window and a hash map.*

- 1297 Maximum Number of Occurrences of a Substring.
- 187 Repeated DNA Sequences.
- 1876 Substrings of Size Three with Distinct Characters.
- 438 Find All Anagrams in a String.

## Edge cases

- No valid window (0).
- The string shorter than `minSize`.
- Overlapping occurrences.

## Related problems

- 187, 1876, 438.
