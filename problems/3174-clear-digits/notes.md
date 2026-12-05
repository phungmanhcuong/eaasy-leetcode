## The task

Each digit deletes itself and the closest letter to its left. Return what is left.

## Background

**A stack of letters.** The closest letter to the left of a digit is the last letter still on the stack.

## Approaches

### 1. Push letters onto a stack; a digit removes the most recent letter still on the stack (the closest one to its left)

**Complexity.** O(n).

<!-- code: letter_stack -->

## The general form

*"Delete the nearest one on the left": a stack.*

- 3174 Clear Digits.
- 2390 Removing Stars From a String.

## Edge cases

- Everything gets deleted (`""`).

## Related problems

- 2390.
