## The task

`s` is a palindrome. Rearrange its letters into the smallest palindrome in dictionary order.

## Background

**The first half decides everything.** The second half is its mirror, and an odd length has one middle letter that must stay the odd one out. The
first half of `s` already holds exactly the letters a half needs, so sort it.

## Approaches

### 1. A palindrome is fixed by its first half; sort the first half, keep the middle letter (if any), and mirror the sorted half

**Complexity.** O(n log n).

<!-- code: sorted_half -->

## The general form

*Palindrome rearrangements: work on half of the letters, then mirror.*

- 3517 Smallest Palindromic Rearrangement I.
- 3518 Smallest Palindromic Rearrangement II.

## Edge cases

- One letter.

## Related problems

- 3518.
