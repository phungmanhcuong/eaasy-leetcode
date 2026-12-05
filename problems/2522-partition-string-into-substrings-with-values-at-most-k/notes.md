## The task

Cut a string of digits into the fewest pieces so that every piece, read as a number, is at most `k`. Return −1 if
impossible.

## Background

**Make each piece as long as possible.** Keep adding digits while the value stays at most `k`. A longer piece now can only
help later pieces. It is impossible only if a single digit is already bigger than `k`.

## Approaches

### 1. Read the digits left to right and keep adding to the current piece while its value stays at most k; otherwise start a new piece; a single digit above k makes it impossible

**Complexity.** O(n).

<!-- code: extend_while_fits -->

## The general form

*Fewest pieces under a limit: extend each piece as far as it fits.*

- 2522 Partition String Into Substrings With Values at Most K.
- 2405 Optimal Partition of String.

## Edge cases

- A digit bigger than `k` (−1).

## Related problems

- 2405.
