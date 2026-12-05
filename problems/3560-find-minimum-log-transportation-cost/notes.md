## The task

Two logs of lengths `n` and `m` must go on 3 trucks, each carrying at most one log of length at most `k`. Cutting a log of length `x` into pieces
`len1` and `len2` costs `len1 · len2`. Return the least cutting cost.

## Background

**At most one log needs a cut.** Each log is at most `2k` long, and there are 3 trucks: two logs plus one extra piece. So at most one log can be
cut, into two pieces, both at most `k`.

**Which cut?** For a log of length `L > k`, the pieces `a` and `L − a` must both be at most `k`. The product `a · (L − a)` is smallest when the
pieces are as uneven as possible: `k` and `L − k`.

## Approaches

### 1. Each log is at most 2k long, so at most one log is too long for a truck; cut it once into k and the rest, which costs k * (length - k); if both fit, nothing needs cutting

**Complexity.** O(1).

<!-- code: cut_the_long_log -->

## The general form

*Minimise a product with a fixed sum: make the two parts as uneven as allowed.*

- 3560 Find Minimum Log Transportation Cost.
- 1716 Calculate Money in Leetcode Bank.

## Edge cases

- Both logs already fit (0).

## Related problems

- 1716.
