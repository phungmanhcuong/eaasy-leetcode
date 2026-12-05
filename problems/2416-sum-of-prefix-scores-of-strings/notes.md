## The task

The *score* of a string is how many words have it as a prefix. For each word, add up the scores of all its non-empty
prefixes.

## Background

**A trie counts prefixes.** Insert every word. At each trie node, count how many words pass through it; that is exactly
the number of words with that prefix.

**A word's answer** is the sum of the counts along its own path in the trie.

## Approaches

### 1. Put every word into a trie and count, at each node, how many words pass through it; a word's score is the sum of the counts along its path

**Complexity.** O(total length).

<!-- code: counting_trie -->

## The general form

See [problem 208](../0208-implement-trie-prefix-tree/README.md): count words per prefix with a trie.

- 2416 Sum of Prefix Scores of Strings.
- 208 Implement Trie (Prefix Tree).

## Edge cases

- The same word twice.

## Related problems

- 208.
