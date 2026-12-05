## The task

A move swaps two letters at **even** indices or two letters at **odd** indices of a string. Two strings are
*special-equivalent* if one can be turned into the other by such moves. Count the groups of special-equivalent
strings among the given words (all of the same length).

## Background

**What the moves can and cannot do.** Swaps of even positions generate **every** permutation of the letters at
even positions, and likewise for the odd positions; no move ever takes a letter from an even position to an
odd one. So two strings are equivalent **iff**

```text
their multisets of even-position letters are equal   and   their multisets of odd-position letters are equal
```

**Count classes with a canonical form.** Map each word to a representative that is the same for the whole
class and put the representatives in a set:

- sort the even-position letters and the odd-position letters separately and concatenate (with a separator, or
  as a pair); or
- count the letters: 26 counters for even positions and 26 for odd positions.

The number of distinct signatures is the number of groups. This is problem 49 (group anagrams) applied twice,
once per parity.

**The recipe.** *Identify the invariant of the allowed moves; show it is the only invariant; use it as a hash
key.* Further instances: 1247 (types of mismatches), 2068, 839 (when the relation is not transitive by itself
and components are needed instead of a key).

## Approaches

### 1. Signature: the sorted letters at even positions followed by the sorted letters at odd positions

**Complexity.** O(L log L) per word.

**Choose it when** asked this question.

<!-- code: sorted_even_odd_signature -->

### 2. Signature: 52 letter counts (26 for even positions, 26 for odd positions)

**Complexity.** O(L) per word.

**Choose it when** words are long.

<!-- code: letter_counts_signature -->

## The general form

See [problem 804](../0804-unique-morse-code-words/README.md): count distinct items after normalisation.

- 893 Groups of Special-Equivalent Strings (sorted halves by parity).
- 49 Group Anagrams (sorted letters).
- 249 Group Shifted Strings (differences between neighbours).
- 890 Find and Replace Pattern (first-occurrence pattern).
- 1657 Determine if Two Strings Are Close (letter sets and sorted counts).

## Edge cases

- The same letters distributed differently over the parities (different groups).
- Duplicate words.
- Words of length 1 (only an even position).

## Related problems

- 49 Group Anagrams, 1657 Determine if Two Strings Are Close, 249.
