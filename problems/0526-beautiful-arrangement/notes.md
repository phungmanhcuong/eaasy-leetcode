## The task

Count the permutations `perm` of `1 … n` (positions 1-based) in which, for every position `i`, either
`perm[i]` is divisible by `i` or `i` is divisible by `perm[i]` (n ≤ 15).

## Background

**Counting constrained permutations.** All n! permutations (1.3·10¹² for n = 15) cannot be enumerated; two
standard tools cut the work.

**1. Backtracking that never completes an invalid prefix.** Fill the positions one at a time, trying only
numbers that are unused **and** satisfy the divisibility rule for that position. Dead ends are abandoned
immediately, so the search visits valid prefixes only.

*Which position first?* A classic pruning heuristic: **place the most constrained item first**. Large positions
have few compatible numbers (position 13 accepts only 1 and 13), so filling positions from `n` down to 1 fails
fast; filling from 1 upwards explores many prefixes that die late. The count is the same; the running time
differs by orders of magnitude.

**2. DP over subsets.** Fill positions 1, 2, 3, … in order. After `k` positions, what matters for the future is
only **which numbers have been used**, not their order. So define

```text
ways[mask] = number of valid arrangements of the numbers in `mask` on positions 1 … |mask|
```

The next position is `|mask| + 1` (the popcount), so the mask alone is the state. From each mask, add any unused
number that fits the next position. 2¹⁵ = 32 768 states with at most 15 transitions each.

The DP **merges** all partial arrangements that used the same set of numbers, which is exactly what the
backtracking search recomputes again and again. This relationship (search → memoise on the set of used items)
is the standard derivation of bitmask DP.

## Approaches

### 1. Fill the positions one by one with any unused number that fits

**Complexity.** Proportional to the number of valid partial arrangements; fast in practice when the constrained
positions are filled first.

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. DP over the set of used numbers: the position is the size of the set

**Complexity.** O(2ⁿ · n) time, O(2ⁿ) space.

**Choose it when** a guaranteed bound is wanted, or the same pattern must scale to harder constraints.

<!-- code: bitmask_dp -->

## The general form

See the bitmask table in [problem 464](../0464-can-i-win/README.md). *Count or optimise assignments of n items
to n slots (n ≤ ~20): state = set of items used, slot = size of the set.*

- 526 Beautiful Arrangement (count valid permutations).
- 1947 Maximum Compatibility Score Sum, 2172 (best assignment).
- 1879 Minimum XOR Sum of Two Arrays.
- 996 Number of Squareful Arrays (state also needs the last element).
- 943 Find the Shortest Superstring, 847 (travelling-salesman style: mask + last).

## Edge cases

- n = 1.
- The number 1 (fits every position) and position 1 (accepts every number).
- Large primes (a prime `p > n/2` can only stand at position 1 or `p`).

## Related problems

- 46 Permutations, 667 Beautiful Arrangement II, 1947, 464 Can I Win.
