## The task

Reverse the characters of **each word** of a sentence while keeping the words in their original order and the
single spaces between them.

## Background

Two building blocks: **find the word boundaries**, and **reverse a range** (problem 344).

**In place on a character array.** Scan for the end of each word (a space or the end of the text) and reverse
the characters between the remembered start and that end. Letting the loop run one step **past the last
index** treats the end of the string like a space, so the last word needs no separate code after the loop: a
small trick that removes the most common omission.

**With library functions.** Split on spaces, reverse each piece, join with spaces.

**The sibling problems** differ in *what* is reversed:

| Problem | Order of words | Characters inside a word |
|---|---|---|
| 557 Reverse Words in a String III | kept | reversed |
| 151 Reverse Words in a String | reversed (and spaces cleaned) | kept |
| 344 Reverse String | (whole string reversed) | |

They compose: reversing the **whole** string and then **each word** gives the words in reverse order with their
letters intact, which is the in-place solution of 151 and 186. Recognising a transformation as a composition of
range reversals is the reusable idea (also 189, rotate an array).

## Approaches

### 1. Find each word's boundaries and reverse it inside a character array

**Complexity.** O(n) time; O(n) for the mutable copy (O(1) extra where strings are mutable).

**Choose it when** asked this question.

<!-- code: reverse_in_place -->

### 2. Split on spaces, reverse every word, join

**Complexity.** O(n) time and space.

**Choose it when** a one-liner is acceptable.

<!-- code: split_and_join -->

## The general form

See the tables in problems 344 and 541 (range reversals).

## Edge cases

- A single word.
- One-letter words (unchanged).
- Punctuation attached to words (it is part of the word).

## Related problems

- 344 Reverse String, 541 Reverse String II, 151 Reverse Words in a String, 186.
