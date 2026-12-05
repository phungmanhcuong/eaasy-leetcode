## The task

Return the words that can be typed using letters from **one row** of an American keyboard (`qwertyuiop`,
`asdfghjkl`, `zxcvbnm`), in their original order. Case does not matter.

## Background

A classification exercise: assign every letter a class (its row) and check that a word's letters all belong to
the same class.

**Lookup table.** Precompute `row[letter]` once (26 entries). A word passes when every letter's row equals the
row of its first letter. The table turns "which row contains this letter?" into an O(1) array access; building
it from the three row strings avoids typing 26 assignments by hand.

**Set formulation.** A word passes when the **set of its letters is a subset** of one of the three row sets.
With letters encoded as bits (problem 318), the subset test is `(word & row) == word`.

**Details.** Compare case-insensitively (lower-case a copy) and return the words **as given**, in input order.

Small as it is, the problem shows the standard move for questions about categories of characters: replace
repeated membership tests in strings by a precomputed table or set.

## Approaches

### 1. Map every letter to its keyboard row; a word passes if all its letters have the same row

**Complexity.** O(total length of the words), O(1) extra space.

**Choose it when** asked this question.

<!-- code: row_of_each_letter -->

### 2. A word passes if its set of letters is a subset of one row

**Complexity.** O(total length), O(1) extra space.

**Choose it when** you want the set / bitmask formulation.

<!-- code: subset_of_a_row -->

## The general form

*Classify characters with a lookup table or a set, then test a word:*

- 500 Keyboard Row.
- 1160 Find Words That Can Be Formed by Characters, 383 Ransom Note (counts instead of classes).
- 1684 Count the Number of Consistent Strings (subset of an allowed set: bitmask).
- 804 Unique Morse Code Words, 1309 (table-driven translation).
- 318 Maximum Product of Word Lengths (letter sets as bitmasks).

## Edge cases

- Mixed upper and lower case.
- A single letter (always valid).
- A word that fails only at its last letter.
- No valid word (an empty result).

## Related problems

- 1684 Count the Number of Consistent Strings, 318 Maximum Product of Word Lengths, 804, 1160.
