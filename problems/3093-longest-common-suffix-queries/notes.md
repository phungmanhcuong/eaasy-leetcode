## The task

For each query word, find the container word with the longest common suffix. On ties, take the shortest container word; if still tied, the
earliest one. Return their indexes.

## Background

**Suffixes become prefixes when you read backwards.** Insert every container word backwards into a trie. Each node is then one possible
shared suffix.

**Remember the winner at each node.** While inserting, every node keeps the best container word passing through it (shortest, then
earliest). The root keeps the best word overall (for an empty shared suffix).

**Answering a query.** Walk its letters backwards down the trie as far as possible, and read that node's best word.

## Approaches

### 1. Insert every container word backwards into a trie, and remember at each node the best word passing through it (shortest, then earliest); a query walks its own reversed letters as far as it can and reads the best word there

**Complexity.** O(total length).

<!-- code: suffix_trie -->

## The general form

*Longest common suffix: a trie of reversed words, with the best answer stored at each node.*

- 3093 Longest Common Suffix Queries.
- 745 Prefix and Suffix Search.

## Edge cases

- No shared suffix (the best word overall).

## Related problems

- 745.
