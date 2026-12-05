## The task

For each query word return its correction from a word list, by the first rule that applies:

1. an **exact** match → the query itself;
2. a match **ignoring case** → the first such word in the list;
3. a match ignoring case after replacing **vowels** (`a e i o u`) by arbitrary vowels → the first such word;
4. otherwise the empty string.

## Background

**One canonical key per equivalence, one table per key, consulted by priority.** Each rule is an equivalence
relation on words; equivalent words share a **canonical key**:

| Rule | Key |
|---|---|
| exact | the word |
| case-insensitive | lower-cased word |
| vowel errors | lower-cased word with every vowel replaced by `*` |

Build a hash table for each key from the word list, and answer each query with three look-ups.

**"First match in the list".** Insert with *put-if-absent* (`setdefault`) while reading the list in order, so
each key keeps the first word that produced it.

**Order of the rules matters.** An exact match wins even when an earlier word matches case-insensitively
(case 3); a case-insensitive match wins over a vowel match (case 6). The three tables must be queried in
sequence, not merged.

**Masking instead of enumerating.** The vowel rule could be implemented by generating all `5^v` vowel
variants of a query; replacing vowels by a wildcard symbol makes both sides meet at one key instead.

**The same design** (several normalisations of decreasing strictness) is how real spell-checkers, search
engines and fuzzy joins are layered; in this collection: 929 (e-mail canonical form), 49 (anagram key), 676
(magic dictionary: one letter replaced).

## Approaches

### 1. Three dictionaries: exact words, lower-cased words, and words with vowels masked; query them in that order

**Complexity.** O(total letters) time and space.

<!-- code: three_level_lookup -->

## The general form

See [problem 929](../0929-unique-email-addresses/README.md): canonical keys.

- 966 Vowel Spellchecker (three keys with priorities).
- 676 Implement Magic Dictionary, 720-style dictionary look-ups.
- 49 Group Anagrams, 249 Group Shifted Strings.
- 211 Design Add and Search Words Data Structure (wildcards in the query: trie search).

## Edge cases

- A query that matches exactly although an earlier word matches case-insensitively.
- Several words with the same key (the first wins).
- Consonant differences or different lengths (no match).
- `y` is not a vowel.

## Related problems

- 929 Unique Email Addresses, 676, 49 Group Anagrams.
