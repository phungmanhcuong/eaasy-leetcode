## The task

Given an integer as a string (up to 18 digits), return the **closest palindrome that is not the number
itself**. On a tie return the smaller one.

## Background

Searching outwards from `n` one number at a time can take 10⁹ steps for an 18-digit input. The answer is found
among a **handful of constructed candidates**.

**A palindrome is determined by its left half.** To stay close to `n`, keep the most significant digits and
adjust the least significant ones: take the **left half** of `n` (including the middle digit when the length is
odd) and **mirror** it onto the right.

**Three candidates from the half.** Mirroring the half `h` as it is gives the closest palindrome with that
prefix. It may be `n` itself (if `n` is a palindrome), or the true nearest may need the prefix one higher or
one lower. So build the palindromes from `h − 1`, `h` and `h + 1`.

```text
n = 12932:   h = 129   →  12821, 12921, 13031       →  12921
n = 1283:    h = 12    →  1111, 1221, 1331          →  1331 (distance 48) beats 1221 (62)
```

**Two candidates for a change of length.** When the half changes its number of digits (`h − 1` drops from 10 to
9, or `h + 1` rises from 99 to 100), the mirrored construction goes wrong. The palindromes just across a power
of ten cover those cases directly:

```text
99…9   (one digit fewer:  10^(len−1) − 1)          for n = 1000, 100, 10, 11
10…01  (one digit more:   10^len + 1)              for n = 999, 99
```

**Choose** among the five (after discarding `n` itself) the one with the smallest absolute difference, breaking
ties towards the smaller value.

Up to 18 digits fit in a signed 64-bit integer (and so does `10¹⁸ + 1`).

**The method.** *Reduce an "argmin over a huge set" to a few explicitly constructed candidates, including the
ones that cover the boundary cases.* The boundary candidates are exactly where solutions to this problem fail:
`"10"`, `"11"`, `"99"`, `"100"`, `"1000"`, `"999"`, `"1"`.

## Approaches

### 1. Mirror the left half, the half plus one and minus one; add 99…9 and 10…01; pick the closest

**Complexity.** O(d) for `d` digits.

<!-- code: five_candidates -->

## The general form

See [problem 479](../0479-largest-palindrome-product/README.md) (palindromes generated from halves).

- 564 Find the Closest Palindrome (nearest to a given number).
- 866 Prime Palindrome, 2081 Sum of k-Mirror Numbers (enumerate palindromes upwards by halves).
- 906 Super Palindromes (palindromes whose squares are palindromes).
- 1842 / 31 Next Palindrome Using Same Digits (next permutation of the half).
- 9 Palindrome Number (the check itself).

## Edge cases

- Single digits (`"1" → "0"`).
- Powers of ten and numbers just above (`"10"`, `"11"`, `"100"`, `"1001"`).
- All nines (`"99" → "101"`).
- A palindrome as input (it must not be returned).
- Ties (`"10001"`: 9999 and 10101 are equally far; the smaller wins).

## Related problems

- 9 Palindrome Number, 479 Largest Palindrome Product, 866 Prime Palindrome, 906 Super Palindromes.
