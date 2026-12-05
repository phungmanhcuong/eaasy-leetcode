## The task

Reverse the order of the words in a string. Words are separated by spaces; the input may have extra spaces at the
ends and between words, and the output must have exactly one space between words and none at the ends. The
follow-up asks for an in-place solution with O(1) extra memory when the string is mutable.

## Background

Two separate jobs hide in this problem: **normalising the spaces** and **reversing the word order**.

**With library tokenising** both are one line: split on runs of spaces, reverse the list of words, join with
single spaces. (See problem 58 for how `split` behaves in each language.)

**In place: reverse twice.** The follow-up assumes a mutable character array. The identity that makes it possible
was used for rotating an array in problem 189:

```text
the sky is blue
eulb si yks eht        reverse the whole text: word order is right, every word is backwards
blue is sky the        reverse each word on its own
```

Reversing a sequence of blocks reverses both the order of the blocks and each block; reversing each block again
repairs the blocks and leaves the order reversed. No word-sized buffer is ever needed.

**Cleaning spaces in place** is the read/write compaction of problems 26 and 27: copy non-space characters
forward, and write a single space only after a word (`a[write−1] != ' '`), then drop one trailing space. Doing
this *before* the reversals keeps the reversal code free of space handling.

In Java and Python strings are immutable, so a character array is created first; the "O(1) extra" of the
follow-up refers to the work on that array.

## Approaches

### 1. Split into words, reverse the list, join

**Complexity.** Time and space O(n).

**Choose it when** writing real code.

<!-- code: split_reverse_join -->

### 2. Scan from the end, appending word by word

The run-skipping loops of problem 58, repeated until the start of the string: each word found from the back is
appended to the result.

**Complexity.** Time O(n); O(n) for the result.

**Choose it when** the interviewer rules out `split`; it shows the tokeniser explicitly.

<!-- code: scan_from_end -->

### 3. On a character array: clean spaces, reverse all, reverse each word

**Complexity.** Three linear passes over the array, no auxiliary buffer.

**Choose it when** the follow-up is asked.

<!-- code: in_place_reversals -->

## The general form

*Reorder blocks of a sequence in place by reversals:*

- 189 Rotate Array: two blocks.
- 151 / 186 Reverse Words in a String: many blocks.
- 557 Reverse Words in a String III: only the inner reversal (each word, order kept).
- 541 Reverse String II: reverse every other block of fixed length.
- 344 Reverse String: the primitive itself.

## Edge cases

- Leading and trailing spaces; several spaces between words.
- A single word.
- A single character.

## Related problems

- 186 Reverse Words in a String II, 557 Reverse Words in a String III, 189 Rotate Array, 58 Length of Last Word.
