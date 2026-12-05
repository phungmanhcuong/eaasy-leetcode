## The task

Words are encoded as one reference string of words each terminated by `#`, plus an index per word: the word is
read from its index up to the next `#`. Return the length of the shortest reference string that can encode all
the given words.

## Background

**When can two words share space?** Reading from an index runs **to the next `#`**, so a word can reuse
another word's characters only if it is a **suffix** of that word: `me` is read inside `time#` starting at
index 2. A word that is not a suffix of any other word needs its own `word#` segment.

```text
answer = Σ (len(w) + 1)   over the distinct words that are not a proper suffix of another word
```

**Approach 1: eliminate suffixes with a set.** Put all words in a set (duplicates vanish). For every word,
remove each of its proper suffixes from the set. Whatever remains is needed. Words are at most 7 letters long,
so each has at most 6 proper suffixes: O(total letters × L).

**Approach 2: a trie of reversed words.** "Suffix of" becomes "prefix of" when the words are reversed, and
prefixes are what a trie shares. Insert every reversed word; a word is a suffix of another exactly when its
end node has **children**. The needed words are those ending at **leaves**; sum their lengths + 1. One pass
over the letters, no substring creation: the scalable version.

**Reverse-and-trie** is the standard handling of suffix conditions (1032 stream of characters, 745 with the
wrapped word, 1065). Its sibling idea, sorting the reversed words so that related words become neighbours,
also solves this problem.

**Common mistakes.** Treating substrings or prefixes as shareable (`e` inside `feipyxx`, `tim` in `time`:
neither can be read up to a `#`); counting duplicate words twice.

## Approaches

### 1. Put all words in a set and delete every proper suffix of every word; what remains must be written out

**Complexity.** O(total letters × L) time, O(total letters) space.

**Choose it when** asked this question.

<!-- code: remove_proper_suffixes -->

### 2. Insert the reversed words into a trie; only the words ending at leaves are needed

**Complexity.** O(total letters) time and space.

**Choose it when** words are long.

<!-- code: reversed_trie_leaves -->

## The general form

See the trie table in [problem 648](../0648-replace-words/README.md).

*Suffix relations between words: reverse the words and use prefix tools.*

- 820 Short Encoding of Words (drop words that are suffixes of others).
- 1032 Stream of Characters (match suffixes of a stream: reversed trie).
- 745 Prefix and Suffix Search.
- 1408 String Matching in an Array (substrings rather than suffixes).
- 14 Longest Common Prefix (the prefix counterpart).

## Edge cases

- Duplicate words.
- A chain `abc`, `bc`, `c` (only the longest is written).
- A short word that occurs inside another but not at its end.
- A word that is a prefix of another (no sharing).

## Related problems

- 1032 Stream of Characters, 208 Implement Trie, 745 Prefix and Suffix Search, 1408.
