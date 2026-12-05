## The task

Same as [problem 3029](../3029-minimum-time-to-revert-word-to-initial-state-i/README.md), but the word can have up to 10⁶ letters.

## Background

**Same check, made fast.** We still look for the first `t` where `word[t·k:]` is a prefix of `word`. The *Z-function* computes, for every
position `i`, how many letters starting at `i` match the start of the word. Then "is `word[i:]` a prefix?" is just `z[i] == n − i`.

## Approaches

### 1. Same idea as 3029: the word can be back after t seconds when word[t*k:] is a prefix of word; the Z-function tells, for every position, how long the matching prefix is, so each check is O(1)

**Complexity.** O(n).

<!-- code: z_function -->

## The general form

*"Which suffixes are also prefixes?": the Z-function (or KMP's failure table).*

- 3031 Minimum Time to Revert Word to Initial State II.
- 1392 Longest Happy Prefix.

## Edge cases

- No suffix fits (wait until everything is removed).

## Related problems

- 3029, 1392.
