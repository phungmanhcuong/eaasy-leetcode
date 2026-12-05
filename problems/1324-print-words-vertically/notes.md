## The task

Write the words of a sentence vertically: column `i` of the output is made of the `i`-th letter of each
word, in order. Use a space where a word is too short, but never leave spaces at the end of a line.

## Background

**Read the words like a grid, column by column.** Line `i` of the answer takes the `i`-th character of every
word; a missing character becomes a space. Then remove the spaces at the end of the line (but keep spaces in
the middle, which hold the place of short words).

In Python, `zip_longest(*words, fillvalue=" ")` walks the words column by column.

**Related grid-reading problems:** 867 (transpose a matrix), 6 (zigzag conversion), 944 (columns of
strings).

## Approaches

### 1. For each column index take that letter of every word (space if the word is too short), then strip trailing spaces

**Complexity.** O(number of words × longest word).

<!-- code: column_by_column -->

## The general form

*Read rows of text as columns (a transpose with padding).*

- 1324 Print Words Vertically.
- 867 Transpose Matrix.
- 6 Zigzag Conversion.

## Edge cases

- One word.
- A short word between longer ones (a space in the middle).
- The last words shorter than the first (no trailing spaces).

## Related problems

- 867, 6.
