## The task

A licence plate contains letters, digits and spaces. A *completing word* contains every letter of the plate
(ignoring case, **with multiplicity**; digits and spaces are ignored). Return the shortest completing word
from the list; among equally short ones, the first.

## Background

**Multiset containment by letter counts.** Reduce the plate to a count vector of 26 numbers (lower-cased
letters only). A word completes the plate iff, for every letter, the word's count is at least the plate's:

```text
for each letter c:   count_word[c] ≥ count_plate[c]
```

The same test decides "can this note be built from that magazine" (383), "is `t` an anagram of `s`" (242, with
equality) and "does this window cover the pattern" (76, 438).

**Normalising the input** is half of the task: skip non-letters, fold case. Do it once for the plate; the
words are already lower-case.

**Shortest, then earliest.** Scan the words in order and replace the best only by a **strictly shorter** word:
ties automatically go to the earlier one. Checking the length before counting skips words that cannot win.

**The sorting variant** uses a **stable** sort by length (both Java's object sort and Python's `sorted` are
stable): words of equal length keep their input order, so the first completing word in sorted order is the
answer. Stability is the property to name here.

`Counter` subtraction in Python (`need − have`) keeps only positive remainders: an empty result means "fully
covered".

## Approaches

### 1. Count the plate's letters; keep the first shortest word whose counts cover them

**Complexity.** O(total letters) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_and_scan -->

### 2. Stable sort of the words by length; return the first one that covers the plate

**Complexity.** O(n log n) for the sort plus the checks.

**Choose it when** you want the answer as "first match in a preferred order".

<!-- code: sort_by_length -->

## The general form

*Does one multiset of letters contain another: compare count vectors.*

- 748 Shortest Completing Word (≥ for every letter; shortest wins).
- 383 Ransom Note (≥ for every letter).
- 242 Valid Anagram, 49 Group Anagrams (equality).
- 1160 Find Words That Can Be Formed by Characters.
- 76 Minimum Window Substring (the same test maintained over a sliding window).

## Edge cases

- A letter that appears twice on the plate (the word needs it twice).
- Upper- and lower-case letters on the plate.
- Several shortest completing words (the first).
- A shorter completing word later in the list.

## Related problems

- 383 Ransom Note, 242 Valid Anagram, 1160, 76 Minimum Window Substring.
