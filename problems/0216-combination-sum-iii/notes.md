## The task

Find all sets of `k` **different** digits from 1 to 9 that add up to `n`. Each set is listed once.

## Background

The third member of the Combination Sum family (39: reuse allowed; 40: duplicates in the input; here: a fixed
count from a fixed pool). The template is that of problem 77 (choose `k` of `n` in increasing order) with a
running sum added.

**Two constraints, two pruning rules.**

- **Enough digits left** (from problem 77): if `left` digits are still to be chosen, the next one `d` must leave
  `left − 1` larger digits: `d ≤ 10 − left`.
- **Budget** (from problem 39): `d` cannot exceed the remaining sum; since digits are tried in increasing order,
  the loop can stop at the first one that does.

Stronger bounds exist (the smallest and largest sums still reachable with `left` digits from `d` on), and for a
pool of nine digits they hardly matter. What matters is recognising **which** bounds a constraint gives; a
search with a count and a sum has both a "can still be filled" and a "has not overshot" test.

**A tiny search space invites brute force.** There are only 2⁹ = 512 subsets of the digits. Enumerating all of
them as bitmasks (problem 78) and keeping those with the right size and sum is a legitimate solution, and the
kind of observation worth making aloud: *how large is the input space really?* When it is tiny, the simplest
exhaustive method is the most reliable one.

## Approaches

### 1. Backtracking over digits in increasing order with two bounds

**Complexity.** At most C(9, k) leaves, each copied in O(k).

**Choose it when** asked this question; the same code scales to larger pools.

<!-- code: backtracking -->

### 2. Try all 512 subsets of the digits 1–9

**Complexity.** 512 subsets × 9 bits: constant.

**Choose it when** the pool is this small; the Python version uses `itertools.combinations`, which is the same
enumeration restricted to size k.

<!-- code: bitmask -->

## The general form

See the table in [problem 40](../0040-combination-sum-ii/README.md) for the family, and problem 77 for the
choose-k skeleton. Fixed-pool selections with a target:

- 216 Combination Sum III (digits, exact count and sum).
- 1286 Iterator for Combination, 77 Combinations (count only).
- 698 Partition to K Equal Sum Subsets, 473 Matchsticks to Square (several groups with equal sums: bitmask DP or
  backtracking with strong pruning).
- 2305 Fair Distribution of Cookies, 1723: assign items to k groups, minimise the largest.

## Edge cases

- `n` below the smallest possible sum `1 + 2 + … + k` or above the largest `9 + 8 + …`.
- `k = 9` (only one candidate set).
- A unique answer; several answers.

## Related problems

- 39 Combination Sum, 40 Combination Sum II, 77 Combinations, 78 Subsets.
