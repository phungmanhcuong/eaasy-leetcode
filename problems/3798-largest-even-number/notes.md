## The task

The string uses only the digits `1` and `2`. Delete some characters (keeping the order) to make the largest even number. Return it, or an empty
string.

## Background

**It must end in 2,** and with no zeros around, a longer number is always bigger. So keep every character up to and including the last `2`, and drop
the `1`s after it.

## Approaches

### 1. An even number made of 1s and 2s must end in 2, and a longer string of these digits is always bigger; so keep everything up to the last 2

**Complexity.** O(n).

<!-- code: cut_after_last_two -->

## The general form

*Largest number from a subsequence: keep as many digits as possible, then fix the last digit's rule.*

- 3798 Largest Even Number.
- 1903 Largest Odd Number in String.

## Edge cases

- No `2` at all (empty string).

## Related problems

- 1903.
