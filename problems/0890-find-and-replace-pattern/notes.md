## The task

A word *matches* a pattern if there is a **one-to-one** replacement of the pattern's letters that turns the
pattern into the word (different letters map to different letters). Return the words that match.

## Background

The single-pair version is [problem 205](../0205-isomorphic-strings/README.md) (isomorphic strings); here it
is applied to each word.

**A bijection needs checking in both directions.** One map `pattern letter → word letter` only guarantees that
equal pattern letters give equal word letters. It would accept `pattern = "ab"`, `word = "cc"` (both `a` and
`b` map to `c`). The second map `word letter → pattern letter` rules that out. Position by position:

```text
both letters unseen        → record the pair in both maps
otherwise                  → both maps must already contain exactly this pair
```

**A canonical form avoids the pairwise logic.** Replace every letter by the **index of its first occurrence**
(or by the order in which distinct letters appear): `abb → 0 1 1`, `mee → 0 1 1`, `ccc → 0 0 0`. Two strings
are related by a letter bijection **iff their signatures are equal**. Compute the pattern's signature once and
compare each word's with it.

*Normalise, then compare* is the same idea as sorting letters for anagrams (49) or shifting a string to start
at `a` (249 group shifted strings): choose a representative that is identical for all members of an
equivalence class.

**Cost.** Words are short (≤ 20 letters): either approach is linear in the total input. `indexOf` inside the
loop makes the signature O(L²) per word, irrelevant here; a map of first positions makes it O(L).

## Approaches

### 1. Build the letter mapping in both directions and reject any conflict

**Complexity.** O(number of words × L) time, O(1) space (26 letters).

**Choose it when** asked this question.

<!-- code: two_way_mapping -->

### 2. Normalise every string to the list of first-occurrence indices of its letters and compare

**Complexity.** O(number of words × L) time (with a first-position map), O(L) space.

**Choose it when** many strings are to be grouped by pattern.

<!-- code: first_occurrence_signature -->

## The general form

*Strings equal up to a renaming of symbols: two-way maps, or a canonical signature.*

- 890 Find and Replace Pattern.
- 205 Isomorphic Strings (two strings).
- 290 Word Pattern (letters against words).
- 49 Group Anagrams, 249 Group Shifted Strings (other canonical forms).
- 1153 String Transforms Into Another String (a mapping that need not be injective, with a spare letter).

## Edge cases

- Two pattern letters that would map to the same word letter (rejected by the reverse map).
- One pattern letter that would map to two word letters.
- The pattern uses one letter only; all letters different.

## Related problems

- 205 Isomorphic Strings, 290 Word Pattern, 49 Group Anagrams.
