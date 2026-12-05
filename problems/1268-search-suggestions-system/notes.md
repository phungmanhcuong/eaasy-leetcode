## The task

As the user types `searchWord` one letter at a time, suggest after each letter up to **three** products
that start with what has been typed so far, choosing the alphabetically smallest ones.

## Background

**Sorting puts every prefix group together.** In a sorted list, all words that start with a given prefix
form one block, already in alphabetical order. So for each prefix:

1. binary-search the first word that is `≥ prefix`;
2. take up to three words from there, stopping when a word no longer starts with the prefix.

**A trie (prefix tree) is the classic autocomplete structure.** Insert the products in sorted order; every
node remembers the first three products that pass through it. Typing then just walks down one node per
letter. If a letter leads nowhere, every later answer is empty.

**Which to use.** The sorted list is shorter and uses no extra memory. The trie answers each letter in O(1)
and suits a long-running service with many searches.

**Related prefix problems:** 208 (implement a trie), 642 (design search autocomplete with ranking), 720,
1166.

## Approaches

### 1. Sort the products; for each typed prefix, binary-search its first position and take up to three products that start with it

**Complexity.** O(n log n) to sort, then O(log n) per letter (plus string comparisons).

**Choose it when** asked this question.

<!-- code: sorted_with_binary_search -->

### 2. Trie whose nodes store the three smallest products passing through them

**Complexity.** O(total letters) to build, O(1) per typed letter.

<!-- code: trie_with_suggestions -->

## The general form

*Prefix queries: a sorted list with binary search, or a trie.*

- 1268 Search Suggestions System.
- 208 Implement Trie.
- 642 Design Search Autocomplete System.
- 1166 Design File System, 720 Longest Word in Dictionary.

## Edge cases

- No product matches (empty lists from then on).
- Fewer than three matches.
- Duplicate products.
- A product equal to the typed prefix (it counts).

## Related problems

- 208 Implement Trie, 642, 720.
