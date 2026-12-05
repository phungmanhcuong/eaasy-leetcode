## The task

Count the substrings made only of vowels that contain all five vowels.

## Background

**The word has at most 100 letters,** so check every start: grow the substring while it stays all vowels, and count
it once the set of seen vowels has five letters.

A faster O(n) way uses a sliding window ("at most k" counting), but it is not needed here.

## Approaches

### 1. For each start, extend the substring while the letters are vowels; count it once all five vowels have appeared

**Complexity.** O(n²).

<!-- code: grow_from_each_start -->

## The general form

*Substrings containing every required letter: grow from each start, or use a sliding window.*

- 2062 Count Vowel Substrings of a String.
- 1358 Number of Substrings Containing All Three Characters.

## Edge cases

- No vowels.

## Related problems

- 1358.
