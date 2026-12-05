## The task

A word is *good* if it can be formed from the letters of `chars`, each letter used at most once **per
word**. Return the total length of the good words.

## Background

**Multiset containment.** A word can be formed iff, for every letter, the word needs no more copies than
`chars` provides:

```text
count_word[c] ≤ count_chars[c]   for all 26 letters
```

Count `chars` once; for each word count its letters (stopping at the first letter that exceeds the supply).
The letters are **not consumed** across words: every word is tested against the full supply.

**`Counter` subtraction.** In Python, `Counter(word) − Counter(chars)` keeps only the positive
differences: it is empty exactly when the word is covered.

**The same test** decides 383 (ransom note), 242 (anagram: equality instead of ≤), 748 (shortest completing
word), 916 (word subsets: many requirements merged), 1189 (how many copies of a word can be formed:
division of counts).

## Approaches

### 1. Count the available letters once; a word is good if it needs no letter more often than available

**Complexity.** O(total letters) time, O(1) space.

<!-- code: count_and_compare -->

## The general form

See [problem 748](../0748-shortest-completing-word/README.md): multiset containment by letter counts.

- 1160 Find Words That Can Be Formed by Characters.
- 383 Ransom Note.
- 1189 Maximum Number of Balloons (how many times).
- 916 Word Subsets, 1002 Find Common Characters.

## Edge cases

- A word needing a letter twice when only one is available.
- No good word (0).
- The same word listed twice (counted twice).

## Related problems

- 383 Ransom Note, 1189, 242 Valid Anagram.
