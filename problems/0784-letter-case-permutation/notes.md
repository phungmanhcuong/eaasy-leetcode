## The task

Each letter of a string may be written in lower or upper case; digits stay as they are. Return all strings
that can be produced (in any order).

## Background

**A binary choice per letter.** With `L` letters there are `2^L` results (the string has at most 12
characters, so at most 4096). Two standard ways to enumerate binary choices:

**1. Backtracking.** Walk through the positions; at a letter, recurse twice (lower, upper); at a digit, recurse
once. A shared character array is modified in place: the "undo" is implicit, because each branch overwrites the
position before recursing and deeper levels never touch earlier positions.

**2. Bitmask enumeration.** Number the letters `0 … L − 1`. Each integer `mask` from 0 to `2^L − 1` encodes
one result: bit `b` says whether letter `b` is upper case. No recursion; the i-th result can be produced
directly from `i`. This is the subset enumeration of problem 78 applied to "the set of letters to capitalise".

**Normalise the input.** Letters may arrive in either case: generate both cases explicitly (`toLowerCase` /
`toUpperCase`) instead of "keep / toggle", or the output for `"C"` would start from the wrong baseline (still
correct as a set, but harder to reason about).

**Toggling case with a bit.** For ASCII letters, `c ^ 32` flips the case (see problem 709): a compact
alternative to the library calls.

**Building results iteratively (BFS style)**: start with `[""]`; for each character, extend every partial
string by one or two characters. Also O(2^L · n).

## Approaches

### 1. At each letter branch into lower and upper case; digits offer no choice

**Complexity.** O(2^L · n) time for `L` letters.

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. Number the letters; each bitmask 0 .. 2^L - 1 says which of them are upper case

**Complexity.** O(2^L · n) time, no recursion.

**Choose it when** an iterative enumeration is preferred.

<!-- code: bitmask_over_letters -->

## The general form

*Enumerate all combinations of independent binary choices: recursion or a counter over bitmasks.*

- 784 Letter Case Permutation (case of each letter).
- 78 Subsets (include or exclude each element).
- 17 Letter Combinations of a Phone Number (several options per position).
- 320 Generalized Abbreviation (abbreviate or keep each letter).
- 1239 Maximum Length of a Concatenated String with Unique Characters (subsets with a validity test).

## Edge cases

- No letters (one result).
- Upper-case letters in the input.
- A single character.

## Related problems

- 78 Subsets, 17 Letter Combinations of a Phone Number, 320 Generalized Abbreviation, 709.
