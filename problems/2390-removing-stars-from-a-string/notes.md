## The task

Each `*` removes itself and the closest letter to its left that is still there. Return the final string.

## Background

**A stack.** Letters go on the stack; a star pops the most recent letter.

## Approaches

### 1. Push letters onto a stack; a star pops the last letter

**Complexity.** O(n).

<!-- code: stack -->

## The general form

See [problem 844](../0844-backspace-string-compare/README.md): backspace-like edits: a stack.

- 2390 Removing Stars From a String.
- 844 Backspace String Compare.

## Edge cases

- Everything removed (`""`).

## Related problems

- 844.
