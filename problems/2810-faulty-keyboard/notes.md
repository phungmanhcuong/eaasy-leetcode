## The task

You type a string on a broken keyboard: typing `i` reverses everything typed so far (and the `i` itself does not appear).
Return the final text.

## Background

**Do not really reverse.** Reversing each time costs O(n) per `i`. Instead keep a flag "the text is reversed right now". While
it is set, a new letter goes to the **front** of a deque; otherwise to the back. At the end, read the deque forwards or
backwards depending on the flag.

## Approaches

### 1. Instead of really reversing, keep a flag for 'reversed'; add letters to the back, or to the front while reversed; read the deque in the right direction at the end

**Complexity.** O(n).

<!-- code: flip_direction -->

## The general form

*Many reversals: keep a direction flag and a deque instead of reversing.*

- 2810 Faulty Keyboard.
- 1598 Crawler Log Folder.

## Edge cases

- An odd number of `i` (the result is read backwards).

## Related problems

- 1598.
