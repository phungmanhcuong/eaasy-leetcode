## The task

Letters sit at even positions and digits at odd positions. Replace each digit `d` by the letter `d` places after
the letter before it.

## Background

**One pass over the odd positions.**

## Approaches

### 1. Replace each digit at an odd index by the letter before it shifted forward by that digit

**Complexity.** O(n).

<!-- code: shift_previous -->

## The general form

*Letter arithmetic: add to the character code.*

- 1844 Replace All Digits with Characters.
- 1528 Shuffle String.

## Edge cases

- An odd-length string ending in a letter.

## Related problems

- 1528.
