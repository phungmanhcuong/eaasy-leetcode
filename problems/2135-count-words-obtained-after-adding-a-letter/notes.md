## The task

From a start word you may add one new letter (not already in it) and then rearrange the letters any way you like. Count
the target words that can be made from some start word. No word has repeated letters.

## Background

**Order does not matter, so a word is just its set of letters.** With no repeats, a 26-bit mask describes it.

**Go backwards from each target.** Remove one of its letters; if the result is the mask of a start word, the target can
be made. That is at most 26 lookups per target, instead of comparing every pair of words.

## Approaches

### 1. Letters never repeat in a word, and the order can be rearranged, so a word is just its set of letters (a 26-bit mask); a target works if removing one of its letters gives the mask of some start word

**Complexity.** O((n + m) · 26).

<!-- code: remove_one_letter -->

## The general form

*Sets of letters: bitmasks; "one change apart": try each single change on one side and look it up.*

- 2135 Count Words Obtained After Adding a Letter.
- 1178 Number of Valid Words for Each Puzzle.

## Edge cases

- A target the same length as a start word (a letter must be added).

## Related problems

- 1178.
