## The task

`num` is a very long number written as a string. Return the smallest number at least `num`, with **no zero digits**, whose digit product is
divisible by `t`. Return `"-1"` if there is none.

## Background

**Which `t` can work?** A digit product only has the primes 2, 3, 5 and 7. If `t` has any other prime factor, the answer is `"-1"`.

**What to cover.** Write `t = 2^a · 3^b · 5^c · 7^d`. The digits must cover these exponents.

**The fewest digits for a need.** 5s and 7s need their own digits. Pairs of 3s are best covered by a 9, triples of 2s by an 8, and a leftover
3 with a leftover 2 by a 6; whatever is left becomes 3, 4 or 2. Sorting these digits small to large, and putting 1s in front, gives the
smallest way to fill some number of positions.

**Keep as much of `num` as possible.** Try the longest prefix first: keep `num[0..i−1]`, raise digit `i` as little as possible, and fill the
rest. The prefix may not include a 0. If nothing fits, the answer is longer than `num`: 1s followed by the needed digits.

## Approaches

### 1. t must only use the primes 2, 3, 5, 7; keep the longest possible prefix of num, raise the next digit as little as possible, and fill the rest with 1s followed by the fewest digits that cover the missing primes (9s and 8s first, sorted small to large); if nothing fits, use a longer number

**Complexity.** O(n · 9 · 4).

<!-- code: keep_prefix -->

## The general form

*"Smallest number at least N with a digit rule": keep the longest prefix, raise one digit, then fill the rest as small as possible.*

- 3348 Smallest Divisible Digit Product II.
- 3345 Smallest Divisible Digit Product I.

## Edge cases

- `num` itself works.
- `num` contains a 0.
- A longer number is needed.

## Related problems

- 3345.
