## The task

While the string starts and ends with the same letter, you may remove a non-empty run of that letter from the
front and from the back (the two runs must not overlap). Return the shortest length you can reach.

## Background

**Always remove as much as possible.** When both ends show letter `c`, remove the whole run of `c` at the front
and the whole run at the back. Removing less never helps, because the leftover `c`s would block the next step.

Two pointers move inward until the end letters differ, or they meet.

**A tricky case:** if everything left is one letter (like `"aaa"`), it all disappears.

## Approaches

### 1. While both ends have the same letter, remove the whole run of that letter from each end; stop when the ends differ or meet

**Complexity.** O(n) time, O(1) space.

<!-- code: trim_ends -->

## The general form

*Shrink from both ends while a rule holds: two pointers.*

- 1750 Minimum Length of String After Deleting Similar Ends.
- 125 Valid Palindrome.

## Edge cases

- A single letter (1: there is no separate front and back).
- Everything removed (0).

## Related problems

- 125.
