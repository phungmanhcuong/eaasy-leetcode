## The task

Compress a word: repeatedly take the longest run of one letter, at most 9 long, and write its length followed by the letter.

## Background

**Run-length encoding with a cap of 9.** Walk the word; each run stops at a different letter or at 9 letters.

## Approaches

### 1. Walk the word in runs of the same letter, at most 9 long; write each run as its length followed by the letter

**Complexity.** O(n).

<!-- code: runs_up_to_nine -->

## The general form

*Run-length encoding: walk runs of equal items.*

- 3163 String Compression III.
- 443 String Compression.

## Edge cases

- A run longer than 9 (split into several).

## Related problems

- 443.
