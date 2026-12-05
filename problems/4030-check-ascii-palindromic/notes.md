## The task

Replace each letter by its 8-bit ASCII code (with leading zeros) and join them. Is the result a palindrome?

## Background

**Build and compare.** At most 800 bits, so build the string and compare it with its reverse.

## Approaches

### 1. Write each letter as its 8-bit ASCII code, join them, and compare the result with its reverse

**Complexity.** O(n).

<!-- code: bits_then_check -->

## The general form

*Palindrome checks after a transformation: transform, then compare with the reverse.*

- 4030 Check ASCII Palindromic.
- 9 Palindrome Number.

## Edge cases

- One letter (its own 8 bits must read the same both ways).

## Related problems

- 9.
