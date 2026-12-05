## The task

Return the longest word in the list that can be **built one letter at a time** from other words of the list:
every prefix of it (of length 1, 2, …) must also be in the list. Ties go to the alphabetically smallest word;
if no word qualifies return `""`.

## Background

**A word is buildable iff the word minus its last letter is buildable** (the empty string being buildable).
This recursive definition suggests processing words so that a word's prefix is handled before the word.

**Sorting does exactly that.** In alphabetical order a prefix always comes before any word it is a prefix of
(`"ap" < "app" < "apple"`). So: sort, keep a set of buildable words, and admit a word when its parent
(`w[:-1]`) is in the set. While scanning, keep the longest admitted word; updating only on a **strictly**
longer word resolves ties correctly, because among words of equal length the alphabetically smallest is met
first.

(Sorting by length works as well; then the tie-break needs an explicit comparison.)

**The trie view.** Insert all words into a trie, marking word ends. A buildable word is a path from the root
on which **every node is a word end**. A DFS or BFS from the root that only steps into children marked as word
ends visits exactly the buildable words. Visiting children in alphabetical order (or comparing explicitly)
handles the tie-break.

**Comparison.** The set version costs O(n log n) string comparisons for the sort plus a substring per word;
the trie is linear in the total number of letters and shares the prefixes. Both fit this input size easily;
the trie generalises to "all prefixes must be present" style queries (1858 Longest Word With All Prefixes is
the same problem).

## Approaches

### 1. Sort the words; a word is buildable when the word without its last letter is buildable

**Complexity.** O(n log n) comparisons of strings of length L.

**Choose it when** asked this question.

<!-- code: sorted_buildable_set -->

### 2. Trie of all words; search only through nodes that end a word

**Complexity.** O(total letters).

**Choose it when** the prefix structure should be explicit.

<!-- code: trie_dfs -->

## The general form

See the trie table in [problem 648](../0648-replace-words/README.md).

*Words built from other words of the same list:*

- 720 Longest Word in Dictionary (add one letter at the end).
- 1048 Longest String Chain (insert one letter anywhere: DP over lengths).
- 472 Concatenated Words, 139 Word Break (concatenations: DP over split points).
- 524 Longest Word in Dictionary through Deleting (subsequence test).
- 1858 Longest Word With All Prefixes.

## Edge cases

- No one-letter word (answer `""`).
- A chain with a missing link (stops there).
- Several longest words (alphabetical order).
- Duplicates of a word.

## Related problems

- 1048 Longest String Chain, 472 Concatenated Words, 208 Implement Trie, 648 Replace Words.
