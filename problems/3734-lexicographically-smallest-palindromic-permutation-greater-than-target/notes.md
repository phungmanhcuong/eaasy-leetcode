## The task

Rearrange the letters of `s` into a palindrome that is strictly greater than `target`, as small as possible (dictionary order). Return an empty
string if there is none.

## Background

**The first half decides.** A palindrome is its first half, maybe a middle letter, and the half reversed. So we choose the smallest first half that
makes the palindrome bigger than `target`.

- Try the half equal to `target`'s first half (if the letters allow it): the palindrome may still be bigger thanks to the second half.
- Otherwise copy `target` for `i` letters, put the smallest available letter bigger than `target[i]` at spot `i`, and sort the rest. Longer copied
  prefixes give smaller answers, so try `i` from the right.

## Approaches

### 1. A palindrome is fixed by its first half (and the middle letter); first try the half equal to target's first half, then, going left, copy target for i letters, raise letter i to the smallest bigger letter left, and sort the rest; the first that works is the smallest answer

**Complexity.** O(26 · n).

<!-- code: half_then_mirror -->

## The general form

*"Smallest palindrome above a target": work on the first half like a next-permutation search, then mirror.*

- 3734 Lexicographically Smallest Palindromic Permutation Greater Than Target.
- 3720 Lexicographically Smallest Permutation Greater Than Target.

## Edge cases

- The letters cannot form a palindrome (empty string).

## Related problems

- 3720, 3518.
