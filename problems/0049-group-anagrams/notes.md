## The task

Group the strings of a list so that each group holds strings that are anagrams of each other (the same letters,
each the same number of times). Order of groups and inside groups is free.

## Background

**Group by a canonical form.** "Is an anagram of" is an *equivalence relation*: it splits the strings into
classes. The standard way to group by an equivalence is to compute for each item a **canonical key**, a value
that is identical for all members of a class and different between classes, and collect the items in a hash map
under that key. One pass, no pairwise comparisons (which would be O(n²)).

For anagrams two natural keys exist:

| Key | Why it is canonical | Cost per string of length k |
|---|---|---|
| the letters in sorted order | sorting forgets the order and keeps the multiset | O(k log k) |
| the 26 letter counts | the multiset written as a vector | O(k + 26) |

**Keys must be hashable and unambiguous.** A Java `int[]` or a Python `list` cannot serve as a map key (arrays
hash by identity; lists are unhashable): convert to a `String` or a `tuple`. When counts are joined into a string
a separator is required: without one, counts (1, 11) and (11, 1) both read "111".

## Approaches

### 1. Group by the sorted letters

**Complexity.** Time O(n · k log k) for n strings of length up to k; space O(n · k) for the map.

**Choose it when** asked this question: the shortest code, and with k ≤ 100 the log factor is irrelevant.

<!-- code: sorted_key -->

### 2. Group by the letter counts

**Complexity.** Time O(n · (k + 26)); the same space.

**Choose it when** strings are long, or the alphabet is small and fixed. For a large alphabet (Unicode) a sorted
list of (letter, count) pairs replaces the fixed vector.

<!-- code: count_key -->

## The general form

*Partition items into classes by a computed signature:*

| Problem | Canonical key |
|---|---|
| 49 Group Anagrams | sorted letters / counts |
| 249 Group Shifted Strings | differences between neighbouring letters, modulo 26 |
| 205 Isomorphic Strings, 890 Find and Replace Pattern | first-occurrence index of each letter |
| 609 Find Duplicate File in System | file content |
| 1 Two Sum (in a wider sense) | the complement that would complete the pair |

Choosing the key is the whole problem; the map does the rest.

## Edge cases

- Empty strings (they are anagrams of each other).
- Equal strings appearing more than once: all copies are kept.
- The same set of letters with different counts.
- A letter occurring more than nine times (ambiguous keys without a separator).

## Related problems

- 242 Valid Anagram, 438 Find All Anagrams in a String, 249 Group Shifted Strings, 205 Isomorphic Strings.
