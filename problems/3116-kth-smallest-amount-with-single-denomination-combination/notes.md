## The task

Each coin value can be used any number of times, but you may **not** mix different coins. Return the `k`-th smallest amount you can make.

## Background

**The amounts are multiples.** You can make `x` exactly when `x` is a multiple of some coin.

**Binary search the answer.** "How many amounts up to `x`?" only grows with `x`. Count it with inclusion-exclusion: add the multiples of each
coin, subtract the multiples of each pair's lcm (counted twice), add back triples, and so on. With at most 15 coins there are at most
32,767 subsets.

## Approaches

### 1. Binary search the answer x; count the amounts up to x that are a multiple of at least one coin using inclusion-exclusion over subsets of coins (with the lcm of each subset)

**Complexity.** O(2ᶜ · log(answer)).

<!-- code: search_and_count -->

## The general form

*"k-th smallest multiple of any of these numbers": binary search plus inclusion-exclusion with lcms.*

- 3116 Kth Smallest Amount With Single Denomination Combination.
- 878 Nth Magical Number.

## Edge cases

- One coin (`coin × k`).
- Coins that divide each other.

## Related problems

- 878.
