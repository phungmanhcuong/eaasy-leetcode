## The task

A DNA string uses the letters A, C, G and T. Return every 10-letter sequence that occurs more than once in it
(overlapping occurrences count). Each such sequence is listed once.

## Background

**A fixed-size window and a "seen" set.** Slide a window of length 10 over the string; a window value that is
already in the set is a repeat. Two sets keep the bookkeeping clean: `seen` (windows met at least once) and
`reported` (windows already added to the answer), so that a sequence occurring three times is listed once.

**The cost hidden in the simple version.** Each window is a new 10-character string that must be created and
hashed: O(L) work per position for window length L, and the set stores up to n strings. For L = 10 that is
perfectly fine. The interesting part of the problem is how to make the per-position cost O(1) **independent of
L**.

**Rolling the window as a number.** The alphabet has four letters: encode each in **2 bits**. A window of 10
letters is then a 20-bit integer. Moving the window one step is three bit operations:

```text
window = ((window << 2) | code(new letter)) & mask        mask = 2^20 − 1 drops the letter that left
```

The integer **is** the window (an exact encoding, not a hash that could collide), it fits in a machine word, and
sets of integers are cheaper than sets of strings.

This is the **rolling hash** of Rabin-Karp (problem 28) in its luckiest case: the base (4) and the window length
(10) are so small that the whole window fits in one word and no modulus is needed. For longer windows or larger
alphabets, the same update is done modulo a prime and equal hashes are confirmed by comparison.

## Approaches

### 1. Rolling 20-bit code of the window (2 bits per letter)

**Complexity.** O(n) time with O(1) per position; up to n integers in the sets.

**Choose it when** you want the technique that scales with the window length.

<!-- code: bit_window -->

### 2. Hash set of the 10-letter substrings

**Complexity.** O(n · L) time and memory with L = 10.

**Choose it when** asked this question as stated: with L fixed at 10 it is short, clear and fast enough.

<!-- code: substring_set -->

## The general form

*Detect repeated or matching windows by rolling an encoding of the window:*

- 187 Repeated DNA Sequences: exact code, fixed length.
- 28 Find the Index of the First Occurrence, 1044 Longest Duplicate Substring (binary search on the length +
  rolling hash), 718 Maximum Length of Repeated Subarray.
- 1461 Check If a String Contains All Binary Codes of Size K: the same bit window, counting distinct codes.
- 2156 Find Substring With Given Hash Value: the rolling update done from the right.
- 438 / 567: windows compared by letter counts instead of by content.

## Edge cases

- Strings of length ≤ 10 (no window can repeat).
- Overlapping occurrences (`AAAAAAAAAAA`).
- A sequence that occurs three or more times (reported once).

## Related problems

- 28 Find the Index of the First Occurrence in a String, 1044 Longest Duplicate Substring, 1461, 438 Find All
  Anagrams in a String.
