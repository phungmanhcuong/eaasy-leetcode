## The task

Decide whether a string of space-separated words follows a pattern of letters: there must be a one-to-one
correspondence between the letters of the pattern and the words, such that each letter always stands for the
same word and different letters stand for different words.

## Background

[Problem 205](../0205-isomorphic-strings/README.md) with one side tokenised: instead of two strings of
characters, a string of characters and a list of words. The essence is unchanged: the correspondence must be a
**bijection**.

- A single map `letter → word` verifies that a letter always means the same word. It does **not** notice two
  letters sharing a word (`"abba"` against `"dog dog dog dog"`).
- The reverse map `word → letter` catches that. Both directions are needed.

**The extra step: lengths.** After splitting, the number of words must equal the number of letters; otherwise a
`zip` over both silently ignores the surplus and reports a match (`"ab"` against `"dog cat fish"`).

**Canonical form.** As in problem 205, each side can be replaced by "the index of the first occurrence of each
item"; the two follow the same pattern exactly when these index lists are equal. That turns a question about a
mapping into a comparison of two normal forms, and gives a key for grouping many strings by pattern.

**Java detail.** Map values are objects: compare `Integer` and `String` values with `equals` /
`Objects.equals`, not `==`.

## Approaches

### 1. Two maps: letter to word and word to letter

**Complexity.** O(n) for the total length of the input; maps of at most 26 letters and as many words.

**Choose it when** asked this question.

<!-- code: two_maps -->

### 2. Compare the first-occurrence patterns

**Complexity.** The Java version is one pass with two maps. The Python one-liner calls `index` per item, which is
quadratic in the number of words in the worst case and fine for the limits here.

**Choose it when** you want the canonical-form argument.

<!-- code: first_occurrence -->

## The general form

See the list in problem 205. The harder sibling, 291 Word Pattern II, removes the spaces: the split into words
is unknown, so the same two maps are carried through a backtracking search over possible word boundaries.

## Edge cases

- Different numbers of letters and words.
- Two letters mapped to one word; one letter mapped to two words.
- A word that looks like a pattern letter (`"b"`).
- Words that are prefixes of one another.

## Related problems

- 205 Isomorphic Strings, 291 Word Pattern II, 890 Find and Replace Pattern, 49 Group Anagrams.
