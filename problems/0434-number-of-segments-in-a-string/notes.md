## The task

Count the segments of a string, where a segment is a maximal run of characters that are not spaces.

## Background

**Count where segments begin.** Every segment has exactly one first character, and it is recognisable locally:
a non-space character that is at index 0 or comes right after a space. Counting those positions counts the
segments, in one pass with no memory. This is the "count one canonical element per object" idea of problem 419
(battleships) in one dimension, and the standard way to count runs in any sequence.

**Using a library split** is fine when its exact behaviour is known:

- Python's `s.split()` (no argument) splits on runs of whitespace and discards empty pieces: exactly right.
  `s.split(" ")` (with an argument) keeps empty strings between consecutive spaces: wrong.
- Java's `s.split(" +")` yields a leading empty string when the text starts with spaces, and `"".split(...)`
  returns one empty element: trim first and treat the empty string separately.

These differences are the actual content of this easy problem; the scanning solution has none of them.

## Approaches

### 1. Count the positions where a segment starts

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_starts -->

### 2. Split on whitespace and count the pieces

**Complexity.** O(n) time and space.

**Choose it when** a one-liner is acceptable and the library's edge cases are handled.

<!-- code: split -->

## The general form

See the "count objects" table in [problem 419](../0419-battleships-in-a-board/README.md). Scanning text in
runs:

- 434 Number of Segments in a String (count them).
- 58 Length of Last Word (measure one).
- 151 Reverse Words in a String, 557 (rearrange them).
- 68 Text Justification (pack them into lines).
- 443 String Compression, 38 Count and Say (runs of equal characters).

## Edge cases

- The empty string; only spaces.
- Leading, trailing and repeated spaces.
- Punctuation (it belongs to the segment).

## Related problems

- 58 Length of Last Word, 151 Reverse Words in a String, 419 Battleships in a Board, 443 String Compression.
