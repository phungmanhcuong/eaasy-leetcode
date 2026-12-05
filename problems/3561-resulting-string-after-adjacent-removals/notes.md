## The task

While possible, remove the leftmost pair of neighbouring letters that are next to each other in the alphabet (`a` and `z` count as next to each
other). Return what is left.

## Background

**A stack does it in one pass.** Push each letter. If the new letter pairs with the letter on top, both disappear. This removes the same pairs as
always taking the leftmost one: a pair is removed as soon as both letters are next to each other in what is left.

## Approaches

### 1. Push letters onto a stack; when the new letter is next to the top one in the alphabet (with 'a' and 'z' counting as neighbours), remove both instead

**Complexity.** O(n).

<!-- code: stack_of_letters -->

## The general form

*Remove neighbouring pairs until none are left: a stack.*

- 3561 Resulting String After Adjacent Removals.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- Everything is removed (empty string).

## Related problems

- 1047, 3563.
