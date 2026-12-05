## The task

`perm` is a permutation of `1 … n` (with `n` odd). You are given `encoded[i] = perm[i] XOR perm[i + 1]`.
Rebuild `perm`.

## Background

**If we knew `perm[0]`, we could walk forward** as in
[problem 1720](../1720-decode-xored-array/README.md). So find the first element.

**Two XORs give it.**

- The XOR of the whole permutation is `1 XOR 2 XOR … XOR n`, since it holds exactly those numbers.
- `encoded[1] XOR encoded[3] XOR …` pairs up `perm[1]^perm[2]`, `perm[3]^perm[4]`, …: that is the XOR of every
  element **except** `perm[0]`. (This works because `n` is odd, so the elements after the first pair up
  exactly.)

So `perm[0]` = (XOR of everything) XOR (XOR of everything but the first).

## Approaches

### 1. XOR of 1..n gives the XOR of the whole permutation; XOR of every second encoded value gives the XOR of all but the first element; together they give the first element, then decode forward

**Complexity.** O(n).

<!-- code: first_from_xor -->

## The general form

*XOR puzzles: XOR the same thing two different ways to isolate one unknown.*

- 1734 Decode XORed Permutation.
- 1720 Decode XORed Array.
- 268 Missing Number.

## Edge cases

- The smallest case, `n = 3`.

## Related problems

- 1720, 268.
