## The task

A prefix is a *residue* if its number of different letters equals its length mod 3. Count the residue prefixes.

## Background

**One pass.** Grow the prefix one letter at a time, keeping the set of letters seen.

## Approaches

### 1. Walk through the string keeping the set of letters seen; a prefix counts when the number of different letters equals its length mod 3

**Complexity.** O(n).

<!-- code: count_prefixes -->

## The general form

*Properties of every prefix: grow it once, keeping running counts.*

- 3803 Count Residue Prefixes.
- 2559 Count Vowel Strings in Ranges.

## Edge cases

- One letter.

## Related problems

- 2559.
