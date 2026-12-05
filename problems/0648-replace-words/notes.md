## The task

A dictionary contains *roots*. In a sentence, replace every word that begins with a root by that root; if
several roots are prefixes of the word, use the **shortest**.

## Background

**"Which dictionary entries are prefixes of this word?" is the question a trie answers.** Insert all roots into
a trie, marking the node where each root ends. To process a word, walk down from the trie's root letter by
letter:

- a missing child means no root continues this way: keep the word;
- the **first** marked node reached is the **shortest** root that is a prefix: replace the word by the letters
  walked so far.

The walk reads at most as many letters as the shortest matching root (or until the mismatch), so the whole
sentence costs O(its length) after the O(dictionary size) construction.

**Without a trie: test prefixes against a hash set.** For each word try the prefixes of length 1, 2, … and
return the first one found in the set of roots. Each lookup hashes a prefix (O(length)), so a word costs
O(L²) for prefix lengths up to `L`; bounding the tried lengths by the longest root helps. Simple, and adequate
for the given sizes (roots up to 100 letters).

**Trie versus hash set.** A hash set answers "is this exact string present?"; a trie answers prefix questions
incrementally, sharing the work between prefixes of the same word and stopping at the first mismatch. Whenever
a problem says *prefix*, a trie is the first structure to consider (208, 211, 212, 677, 720, 745, 1268).

## Approaches

### 1. Trie of the roots; walk each word and stop at the first root end

**Complexity.** O(total length of the roots + length of the sentence).

**Choose it when** asked this question.

<!-- code: trie -->

### 2. Set of roots; test the prefixes of each word from the shortest

**Complexity.** O(length of the sentence × longest root) character operations.

**Choose it when** a short solution is enough for the input sizes.

<!-- code: prefix_set -->

## The general form

*Prefix queries against a dictionary: a trie.*

| Problem | Query |
|---|---|
| 208 Implement Trie | insert / search / startsWith |
| 648 Replace Words | shortest dictionary prefix of a word |
| 720 Longest Word in Dictionary | words all of whose prefixes are words |
| 677 Map Sum Pairs | sum of values under a prefix |
| 1268 Search Suggestions System | three smallest words under each prefix |
| 212 Word Search II | many words searched at once in a grid |
| 14 Longest Common Prefix | the common path from the root |

## Edge cases

- Several roots are prefixes of one word (the shortest).
- A root longer than the word (no replacement).
- A word that is itself a root.
- No root matches.

## Related problems

- 208 Implement Trie (Prefix Tree), 720 Longest Word in Dictionary, 677 Map Sum Pairs, 1268.
