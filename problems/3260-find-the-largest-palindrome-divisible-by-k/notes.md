## The task

Return the largest `n`-digit palindrome that is divisible by `k` (`k` from 1 to 9), as a string.

## Background

**Only half the digits are free.** Digit `i` of the first half is copied to its mirror position. Together they add `d · weight_i` to the
number modulo `k`, where `weight_i = 10^i + 10^(mirror)` (mod `k`).

**First, what can the inner digits still do?** Going from the middle outwards, list which remainders the remaining digits can add up to.

**Then pick digits greedily.** From the outermost digit inwards, choose the biggest digit that still lets the total reach 0 modulo `k`.
Bigger outer digits always make a bigger number.

## Approaches

### 1. A palindrome is fixed by its first half; each half-digit adds digit x (its weight mod k); first work out which remainders the inner digits can still reach, then pick each digit from the outside in, as big as possible while a total of 0 mod k stays reachable

**Complexity.** O(n · k · 10).

<!-- code: greedy_digits -->

## The general form

*Biggest number with a divisibility rule: precompute which remainders are still reachable, then choose digits greedily from the front.*

- 3260 Find the Largest Palindrome Divisible by K.
- 1363 Largest Multiple of Three.

## Edge cases

- `n = 1` (a single digit).

## Related problems

- 1363.
