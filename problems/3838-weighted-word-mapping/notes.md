## The task

A word's weight is the sum of its letters' weights. Map each word's weight mod 26 to a letter, counting backwards from `z` (0 is `z`, 25 is `a`).
Return the letters joined.

## Background

**Direct.** Sum, take mod 26, and subtract from `z`.

## Approaches

### 1. Add up each word's letter weights, take the sum mod 26, and map 0 to 'z', 1 to 'y', ..., 25 to 'a'

**Complexity.** O(total length).

<!-- code: weigh_each_word -->

## The general form

*Per-item scores turned into characters.*

- 3838 Weighted Word Mapping.
- 1309 Decrypt String from Alphabet to Integer Mapping.

## Edge cases

- A weight that is a multiple of 26 (`z`).

## Related problems

- 1309.
