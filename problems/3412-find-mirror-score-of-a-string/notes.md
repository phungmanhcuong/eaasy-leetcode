## The task

A letter's *mirror* is the letter at the same place from the other end of the alphabet (`a`–`z`, `b`–`y`, …). Go through the string from left
to right. At index `i`, find the closest unmarked index `j < i` holding the mirror of `s[i]`. If there is one, mark both and add `i − j` to the
score. Return the score.

## Background

**One stack per letter.** Keep the unmarked indexes of each letter in a stack. The closest one to the left is the top of the stack. If the current
letter is matched, it is marked, so it is not pushed.

## Approaches

### 1. Keep a stack of unmarked indexes for each letter; for each new letter, the closest unmarked mirror letter to its left is the top of the mirror letter's stack

**Complexity.** O(n).

<!-- code: letter_stacks -->

## The general form

*Match each item with the closest open partner to its left: a stack per kind of partner.*

- 3412 Find Mirror Score of a String.
- 20 Valid Parentheses.

## Edge cases

- No mirror pairs (0).
- A letter matched with `m` and `n` (they mirror each other).

## Related problems

- 20.
