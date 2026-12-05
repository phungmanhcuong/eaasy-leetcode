## The task

A secret array `arr` of `n` numbers and a secret `k > 0` produced `lower = arr − k` and `higher = arr + k`. You get the
`2n` numbers of both, shuffled together. Return any `arr` that fits.

## Background

**Guess `k` from the smallest number.** The smallest number must be in `lower`, and its partner in `higher` is exactly
`2k` bigger, so `2k` is its gap to one of the other numbers. With at most 1,000 numbers, try each such gap (it must be
even and positive).

**Check one guess greedily,** as in [problem 2007](../2007-find-original-array-from-doubled-array/README.md): the
smallest unused number must be a "lower" one, so pair it with the number `2k` above it and remove both. If a partner
is missing, the guess is wrong.

**Checking.** Any array that fits is accepted.

## Approaches

### 1. The smallest number is some original minus k, so its partner (plus k) is one of the others: try each gap to it as 2k; for one k, pair the smallest unused number x with x + 2k, greedily, using counts

**Complexity.** O(n²).

<!-- code: try_each_k -->

## The general form

See [problem 2007](../2007-find-original-array-from-doubled-array/README.md): pair items smallest first; when a key
number is unknown, try each candidate the smallest item allows.

- 2122 Recover the Original Array.
- 2007 Find Original Array From Doubled Array.

## Edge cases

- The first gap tried is not the right one.
- Repeated numbers.

## Related problems

- 2007.
