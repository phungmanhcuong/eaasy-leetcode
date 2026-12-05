## The task

You may insert one uppercase letter anywhere (or nothing). Return the most times `"LCT"` can then appear as a subsequence.

## Background

**Only L, C or T can help**, and each has one best spot:

- an `L` helps most at the very start: it adds one for every `"CT"` pair;
- a `T` helps most at the very end: it adds one for every `"LC"` pair;
- a `C` at some spot adds (number of `L`s before) × (number of `T`s after); try every spot.

**Counting.** One pass keeps the counts of `L`, `LC` and `LCT` so far, plus the `T`s still ahead.

## Approaches

### 1. Count 'LCT' subsequences with running counts; then try the three useful inserts: an 'L' at the very start adds the number of 'CT' pairs, a 'T' at the very end adds the number of 'LC' pairs, and a 'C' at the best spot adds (L's before) * (T's after)

**Complexity.** O(n).

<!-- code: best_insert -->

## The general form

*Count a short pattern as a subsequence: running counts of its prefixes. One extra letter: check where it pairs with the most.*

- 3628 Maximum Number of Subsequences After One Inserting.
- 2207 Maximize Number of Subsequences in a String.

## Edge cases

- No `L`, `C` or `T` at all.

## Related problems

- 2207.
