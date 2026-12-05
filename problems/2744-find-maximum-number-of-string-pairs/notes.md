## The task

The words are all different and have 2 letters. Pair a word with another word that is its reverse. Return the most pairs.

## Background

**A set of words seen so far.** For each word, check if its reverse is already in the set. The words are all different,
so each word can be in at most one pair, and this count is the answer.

## Approaches

### 1. Go through the words; if a word's reverse was already seen, that is one pair; then remember the word

**Complexity.** O(n).

<!-- code: seen_reversed -->

## The general form

*Count pairs that match a rule: one pass with a set of earlier items.*

- 2744 Find Maximum Number of String Pairs.
- 1. Two Sum.

## Edge cases

- A word that is its own reverse, like `"zz"` (no partner).

## Related problems

- 1.
