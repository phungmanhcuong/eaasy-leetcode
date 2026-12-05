## The task

A string of `I` and `D` of length `n` describes a permutation of `0 … n`: `s[i] = 'I'` means
`perm[i] < perm[i+1]`, `'D'` means `perm[i] > perm[i+1]`. Return **any** such permutation.

## Background

**Greedy with the extremes.** Keep the range `[low, high]` of unused numbers (initially `[0, n]`).

- `s[i] = 'I'`: place `low`. Whatever comes next is larger, because every remaining number is larger.
- `s[i] = 'D'`: place `high`. Whatever comes next is smaller.

Each step satisfies its own constraint **regardless of future choices**, and removes one end of the range, so
the remaining numbers stay a contiguous range. After `n` steps one number remains (`low == high`) and takes
the last position.

**Why extremes.** Choosing an extreme value is the only choice that can never be contradicted later: this is
the general recipe for constructing a sequence from local order constraints.

**Checking.** Many permutations are valid; the tests verify the permutation property and every comparison.

**Counting instead of constructing** is a different problem: the number of valid permutations needs a DP over
the rank of the last element ([problem 903](../0903-valid-permutations-for-di-sequence/README.md)). The
**lexicographically smallest** one (484, 2375) is built by reversing runs of `D`.

## Approaches

### 1. For I take the smallest unused number, for D the largest; the last number is what remains

**Complexity.** O(n) time.

<!-- code: low_high -->

## The general form

*Permutations described by a D / I pattern:*

| Question | Method |
|---|---|
| any permutation (942) | low / high greedy |
| lexicographically smallest (484, 2375) | start from the identity, reverse each run of D |
| number of permutations (903) | DP on the rank of the last element |

## Edge cases

- All `I` (ascending) or all `D` (descending).
- A single character.
- Alternating patterns.

## Related problems

- 903 Valid Permutations for DI Sequence, 484 Find Permutation, 2375.
