## The task

A letter is *special* if it appears in both cases and **every** lowercase copy comes before **every** uppercase copy. Count them.

## Background

**Compare two positions.** "Every lowercase before every uppercase" means the last lowercase copy is before the first uppercase copy.
Record both for each letter.

## Approaches

### 1. A letter is special when its last lowercase copy comes before its first uppercase copy; record both positions for every letter and compare

**Complexity.** O(n).

<!-- code: last_lower_first_upper -->

## The general form

*"All of A before all of B": compare the last A with the first B.*

- 3121 Count the Number of Special Characters II.
- 3120 Count the Number of Special Characters I.

## Edge cases

- An uppercase copy before a lowercase one (not special).

## Related problems

- 3120.
