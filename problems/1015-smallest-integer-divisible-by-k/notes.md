## The task

Return the length of the smallest positive integer made only of the digit 1 (a *repunit*: 1, 11, 111, …)
that is divisible by `k`, or −1 if none exists.

## Background

**Work with remainders, not with the numbers.** The repunits grow without bound (the answer can have 10⁵
digits), but only their remainders modulo `k` matter, and those follow a recurrence:

```text
R₁ = 1,   R_{m+1} = 10 · R_m + 1        ⇒        r_{m+1} = (10 · r_m + 1) mod k
```

**At most `k` steps (pigeonhole).** There are `k` possible remainders. Among `r₁ … r_k`, either one is 0, or
two are equal, say `r_i = r_j` with `i < j`; then the sequence cycles and never reaches a value it has not
already visited. So if no 0 appears within `k` steps, none ever will.

**When does a solution exist?** A repunit ends in 1: it is odd and not divisible by 5. So `k` divisible by 2
or 5 is hopeless. Conversely, if `gcd(k, 10) = 1` a solution **always** exists: from `r_i = r_j`,
`R_j − R_i = R_{j−i} · 10^i` is divisible by `k`, and since `k` is coprime to 10, `k` divides `R_{j−i}`.

**The same two ideas** (*carry only the remainder; a finite state space forces a cycle*) solve 1018 (binary
prefix divisible by 5), 166 (recurring decimals), 957 (prison cells), 202 (happy number).

## Approaches

### 1. Build the repunit digit by digit modulo k; within k steps the remainder is 0 or the search is hopeless

**Complexity.** O(k) time, O(1) space.

<!-- code: iterate_remainders -->

## The general form

*Divisibility of a number built digit by digit: track the remainder with Horner's rule.*

- 1015 Smallest Integer Divisible by K (append 1).
- 1018 Binary Prefix Divisible By 5 (append a bit).
- 2575 Find the Divisibility Array of a String.
- 166 Fraction to Recurring Decimal (remainders repeat).
- 1291-style digit constructions.

## Edge cases

- `k = 1` (length 1).
- Even `k` and multiples of 5 (−1).
- `k = 3`, `k = 9` (length = k).
- Large primes (the length divides `k − 1`).

## Related problems

- 1018 Binary Prefix Divisible By 5, 2575, 166.
