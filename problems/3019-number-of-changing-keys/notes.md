## The task

Count how many times the typist moves to a different key. `a` and `A` are the same key.

## Background

**Lower-case everything,** then count the neighbours that differ.

## Approaches

### 1. Ignore upper and lower case; count the places where a letter differs from the one before it

**Complexity.** O(n).

<!-- code: lowercase_compare -->

## The general form

*Count changes between neighbours, after normalising.*

- 3019 Number of Changing Keys.
- 1446 Consecutive Characters.

## Edge cases

- One letter (0).

## Related problems

- 1446.
