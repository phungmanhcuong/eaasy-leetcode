## The task

Design a dictionary with `addWord(word)` and `search(word)`, where a searched word may contain dots, and a dot
matches any single letter.

## Background

**A trie whose search can branch.** In the plain trie of
[problem 208](../0208-implement-trie-prefix-tree/README.md), a search follows exactly one path. A wildcard
breaks that: at a dot, **every** child is a possible continuation. The search becomes a depth-first search of
the trie guided by the pattern:

```text
match(pos, node):
    end of pattern:   is a word marked at this node?
    a letter:         follow that child, if it exists
    a dot:            try every existing child
```

It is the trie version of pattern matching with a single-character wildcard (compare `?` in problem 44). No
memo is needed: the state `(position, node)` is reached by at most one path, because trie nodes have one parent.

**The cost of wildcards.** Without dots a search is O(L). Each dot multiplies the number of live branches by up
to 26; a pattern of all dots visits every node at that depth. The problem limits dots to two per query, so the
worst case is 26² paths. The trie still prunes heavily: only branches that exist are followed, and a mismatch
ends a branch at once.

**A simpler structure that is often enough.** A dot matches exactly one letter, so only stored words **of the
same length** can match. Group the words by length, and for a query compare it with each candidate of that
length. With few words per length this is fast and trivial to get right; with many it degenerates to a scan,
which is where the trie wins.

**Design questions to ask.** What is frequent, adds or searches? How many wildcards per query? How long are the
words? The right structure follows from those answers; neither of the two is always better.

## Approaches

### 1. Trie; a dot branches into every child

**Complexity.** Add O(L). Search O(L) with no dots; with `d` dots up to 26^d paths of length L.

**Choose it when** asked this question, and when the dictionary is large.

<!-- code: trie_dfs -->

### 2. Words grouped by length, compared one by one

**Complexity.** Add O(L) (hashing). Search without dots O(L); with dots O(n_L · L) for the n_L words of that
length.

**Choose it when** the dictionary is small or queries rarely contain dots.

<!-- code: by_length -->

## The general form

See the trie table in problem 208. Searching a trie along several branches at once:

- 211: single-character wildcards.
- 212 Word Search II: the "pattern" is a walk in a grid.
- 676 Implement Magic Dictionary: exactly one character must differ: DFS with one "mismatch credit".
- 720 / 745 / 1032: other queries answered by walking or pre-annotating a trie.
- 421 Maximum XOR: at each bit, prefer the opposite branch.

## Edge cases

- A pattern of dots only (matches any word of that length, and nothing if no word has that length).
- A dot where the right continuation exists only on some branches.
- A prefix of a stored word (not a match).
- Searching an empty dictionary.

## Related problems

- 208 Implement Trie (Prefix Tree), 212 Word Search II, 676 Implement Magic Dictionary, 44 Wildcard Matching.
