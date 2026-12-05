## The task

An integer is *good* if its digits can be rearranged into a palindrome that is divisible by `k` (with no leading zero). Count the good
integers with exactly `n` digits.

## Background

**Start from the palindromes.** A palindrome is fixed by its first half, so there are at most 10⁵ of them (for `n ≤ 10`). Keep those divisible
by `k`.

**Only the digits matter.** A good integer is any arrangement of such a palindrome's digits. So collect the **different** digit multisets
(sort the digits to get a key).

**Count arrangements per multiset.** All arrangements: `n! / (c₀! c₁! … c₉!)`. Subtract the ones that start with 0 (fix a 0 in front and
arrange the rest).

## Approaches

### 1. List every n-digit palindrome (it is fixed by its first half), keep those divisible by k, and remember their digit multisets; for each different multiset, count its arrangements that do not start with 0

**Complexity.** O(10^⌈n/2⌉ · n).

<!-- code: palindromes_to_multisets -->

## The general form

*"Can be rearranged into X": list all X, reduce to digit counts, count arrangements with the multinomial formula.*

- 3272 Find the Count of Good Integers.
- 2081 Sum of k-Mirror Numbers.

## Edge cases

- `n = 1`.

## Related problems

- 2081.
