## The task

Convert a sentence to "Goat Latin": a word starting with a vowel gets `ma` appended; a word starting with a
consonant has its first letter moved to the end, then `ma`; in addition the i-th word (1-indexed) gets `i`
letters `a` at the end.

## Background

A pure **string-building** exercise: split into words, transform each, join.

**Points to get right.**

- **Vowels in both cases.** `A`, `E`, `I`, `O`, `U` count: test membership in `"aeiouAEIOU"` (a set or
  `indexOf`).
- **The growing suffix.** Word `i` needs `i` copies of `a`. Keeping a suffix string that grows by one letter
  per word avoids rebuilding it.
- **Efficient concatenation.** Append the pieces to a `StringBuilder` (Java) or collect them in a list and
  `join` once (Python). Repeated `+=` on immutable strings is quadratic in the worst case.
- **Separators.** Put a space *before* every word except the first (or join at the end): no trailing space.

**Output size.** The suffixes add `1 + 2 + … + w` letters for `w` words: quadratic in the number of words
(at most 150 letters per word here): the output itself, not the algorithm, dominates.

## Approaches

### 1. Apply the three rules to each word in turn

**Complexity.** O(n + w²) time for `w` words (the size of the output).

<!-- code: transform_each_word -->

## The general form

*Split, transform each token, join:*

- 824 Goat Latin.
- 557 Reverse Words in a String III, 151 Reverse Words in a String.
- 1telephone-style formatting: 831 Masking Personal Information, 482 License Key Formatting.
- 1859 Sorting the Sentence, 2129 Capitalize the Title.
- 68 Text Justification (tokens with layout).

## Edge cases

- Upper-case vowels and consonants.
- One-letter words.
- A single word.

## Related problems

- 557 Reverse Words in a String III, 2129 Capitalize the Title, 831.
