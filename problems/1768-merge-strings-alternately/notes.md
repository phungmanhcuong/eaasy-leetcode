## The task

Merge two words by taking letters in turn, starting with `word1`. When one word runs out, add the rest of the
other.

## Background

**Walk both words with one index.** At each step add the letter from each word that still has one.

## Approaches

### 1. Take letters from each word in turn; when one runs out, add the rest of the other

**Complexity.** O(m + n).

<!-- code: alternate -->

## The general form

*Interleave two sequences.*

- 1768 Merge Strings Alternately.
- 1470 Shuffle the Array.

## Edge cases

- Words of different lengths.

## Related problems

- 1470.
