## The task

Insert a space before each given index of the string (the indexes are sorted).

## Background

**Walk once with a pointer into the space list.** Strings cannot be changed in place, so build a new one; inserting
spaces one by one into a string would copy it again each time.

## Approaches

### 1. Walk the string; a pointer into the (sorted) spaces list tells when to add a space before the current character

**Complexity.** O(n + m).

<!-- code: walk_with_pointer -->

## The general form

*Merge two sorted sequences with two pointers.*

- 2109 Adding Spaces to a String.
- 88 Merge Sorted Array.

## Edge cases

- A space before the first character.

## Related problems

- 88.
