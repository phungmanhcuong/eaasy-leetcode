## The task

A robot holds an empty string `t`. Each step it either moves the first letter of `s` to the end of `t`, or moves the last
letter of `t` onto the paper. When both are empty, return the smallest possible paper string (in dictionary order).

## Background

**`t` is a stack.** Letters go in at the end and come out at the end.

**When to write?** Write the top of the stack when it is no bigger than every letter still left in `s`: nothing smaller can
appear later, so writing it now is best. If a smaller letter is still coming, keep pushing until you reach it. The smallest
letter of each suffix of `s` is computed once from the right.

## Approaches

### 1. Push letters of s onto a stack (the robot's string t); pop and write while the top is no bigger than the smallest letter still left in s

**Complexity.** O(n).

<!-- code: stack_and_suffix_min -->

## The general form

*Smallest output through a stack: pop when nothing smaller is still to come (suffix minimum).*

- 2434 Using a Robot to Print the Lexicographically Smallest String.
- 316 Remove Duplicate Letters.

## Edge cases

- Already sorted letters.
- Repeated small letters.

## Related problems

- 316.
