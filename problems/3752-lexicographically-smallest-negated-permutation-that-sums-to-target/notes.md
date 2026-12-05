## The task

Use each number from 1 to `n` once, some of them negated, in any order, so that the sum equals `target`. Return the smallest such list (dictionary
order), or an empty list.

## Background

**Which numbers to negate.** Negating a set `S` lowers the sum by `2 · sum(S)`. So `sum(S)` must be `(n(n+1)/2 − target) / 2`, a whole number between
0 and `n(n+1)/2`.

**Smallest list.** Put the negated numbers first, most negative first, then the rest in increasing order. To make the first entries as small as
possible, `S` should hold the biggest numbers it can: take numbers from `n` downwards while they still fit. With the numbers 1 to `n`, this greedy
always reaches the needed sum exactly.

## Approaches

### 1. Negating a set S changes the sum from n(n+1)/2 to n(n+1)/2 - 2 * sum(S), so S must add up to a fixed amount; take numbers into S from n downwards while they fit (this makes the most negative numbers as big as possible), then list S's numbers negated from largest to smallest, then the rest in increasing order

**Complexity.** O(n).

<!-- code: negate_biggest_first -->

## The general form

*Smallest arrangement with a sum rule: decide which items change sign (greedy from large), then sort.*

- 3752 Lexicographically Smallest Negated Permutation that Sums to Target.
- 494 Target Sum.

## Edge cases

- `target` out of reach or with the wrong parity (empty list).

## Related problems

- 494.
