## The task

Build a dictionary from a list of words. `f(pref, suff)` returns the **largest index** of a word that has the
prefix `pref` **and** the suffix `suff`, or −1.

## Background

A trie answers prefix queries; a trie of reversed words answers suffix queries. Combining both conditions is
the difficulty: intersecting two candidate sets per query is too slow. Words are short here (at most 7
letters), which permits **precomputing every combination**.

**1. A hash map of all (prefix, suffix) pairs.** A word of length `L` has `L` non-empty prefixes and `L`
non-empty suffixes: `L²` pairs (at most 49). Store, for every pair of every word, the word's index; processing
the words in order makes later (larger) indices overwrite earlier ones. A query is a single lookup.

**2. One trie for both conditions: wrap the word.** For a word `w`, insert the strings

```text
suffix + "{" + w            for every suffix of w (including the empty one)
```

`apple` yields `{apple`, `e{apple`, `le{apple`, `ple{apple`, … A query `(pref, suff)` then becomes an ordinary
**prefix search** for `suff + "{" + pref`: any inserted string starting with it comes from a word that ends
with `suff` (the part before the separator is a complete suffix) and starts with `pref`. Each trie node keeps
the largest word index that passed through it, so the query returns immediately.

The separator `{` is the character right after `z` in ASCII: convenient for an array of 27 children, and it
cannot occur in a word.

**Trading preprocessing for query time.** Both solutions spend O(L²) insertions per word to make queries
O(L). When words are long, that is unaffordable and one keeps a prefix trie and a suffix trie with index lists
and intersects, or uses a single trie over paired characters.

## Approaches

### 1. Hash map from every (prefix, suffix) pair of every word to the largest index

**Complexity.** Build: n·L² pairs, each a string of length O(L). Query: one hash lookup.

**Choose it when** words are short; the least code.

<!-- code: pair_hash_map -->

### 2. Trie of the strings suffix + '{' + word, each node storing the largest index below it

**Complexity.** Build O(n·L²) characters; query O(|pref| + |suff|).

**Choose it when** you want the trie formulation; shares storage between words.

<!-- code: wrapped_word_trie -->

## The general form

See the trie table in [problem 648](../0648-replace-words/README.md).

*Turn a two-sided condition into a one-sided one by re-encoding the keys:*

- 745 Prefix and Suffix Search (suffix + separator + word).
- 336 Palindrome Pairs (look up reversed halves).
- 1554 Strings Differ by One Character (wildcard at each position).
- 676 Implement Magic Dictionary (patterns with one blank).
- 211 Design Add and Search Words Data Structure.

## Edge cases

- Several words match (the largest index, including duplicates of the same word).
- Prefix and suffix overlapping inside the word; either equal to the whole word.
- A prefix longer than every word (−1).
- One-letter words.

## Related problems

- 208 Implement Trie (Prefix Tree), 211, 336 Palindrome Pairs, 677 Map Sum Pairs.
