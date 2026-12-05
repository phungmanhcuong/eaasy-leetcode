## The task

Return the position (counting from 1) of the first word in the sentence that **starts with** `searchWord`,
or −1.

## Background

**Split into words and test each one's beginning.** Appearing in the middle of a word does not count.

## Approaches

### 1. Split the sentence and return the 1-based index of the first word that starts with searchWord

**Complexity.** O(total length).

<!-- code: first_prefix_word -->

## The general form

*Prefix tests on words; for many queries, a trie.*

- 1455 Check If a Word Occurs As a Prefix of Any Word in a Sentence.
- 2185 Counting Words With a Given Prefix.
- 208 Implement Trie.

## Edge cases

- The search word inside a word (does not count).
- No match (−1).

## Related problems

- 2185, 208.
