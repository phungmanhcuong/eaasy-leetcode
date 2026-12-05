## The task

Implement a **trie** (prefix tree) with three operations on lowercase words: `insert(word)`, `search(word)`
(was exactly this word inserted?) and `startsWith(prefix)` (does any inserted word begin with this prefix?).

## Background

**A tree in which a path spells a string.** Each edge carries a letter; the path from the root to a node spells a
prefix. Words that share a prefix share the corresponding path, which is where the name *prefix tree* comes from.

```text
insert "car", "card", "cat", "dog"

root ─ c ─ a ─ r* ─ d*
        │    └─ t*
        └ d ─ o ─ g*            * = a word ends here
```

**A node needs two things:** links to children (one per possible next letter) and a flag "a word ends here".
The flag is essential: after inserting `card`, the path for `car` exists, but `car` is a word only if it was
inserted too. `search` checks the flag; `startsWith` only checks that the path exists.

**Costs.** Every operation walks one node per character: **O(L) for a word of length L, independent of how many
words are stored.** A hash set also finds a whole word in O(L), but it cannot answer prefix questions at all;
a sorted list answers them in O(L log n). The trie's strengths are prefix queries and walking it *together with*
another process (a grid search, a stream of characters, a bitwise greedy choice).

**How to store the children.**

| Representation | Lookup | Memory per node |
|---|---|---|
| array of alphabet size (26) | one index | 26 references, most of them empty |
| hash map | one hash lookup | proportional to the actual children |

Arrays are fastest for small fixed alphabets; maps are the choice for large or unknown alphabets (Unicode,
arbitrary tokens).

**One helper serves two operations.** `search` and `startsWith` both "walk the path of a string and report the
node reached"; they differ only in what they ask of that node. Factoring the walk out removes duplicate code and
the bugs that come with it.

## Approaches

### 1. Nodes with an array of 26 children

**Complexity.** O(L) per operation. Memory up to 26 references per node.

**Choose it when** the alphabet is small and fixed, as here.

<!-- code: array_children -->

### 2. Nodes with a map of children

**Complexity.** O(L) per operation with hashing. Memory proportional to the number of edges.

**Choose it when** the alphabet is large or sparse. In Python a dictionary of dictionaries is the idiomatic
trie.

<!-- code: map_children -->

## The general form

*Store a set of strings so that it can be explored prefix by prefix:*

| Problem | What the trie adds |
|---|---|
| 208 Implement Trie | the structure itself |
| 211 Design Add and Search Words | a wildcard: branch into all children |
| 212 Word Search II | walk the trie and a grid together |
| 14 Longest Common Prefix, 720 Longest Word in Dictionary | follow nodes with special properties |
| 1268 Search Suggestions System, 642 Autocomplete | collect the words below a node |
| 677 Map Sum Pairs, 1804 Implement Trie II | counters or sums stored in the nodes |
| 421 Maximum XOR of Two Numbers | a binary trie over bits, greedy choice of the opposite bit |
| 139 / 140 Word Break | all dictionary words starting at a position, in one walk |

## Edge cases

- A word that is a prefix of another word (the end flag).
- Searching a prefix that was never inserted as a word.
- Inserting the same word twice.
- Queries longer than any stored word.

## Related problems

- 211 Design Add and Search Words Data Structure, 212 Word Search II, 1268 Search Suggestions System,
  421 Maximum XOR of Two Numbers in an Array.
