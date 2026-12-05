## The task

Two equal characters at most `k` positions apart are *close*. While a close pair exists, delete the right one of the pair with the smallest left index
(ties: smallest right index). Return the final string.

## Background

**Short string, so simulate.** With at most 100 characters, repeat the search for the first close pair and delete its right character. Each round
deletes one character, so there are at most `n` rounds.

## Approaches

### 1. The string is short, so repeat: find the close equal pair with the smallest left index (then smallest right index), delete its right character, until no pair is left

**Complexity.** O(n² · k).

<!-- code: merge_step_by_step -->

## The general form

*Small input with a precise tie-break rule: simulate exactly.*

- 3853 Merge Close Characters.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- No close pair (unchanged).

## Related problems

- 1047.
