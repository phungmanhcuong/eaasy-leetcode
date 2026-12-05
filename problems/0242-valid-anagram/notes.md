## The task

Decide whether one string is an anagram of another: the same letters, each used the same number of times, in any
order. The follow-up asks what changes if the input may contain any Unicode characters.

## Background

**Two strings are anagrams exactly when they are equal as multisets of characters.** Order is irrelevant; counts
are everything. So compare something that forgets the order and keeps the counts. Problem 49 (Group Anagrams)
called this a *canonical form*; the same two forms serve here:

| Canonical form | How | Cost |
|---|---|---|
| letter counts | a table with one counter per character | O(n) time, O(alphabet) memory |
| sorted characters | sort both strings | O(n log n) time |

**Counting with one table.** Increment for each character of the first string and decrement for each character
of the second. The strings are anagrams exactly when every counter ends at 0. A length check first is a cheap
filter and, in the single-loop version, also what allows both strings to be walked with one index.

**The follow-up: Unicode.** With lowercase English letters the table is an array of 26. With arbitrary characters
the alphabet is large and sparse: use a **hash map** from character to count (Python's `Counter` already is
one). Two further points belong in a real answer: what a "character" is (Java's `char` is a UTF-16 code unit, so
characters outside the basic plane need code points), and whether composed and decomposed forms of an accented
letter should count as equal (normalisation). The algorithm stays the same; only the notion of a symbol changes.

## Approaches

### 1. Count the letters of one string, subtract the other

**Complexity.** O(n) time, O(alphabet) space.

**Choose it when** asked this question.

<!-- code: count_letters -->

### 2. Sort both strings and compare

**Complexity.** O(n log n) time, O(n) space for the sorted copies.

**Choose it when** brevity matters; it needs no assumption about the alphabet.

<!-- code: sort_compare -->

## The general form

*Compare or group strings as multisets of characters:*

- 242 Valid Anagram (two strings), 49 Group Anagrams (many strings, canonical key).
- 438 Find All Anagrams in a String, 567 Permutation in String: the counts of a **sliding window** compared with
  the target counts.
- 383 Ransom Note, 1160 Find Words That Can Be Formed by Characters: one multiset must be contained in another
  (`≤` instead of `=`).
- 389 Find the Difference: the multisets differ by one character (count, sum or XOR).
- 1347 Minimum Number of Steps to Make Two Strings Anagram: the sum of the positive count differences.

## Edge cases

- Different lengths.
- The same set of letters with different counts.
- Identical strings.

## Related problems

- 49 Group Anagrams, 438 Find All Anagrams in a String, 383 Ransom Note, 205 Isomorphic Strings.
