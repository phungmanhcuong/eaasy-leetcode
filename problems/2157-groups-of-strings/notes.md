## The task

Each word has no repeated letters, and only its set of letters matters. Two words are *connected* if one can be turned
into the other by adding one letter, removing one letter, or replacing one letter. Connected words form groups (through
chains). Return the number of groups and the size of the largest.

## Background

**A word is a 26-bit mask.** Comparing every pair of words (up to 2 · 10⁴ words) is too slow, so connect words through
lookups instead, with union-find.

- **Add or remove a letter:** for each letter in a word, remove it and look the smaller mask up among the words.
  (Adding is the same link seen from the other word.)
- **Replace a letter:** two words are one replacement apart exactly when removing one letter from each gives the same
  smaller mask. So store each "mask minus one letter" as a helper key, and join words that reach the same key.
- **Equal masks** are connected too (replace a letter by itself).

## Approaches

### 1. Each word is a set of letters (a bitmask); join words whose masks differ by one added or removed letter; for 'replace one letter', join each word to a helper key 'mask with one letter removed', so two words meet there if they share it

**Complexity.** O(n · 26 · α(n)).

<!-- code: masks_union_find -->

## The general form

*"One edit apart" links among many items: generate each item's edited forms and meet through a map, not through all pairs.*

- 2157 Groups of Strings.
- 127 Word Ladder.
- 2135 Count Words Obtained After Adding a Letter.

## Edge cases

- Words with the same letters in a different order.

## Related problems

- 127, 2135.
