## The task

Using some of the digits of `num` (each at most as often as it appears), build the largest palindrome number possible,
without leading zeros. Return it as a string.

## Background

**Pairs make the two halves.** Use pairs of digits for the left half (mirrored on the right), biggest digits first, since
a longer number with bigger leading digits is larger.

**No leading zeros.** Pairs of 0 may only be used if some bigger digit already starts the half.

**The middle** can hold one extra digit: the biggest one left over.

**Only zeros?** Then the answer is `"0"`.

## Approaches

### 1. Count digits; build the left half from pairs, largest digits first (but no leading zeros, so only use 0-pairs if a bigger digit is already in front); put the largest leftover digit in the middle; mirror

**Complexity.** O(n).

<!-- code: largest_from_counts -->

## The general form

See [problem 409](../0409-longest-palindrome/README.md): a palindrome from counts = pairs on both sides plus one centre.

- 2384 Largest Palindromic Number.
- 409 Longest Palindrome.

## Edge cases

- Only zeros (`"0"`).
- Zeros between bigger digits.

## Related problems

- 409.
