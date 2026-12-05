## The task

One operation picks a letter and deletes the closest other copy of it on the left or right. Return the shortest possible
length.

## Background

**Copies can be removed until one is left**, but the last copy of a letter can never go (it needs another copy to remove
it). So the answer is the number of different letters.

## Approaches

### 1. The operation can remove every copy of a letter except one, and never the last one; so the answer is the number of different letters

**Complexity.** O(n).

<!-- code: distinct_letters -->

## The general form

*Find what an operation can never change.*

- 2716 Minimize String Length.
- 2546 Apply Bitwise Operations to Make Strings Equal.

## Edge cases

- All letters different.

## Related problems

- 2546.
