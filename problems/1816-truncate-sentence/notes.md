## The task

Keep only the first `k` words of a sentence.

## Background

**Split, take `k`, join.** (Or scan for the `k`-th space and cut there.)

## Approaches

### 1. Split by spaces and join the first k words

**Complexity.** O(n).

<!-- code: first_words -->

## The general form

*Word-level edits: split into words, change the list, join.*

- 1816 Truncate Sentence.
- 1859 Sorting the Sentence.

## Edge cases

- `k` equal to the number of words.

## Related problems

- 1859.
