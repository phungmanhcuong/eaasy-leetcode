## The task

Does the sentence use every letter from `a` to `z` at least once?

## Background

**Collect the letters in a set** (or a 26-bit mask) and check that all 26 are there.

## Approaches

### 1. The sentence is a pangram when its set of letters has all 26

**Complexity.** O(n).

<!-- code: all_letters -->

## The general form

*"Contains every item of a small alphabet": a set or a bitmask.*

- 1832 Check if the Sentence Is Pangram.
- 1684 Count the Number of Consistent Strings.

## Edge cases

- Fewer than 26 letters in total (false).

## Related problems

- 1684.
