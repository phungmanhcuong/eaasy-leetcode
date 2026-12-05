## The task

Given a grid of letters and a list of words, return every word that can be spelled by a path of horizontally or
vertically adjacent cells using no cell twice.

## Background

**One word at a time is too slow.** Problem 79 searched the grid for a single word. Doing that for each of up to
30 000 words repeats almost the same exploration again and again: paths that spell `oat` are explored for `oat`,
for `oath`, for `oaths`, …

**Search all words at once with a trie.** Put the words into a trie (problem 208). Then run **one** depth-first
search over the grid and let a pointer walk down the trie in step with the path:

```text
search(cell, trie node):
    child = node.children[letter of the cell]        # no such child: no word continues this way → stop
    if a word ends at child: report it
    mark the cell; search the four neighbours with `child`; unmark the cell
```

The trie turns "does any word start with the letters on my path?" into a single child lookup, so the path is
abandoned the moment it stops being a prefix of some word. Shared prefixes are explored once for all the words
that have them. This is the technique of walking two structures together, announced in problems 208 and 211.

**Two prunings that make the difference on hard tests.**

- **Report once.** Store the word at its end node and clear it when found; the same word reached by another path
  is not reported again, and no set of results is needed.
- **Cut dead branches.** After a word is found it need not be looked for again. Keep in each trie node a counter
  of the words below it that are still missing; when it drops to zero the branch is never entered again. On a
  board full of one letter this turns an exponential number of repeated walks into a single one per word.
  (Removing empty child nodes from the trie achieves the same.)

**Marking visited cells** in the board itself and restoring them afterwards is the backtracking of problem 79.
No memo is possible: the state includes the set of used cells.

## Approaches

### 1. Walk the grid and a trie of the words together, pruning used branches

**Complexity.** Building the trie is linear in the total length of the words. The search is bounded by
O(m·n·4·3^(L−1)) for the longest word length L (first step 4 directions, then at most 3), and in practice much
less because of the pruning.

<!-- code: trie_backtracking -->

## The general form

*Match many patterns at once by walking a trie alongside the data:*

- 212 Word Search II (data: grid paths).
- 139 / 140 Word Break, 472 Concatenated Words (data: positions in a string).
- 1032 Stream of Characters (data: a stream read backwards; trie of reversed words).
- 336 Palindrome Pairs, 745 Prefix and Suffix Search: tries with extra information in the nodes.
- Aho-Corasick: a trie with failure links, the general tool for finding all words of a set in a text in linear
  time.

## Edge cases

- A word that is a prefix of another word (both must be reported).
- A word that can be spelled along several paths (reported once).
- Words longer than the number of cells.
- A board of one repeated letter with many candidate words (worst case without pruning).

## Related problems

- 79 Word Search, 208 Implement Trie (Prefix Tree), 211 Design Add and Search Words Data Structure,
  1032 Stream of Characters.
