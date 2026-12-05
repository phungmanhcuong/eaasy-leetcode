## The task

Initialised with a list of words, the checker receives letters one at a time; `query(letter)` returns
whether **some suffix** of the letters received so far is one of the words.

## Background

**Suffixes of the stream = prefixes of the reversed stream.** A trie answers prefix questions. So:

- insert every word **reversed** into a trie;
- on each query, walk the trie following the stream **backwards** from the newest letter; if a node marking
  the end of a word is reached, a word ends exactly at the current letter.

The walk stops as soon as the trie has no matching child, and after at most `longest word` steps: letters
older than that can never be part of a match, so only a bounded tail of the stream needs to be kept.

**Cost.** O(L) per query for maximum word length `L` (≤ 200), independent of the number of words.

**Alternative: Aho-Corasick.** Build the trie of the words *forwards* with failure links; the automaton
then processes each letter in amortised O(1) and reports whether any word ends there. It is the optimal tool
for multi-pattern matching on a stream; the reversed trie is the simpler answer that fits these limits.

**Alternative: active trie positions.** Keep the set of trie nodes reached by all currently matching
partial words and advance all of them per letter: correct, but the set can grow to O(L).

**Reversal as a trick for suffix queries:** 745 (prefix and suffix search), 336 (palindrome pairs), 820
(short encoding of words: suffix trie), 1268-style prefix search by a plain trie.

## Approaches

### 1. Store the words reversed in a trie; on each query walk the trie along the stream backwards

**Complexity.** O(longest word) per query; O(total letters) to build.

<!-- code: reversed_trie -->

## The general form

*Multi-pattern matching against a growing text:*

- 1032 Stream of Characters (reversed trie; Aho-Corasick).
- 208 Implement Trie, 211 Design Add and Search Words Data Structure.
- 820 Short Encoding of Words (suffix sharing via reversed words).
- 745 Prefix and Suffix Search.
- 139 Word Break (which words end at each position).

## Edge cases

- A word that is a suffix of another word.
- Overlapping occurrences (`aa` in `aaa`).
- A stream much longer than the longest word.
- Single-letter words.

## Related problems

- 208 Implement Trie, 820, 745, 139 Word Break.
