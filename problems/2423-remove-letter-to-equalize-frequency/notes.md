## The task

You **must** remove exactly one letter from the word. Can every remaining letter then appear the same number of times?

## Background

**Just try it.** There are at most 26 different letters. Remove one copy of each in turn and check whether the remaining
counts (ignoring letters that are now gone) are all equal.

Trying beats a list of special cases here: cases like "one letter appears once more than the rest" or "one letter
appears exactly once" are easy to get wrong.

## Approaches

### 1. Try removing one copy of each letter; check whether all remaining letters then appear equally often

**Complexity.** O(26 · 26).

<!-- code: remove_each_letter -->

## The general form

*"After one change, is it balanced?": try every change if there are few.*

- 2423 Remove Letter To Equalize Frequency.
- 1224 Maximum Equal Frequency.

## Edge cases

- Only one kind of letter.
- Removing makes a letter disappear.

## Related problems

- 1224.
