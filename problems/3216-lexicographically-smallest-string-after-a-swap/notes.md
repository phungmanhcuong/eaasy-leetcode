## The task

You may swap two neighbouring digits once, but only if they have the same parity (both even or both odd). Return the smallest string you can
get.

## Background

**Improve as early as possible.** The first position where a swap makes the string smaller decides everything. So find the first pair with
the same parity where the left digit is bigger, and swap it.

## Approaches

### 1. Find the first pair of neighbours with the same parity where the left digit is bigger; swapping that pair makes the string smallest; if there is none, keep it as is

**Complexity.** O(n).

<!-- code: first_swap -->

## The general form

*Smallest string after one change: make the change at the first position where it helps.*

- 3216 Lexicographically Smallest String After a Swap.
- 2734 Lexicographically Smallest String After Substring Operation.

## Edge cases

- No useful swap (unchanged).

## Related problems

- 2734.
