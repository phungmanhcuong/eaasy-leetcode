## The task

For every occurrence of the word pair `first second` in the text, report the word that immediately follows
it.

## Background

**Tokenise, then slide a window of three words.** Split the text on spaces; for each index `i ≥ 2`, if
`words[i−2] == first` and `words[i−1] == second`, output `words[i]`.

**Work on words, not characters.** Searching the raw string for `"first second "` matches inside longer
words (`"ab c"` inside `"cab c"`) and mishandles overlapping occurrences. Whole-token comparison avoids
both problems.

**Overlaps are natural.** In `"we will we will rock you"` the third word of one match is the first word of
the next; scanning all triples handles it.

**Sliding windows over tokens** are the basis of n-gram counting; with a hash map from `(first, second)` to
followers this becomes a bigram language model (compare 1418-style tabulations, 692 top-k frequent words).

## Approaches

### 1. Split the text into words and report every word that follows the pair (first, second)

**Complexity.** O(n) time and space.

<!-- code: scan_word_triples -->

## The general form

*Fixed-size windows over a token sequence:*

- 1078 Occurrences After Bigram.
- 692 Top K Frequent Words, 819 Most Common Word (token counting).
- 187 Repeated DNA Sequences (windows of characters).
- 58 Length of Last Word, 151 Reverse Words in a String (tokenising).

## Edge cases

- The pair at the very end (no third word).
- Overlapping occurrences.
- `first == second`.
- Fewer than three words.

## Related problems

- 692, 819, 151.
