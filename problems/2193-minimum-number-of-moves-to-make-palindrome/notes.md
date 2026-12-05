## The task

One move swaps two neighbouring letters. Return the fewest moves to turn `s` into a palindrome (it is always possible).

## Background

**Fix the two ends first.** The first letter must end up matching the last position. Take the **last** copy of the first
letter and swap it step by step to the end: that costs its distance to the end. Now both ends match; drop them and
repeat on the inner part.

**A letter without a partner** belongs in the middle. Moving it there costs `n / 2` steps. (Handling it right away is
fine: the count would be the same if it were moved later.)

Why this greedy is optimal is a known exchange argument: matching the outermost letters first never makes later work
bigger.

## Approaches

### 1. Look at the first letter; find its last copy and swap that copy to the end; both ends are now done, so drop them and repeat; a letter with no partner belongs in the middle, which costs half the length

**Complexity.** O(n²).

<!-- code: fix_the_ends -->

## The general form

*Fewest neighbour swaps to reach a shape: fix the outermost positions first.*

- 2193 Minimum Number of Moves to Make Palindrome.
- 1505 Minimum Possible Integer After at Most K Adjacent Swaps On Digits.

## Edge cases

- Already a palindrome (0).
- The middle letter at the start.

## Related problems

- 1505.
