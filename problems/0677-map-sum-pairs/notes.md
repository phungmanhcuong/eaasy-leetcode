## The task

Implement a map from strings to integers with `insert(key, val)` (overwriting an existing key) and
`sum(prefix)`: the sum of the values of all keys that start with `prefix`.

## Background

**A trie node represents a prefix.** All keys starting with a prefix live in the subtree below that prefix's
node. If each node stores the **sum of the values in its subtree**, a query walks down the prefix and reads one
number: O(length of the prefix), independent of the number of keys.

**Keeping the sums correct: add the delta.** Inserting a key adds its value to every node on its path. When the
key already exists, the path must change by `new − old`, so the structure also keeps a plain map
`key → current value` to know the old value:

```text
delta = val − values.get(key, 0)
add delta to every node on the path of key
```

Forgetting the overwrite case (adding `val` again) is the standard bug.

**Storing an aggregate in every node** (a count, a sum, a maximum, the best three words) is what turns a trie
from a set into an index: 1268 (suggestions), 1804 (counts of words and prefixes), 745 (largest index under a
prefix + suffix key), 421 (bitwise trie).

**Without a trie.** A hash map of keys with a scan on every `sum` costs O(number of keys × prefix length) per
query; a second map from **every prefix** to its sum (updated by the same delta rule) gives O(L) queries
without building nodes, at the price of O(L²) characters per insert.

## Approaches

### 1. Trie whose nodes store the sum of all values below them; an overwrite adds the difference

**Complexity.** O(L) per insert and per sum.

**Choose it when** asked this question.

<!-- code: trie_prefix_sums -->

### 2. Hash map of keys; a sum scans every key for the prefix

**Complexity.** insert O(1); sum O(number of keys × L).

**Choose it when** there are few keys (50 here).

<!-- code: hash_map_scan -->

## The general form

See the trie table in [problem 648](../0648-replace-words/README.md).

*Aggregates over all keys with a given prefix: store the aggregate in the trie nodes and update it along the
path.*

- 677 Map Sum Pairs (sum; delta on overwrite).
- 1804 Implement Trie II (counts of words and of prefixes; decrement on erase).
- 1268 Search Suggestions System (the smallest words below each node).
- 745 Prefix and Suffix Search (the largest index).
- 307 Range Sum Query - Mutable (the same "update by the difference" idea on a Fenwick tree).

## Edge cases

- Overwriting a key (the old value must not be counted any more).
- A prefix that matches nothing (0).
- A prefix equal to a whole key; a prefix longer than every key.

## Related problems

- 208 Implement Trie (Prefix Tree), 648 Replace Words, 1804 Implement Trie II, 211.
