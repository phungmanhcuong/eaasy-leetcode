## The task

Each letter has a Morse code. A word's *transformation* is the concatenation of its letters' codes **without
separators**. Count how many different transformations the given words have.

## Background

**Map each item to a canonical key, then count distinct keys.** The key here is the transformed string; a hash
set does the counting. The same two steps solve "how many groups of anagrams" (key = sorted letters, 49), "how
many distinct e-mail addresses" (key = normalised address, 929) and "how many distinct islands" (key =
normalised shape, 694).

**Why different words can collide.** Morse code without pauses between letters is **not uniquely decodable**:
`..` is `i`, and also `e` followed by `e`. Real Morse transmissions separate letters with a gap; the problem
deliberately omits it, which is what makes the count smaller than the number of words. (Compare with prefix
codes such as Huffman codes, which can be concatenated safely: 717 is a tiny prefix code.)

**Implementation.** A table of 26 strings indexed by `letter − 'a'`, a string builder per word, a set.

## Approaches

### 1. Translate every word and count the distinct translations

**Complexity.** O(total number of letters) time and space.

<!-- code: set_of_codes -->

## The general form

*Count distinct items after normalisation: a set of canonical keys.*

- 804 Unique Morse Code Words (key = concatenated code).
- 929 Unique Email Addresses (key = cleaned address).
- 49 Group Anagrams (key = sorted letters or letter counts).
- 893 Groups of Special-Equivalent Strings (key = sorted even and odd positions).
- 1941, 2053 (counting by a derived key).

## Edge cases

- Different words with the same code (`i` and `ee`).
- Duplicate words.
- A single word.

## Related problems

- 929 Unique Email Addresses, 49 Group Anagrams, 893 Groups of Special-Equivalent Strings.
