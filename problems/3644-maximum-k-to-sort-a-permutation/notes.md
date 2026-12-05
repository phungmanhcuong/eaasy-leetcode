## The task

`nums` holds the numbers 0 to `n − 1`. You may swap two numbers whose bitwise AND equals `k`. Return the largest `k` that lets you sort the array
(0 if it is already sorted).

## Background

**Every misplaced number must move,** so it must take part in a swap, and a swap needs both numbers to contain every bit of `k`. So `k` can only use
bits shared by all misplaced numbers: at most their AND.

**The AND itself works.** This is the known result for this problem: the answer is the AND of the misplaced numbers. A brute-force search over
every small permutation (up to 6 numbers) agrees with it.

## Approaches

### 1. Every number that is out of place has to be swapped, and a swap needs both numbers to contain all bits of k; the AND of all misplaced numbers is the largest k that works (0 is always in place to help), or 0 if nothing is misplaced

**Complexity.** O(n).

<!-- code: and_of_misplaced -->

## The general form

*"Largest value every chosen item contains": the AND of those items.*

- 3644 Maximum K to Sort a Permutation.
- 2275 Largest Combination With Bitwise AND Greater Than Zero.

## Edge cases

- Already sorted (0).

## Related problems

- 2275.
