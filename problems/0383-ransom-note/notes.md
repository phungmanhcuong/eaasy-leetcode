## The task

Decide whether the string `ransomNote` can be built from the letters of `magazine`, using each letter of the
magazine at most once.

## Background

**Multiset containment.** The order of letters is irrelevant; only **how many** of each letter are needed and
available. The note can be built exactly when, for every letter, `count in note ≤ count in magazine`: the
multiset of the note is contained in the multiset of the magazine.

It is the one-sided version of problem 242 (Valid Anagram), where the two multisets must be *equal*: here a
surplus in the magazine is allowed.

**One array of 26 counters.** Count the magazine's letters; then walk through the note and spend one copy per
letter. A counter that drops below zero means the note asks for more than there is: stop at once.

**Small touches.** A note longer than the magazine cannot be built: an O(1) rejection before any counting.
With a fixed alphabet the extra space is constant; for arbitrary characters use a hash map of counts.

## Approaches

### 1. Count the magazine's letters, then spend them on the note

**Complexity.** O(m + n) time, O(1) space (26 counters).

**Choose it when** asked this question.

<!-- code: count_array -->

### 2. Compare the two letter counts as multisets

**Complexity.** O(m + n) time, O(1) space.

**Choose it when** you want the statement "the note's multiset is contained in the magazine's" expressed
directly (Python's `Counter` subtraction drops non-positive counts, so an empty result means "contained").

<!-- code: counter_difference -->

## The general form

See the table in [problem 299](../0299-bulls-and-cows/README.md). *Compare two multisets of characters:*

| Relation | Problem |
|---|---|
| equal | 242 Valid Anagram, 49 Group Anagrams |
| contained | 383 Ransom Note, 1160 Find Words That Can Be Formed by Characters |
| contained in a moving window | 76 Minimum Window Substring, 567 Permutation in String, 438 |
| differ by one element | 389 Find the Difference |
| how many copies fit | 1189 Maximum Number of Balloons, 2287 |

## Edge cases

- The note needs a letter that the magazine lacks.
- The note needs more copies than available.
- The note is longer than the magazine.

## Related problems

- 242 Valid Anagram, 1160, 1189 Maximum Number of Balloons, 76 Minimum Window Substring.
