## The task

Two words are *similar* if shifting every letter of one of them forward in the alphabet (`z` wraps to `a`), possibly several times, can make them
equal. Count the pairs of similar words.

## Background

**One standard form per word.** Shift each word so its first letter becomes `a`. Two words are similar exactly when their standard forms are equal.
Count the words per form; a form with `c` words gives `c(c − 1)/2` pairs.

## Approaches

### 1. Two words are similar exactly when shifting each so its first letter is 'a' gives the same word; count the words per shifted form and add c * (c - 1) / 2 for each form

**Complexity.** O(n · m).

<!-- code: shift_to_a -->

## The general form

*"Equivalent under some transformation": map each item to a standard form, then count groups.*

- 3805 Count Caesar Cipher Pairs.
- 249 Group Shifted Strings (paid; not in this repo).

## Edge cases

- Identical words.

## Related problems

- 49.
