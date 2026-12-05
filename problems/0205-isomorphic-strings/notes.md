## The task

Two strings of equal length are *isomorphic* if the characters of the first can be replaced to get the second,
where every occurrence of a character is replaced by the same character, no two different characters are
replaced by the same one, and order is kept.

## Background

**The mapping must be a bijection.** Two conditions are stated:

1. **well-defined:** a character of `s` always maps to the same character of `t` (`aa → ab` fails);
2. **one-to-one:** two different characters of `s` never map to the same character of `t` (`ab → aa` fails).

A single map `s → t` checks only the first. The second is the first condition for the **reverse** mapping
`t → s`. Checking both directions, with two maps, makes the relation a one-to-one correspondence. Forgetting the
reverse direction is the standard bug in this problem (and in 290 Word Pattern).

**A second view: both strings have the same shape.** Isomorphic strings have the same *pattern of repetition*.
A pattern can be written canonically by replacing each character with the index of its first occurrence:

```text
"paper" → 0 1 0 3 4          "title" → 0 1 0 3 4          equal patterns
"foo"   → 0 1 1              "bar"   → 0 1 2              different
```

Two strings are isomorphic exactly when their canonical forms are equal. This is the "canonical key" idea of
problem 49 (group anagrams): to decide an equivalence, map both sides to a normal form and compare. It also
turns a pairwise question into a hashable key, which is how *many* strings are grouped by pattern (890 Find and
Replace Pattern).

The one-pass variant in the Java code compares, at every position, the **last position** at which each of the two
current characters was seen: they must agree all along.

## Approaches

### 1. Two maps: s to t and t to s

**Complexity.** O(n) time; the maps hold at most one entry per distinct character.

**Choose it when** asked this question.

<!-- code: two_maps -->

### 2. Compare the first-occurrence patterns

**Complexity.** The Java version is one pass with two small arrays: O(n). The Python one-liner calls `index`
per character, O(n · alphabet) in the worst case, which for a bounded alphabet is still linear.

**Choose it when** you want the canonical-form argument, or need a key to group many strings.

<!-- code: first_occurrence -->

## The general form

*Is there a consistent one-to-one renaming between two sequences?*

- 205 Isomorphic Strings (characters ↔ characters), 290 Word Pattern (characters ↔ words), 291 Word Pattern II
  (the split into words is unknown: backtracking with the same two maps).
- 890 Find and Replace Pattern (many candidates: canonical form).
- 49 Group Anagrams, 249 Group Shifted Strings: other canonical keys.
- 1153 String Transforms Into Another String: a one-way mapping, with a twist about cycles.

## Edge cases

- Two characters of `s` mapping to the same character of `t`.
- One character of `s` mapping to two characters of `t`.
- A character mapped to itself; characters swapped with each other.
- Non-letter characters (the alphabet is all of ASCII).

## Related problems

- 290 Word Pattern, 890 Find and Replace Pattern, 49 Group Anagrams, 242 Valid Anagram.
