## The task

Build a dictionary of distinct words. `search(word)` must return true if **changing exactly one letter** of
`word` gives a word of the dictionary.

## Background

"Differs in exactly one position" is Hamming distance 1 between strings of equal length.

**1. Compare directly.** Only words of the same length can match; group the dictionary by length and count the
mismatching positions against each candidate, stopping at 2. With 100 words of length ≤ 100 this is entirely
sufficient.

**2. Wildcard patterns (generalised neighbours).** Two words of equal length differ in at most one position
exactly when they share a pattern with that position blanked out: `hello` and `hallo` both match `h*llo`. Index
every dictionary word under its `L` patterns. A search generates the `L` patterns of the query and looks each
up in O(1).

*The trap: "exactly one", not "at most one".* If the query itself is in the dictionary, it matches all of its
own patterns without any change. So store **how many** words share each pattern and accept only if

```text
count > 1                       some other word shares the pattern
or count == 1 and the query is not in the dictionary
```

(Dictionary words are distinct, so two words with the same pattern differ exactly at the blank.)

This pattern index is the standard device for one-edit neighbourhoods: Word Ladder (127) uses it to find
adjacent words without comparing all pairs.

**3. A trie with one allowed mismatch** (DFS over the trie with a "mismatch already used" flag) is the third
classical answer; it shares prefixes among dictionary words and prunes early.

## Approaches

### 1. Group the words by length; a search counts mismatches against each word of the same length

**Complexity.** Search: O(number of words of that length × L).

**Choose it when** the dictionary is small.

<!-- code: compare_same_length -->

### 2. Index every word under its L patterns with one letter replaced by a wildcard

**Complexity.** Build O(total letters × L) for creating the pattern strings; search O(L²) (L patterns of
length L).

**Choose it when** there are many words or many searches.

<!-- code: wildcard_patterns -->

## The general form

*Find strings within one edit of a query: index by wildcard patterns, or search a trie with a budget.*

- 676 Implement Magic Dictionary (exactly one substitution).
- 127 Word Ladder, 126 (graph edges between words one substitution apart).
- 211 Design Add and Search Words Data Structure (wildcards in the query: trie DFS).
- 720, 648 (plain prefix queries on a trie).
- 161 One Edit Distance (insert / delete / replace between two given strings).

## Edge cases

- The query is in the dictionary and has no neighbour there (false).
- The query is in the dictionary and another word differs from it by one letter (true).
- A query of a length not present.
- Two or more differing letters.

## Related problems

- 127 Word Ladder, 211 Design Add and Search Words Data Structure, 208 Implement Trie, 161.
