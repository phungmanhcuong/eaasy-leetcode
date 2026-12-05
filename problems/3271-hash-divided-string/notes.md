## The task

Cut `s` into pieces of `k` letters. Each piece becomes one letter: add up its letter values (`a` = 0, …), take the remainder mod 26, and
turn that back into a letter.

## Background

**Just follow the rule** for each piece.

## Approaches

### 1. Cut the string into pieces of k letters; for each piece add up the letter values (a = 0) and turn the sum mod 26 back into a letter

**Complexity.** O(n).

<!-- code: chunk_hash -->

## The general form

*Fixed-size pieces: step through the string `k` at a time.*

- 3271 Hash Divided String.
- 1945 Sum of Digits of String After Convert.

## Edge cases

- `k` equal to the length (one letter out).

## Related problems

- 1945.
