## The task

A number is *special* if it is a palindrome and every digit `d` in it appears exactly `d` times. Return the smallest special number strictly greater
than `n` (`n ≤ 10¹⁵`).

## Background

**There are few special numbers.** Choose which digits appear; digit `d` brings `d` copies, so the length is the sum of the chosen digits. A palindrome
can have at most one digit with an odd count (it sits in the middle). Answers never need more than 17 digits.

**Build them all.** For each valid choice, take half of each digit's copies, try every order of that half, mirror it, and put the odd digit in the
middle. Sort everything once and pick the first number above `n`.

## Approaches

### 1. A special number uses each chosen digit d exactly d times, and a palindrome allows at most one digit with an odd count; build every such palindrome up to 17 digits from half of its digits (all orders of the half), sort them, and binary search the first one above n

**Complexity.** O(C log C) for the `C` special numbers.

<!-- code: all_special_palindromes -->

## The general form

*"Next number with a rare property": generate all candidates, then binary search.*

- 3646 Next Special Palindrome Number.
- 2048 Next Greater Numerically Balanced Number.

## Edge cases

- `n = 0` (the answer is 1).

## Related problems

- 2048.
