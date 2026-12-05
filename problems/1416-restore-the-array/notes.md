## The task

An array of numbers in `[1, k]` was written down without spaces, giving the digit string `s`. Count the arrays
that could have produced `s`, modulo 10⁹ + 7.

## Background

**Choose the first number, then split the rest.** Let `ways[i]` be the number of ways to split the suffix
starting at `i`. The first number is `s[i..j]` for some `j`:

- it cannot start with `0`;
- it must be at most `k`.

Then `ways[i]` = sum of `ways[j + 1]` over the allowed `j`. Since `k ≤ 10⁹`, a number has at most 10 digits,
so each `i` tries at most 10 lengths.

**This is [problem 91](../0091-decode-ways/README.md) (decode ways) with a bigger range** for each piece.

## Approaches

### 1. ways[i] = number of ways to split s[i:]; try every number starting at i that has no leading zero and is at most k

**Complexity.** O(n · digits of k).

<!-- code: dp_from_the_end -->

## The general form

*Count the ways to cut a string into valid pieces: DP over where the next piece starts.*

- 1416 Restore The Array.
- 91 Decode Ways.
- 639 Decode Ways II.

## Edge cases

- A string that starts with `0` (0 ways).
- Zeros inside (they must stick to the digit before them).
- Numbers right at `k`.

## Related problems

- 91, 639.
