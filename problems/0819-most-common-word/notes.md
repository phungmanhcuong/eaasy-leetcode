## The task

Return the most frequent word of a paragraph that is not in the list of banned words. Words are
case-insensitive, punctuation is ignored, and the answer is in lower case; it is unique and exists.

## Background

**A three-stage text pipeline**: normalise, tokenise, count.

1. **Normalise.** Lower-case everything.
2. **Tokenise.** Treat **every non-letter as a separator**: not only spaces. `"b,b,b,c"` contains four words
   with no space at all, so splitting on whitespace and stripping punctuation from the ends is wrong.
   A regular expression (`[a-z]+`) or a character scan that flushes the current word at each non-letter both
   do it.
3. **Count** the words that are not banned (a hash set for the banned list, a hash map for the counts) and
   take the maximum.

**The last word.** A character scan must flush the word in progress when the text ends; appending one virtual
separator to the input (or looping to `length` inclusive) avoids a duplicated block of code after the loop.

**Tracking the maximum on the fly** saves the final pass; with a unique answer guaranteed, ties need no rule.

The same pipeline, with a different last stage, is word-frequency counting (192, 692), anagram grouping (49)
and uncommon words (884).

## Approaches

### 1. Lower-case, turn every non-letter into a separator, count the words that are not banned

**Complexity.** O(n + b) time and space.

<!-- code: normalise_and_count -->

## The general form

*Normalise → tokenise → aggregate:*

- 819 Most Common Word.
- 692 Top K Frequent Words, 347 Top K Frequent Elements.
- 884 Uncommon Words from Two Sentences.
- 929 Unique Email Addresses, 811 Subdomain Visit Count (other normalisations).
- 1078 Occurrences After Bigram, 1813 Sentence Similarity III (token-level scans).

## Edge cases

- Words separated by punctuation without spaces.
- Upper- and lower-case forms of the same word.
- The overall most frequent word is banned.
- Punctuation at the very start or end.

## Related problems

- 692 Top K Frequent Words, 884 Uncommon Words from Two Sentences, 347.
