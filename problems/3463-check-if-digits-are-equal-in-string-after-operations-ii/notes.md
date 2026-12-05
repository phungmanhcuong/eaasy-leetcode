## The task

Same as [problem 3461](../3461-check-if-digits-are-equal-in-string-after-operations-i/README.md), but the string can have 10⁵ digits, so
simulating is too slow.

## Background

**Pascal's triangle appears.** Each round adds neighbours, just like building Pascal's triangle. After `n − 2` rounds, the first final digit is
`Σ C(n − 2, i) · s[i]` and the second is `Σ C(n − 2, i) · s[i + 1]`, both mod 10.

**Binomial coefficients mod 10.** 10 is not prime, so split it: 10 = 2 · 5.

- Mod 2 and mod 5 come from Lucas' theorem: write `n` and `k` in base `p` and multiply the small binomials of matching digits. (Mod 2 this is just
  "every bit of `k` is set in `n`".)
- Then find the number from 0 to 9 with both remainders: the mod-5 value, or that plus 5, whichever has the right parity.

## Approaches

### 1. After all the rounds, each final digit is a sum of the original digits times binomial coefficients C(n - 2, i), mod 10; get C mod 2 and C mod 5 with Lucas' theorem and join them into C mod 10

**Complexity.** O(n log n).

<!-- code: binomials_mod_ten -->

## The general form

*Repeated neighbour sums: the result uses binomial coefficients; for a composite modulus, use Lucas per prime and join the remainders (Chinese
remainder theorem).*

- 3463 Check If Digits Are Equal in String After Operations II.
- 2221 Find Triangular Sum of an Array.

## Edge cases

- Very long strings.

## Related problems

- 3461, 2221.
