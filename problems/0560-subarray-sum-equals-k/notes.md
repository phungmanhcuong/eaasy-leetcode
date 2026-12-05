## The task

Count the contiguous non-empty subarrays whose sum equals `k`. The array may contain negative numbers.

## Background

**Why not a sliding window.** With only positive numbers, growing a window increases its sum and shrinking
decreases it, so two pointers work (problems 209, 713). **Negative numbers destroy that monotonicity**: a window
that is too large may become right again by growing. The reliable tool is prefix sums with a hash map.

**Subarray sums are differences of prefix sums.** With `P[i]` = sum of the first `i` elements,

```text
sum(nums[i … j−1]) = P[j] − P[i]
sum = k    ⟺    P[i] = P[j] − k
```

So for each end `j`, the number of subarrays ending there with sum `k` is the **number of earlier prefixes whose
sum equals `P[j] − k`**. Keep a hash map *prefix sum → how many times it has occurred*; one pass:

```text
count += seen[prefix − k]
seen[prefix] += 1
```

This is two-sum's complement lookup (problem 1) applied to prefix sums, with **counts** because several earlier
prefixes may have the same sum.

**Two details.**

- **Seed `seen[0] = 1`:** the empty prefix. Without it, subarrays that start at index 0 are missed.
- **Look up before inserting** the current prefix. Otherwise, when `k = 0`, the current prefix would match
  itself and count an empty subarray.

**This pattern is one of the most reused in array problems.** Change what is accumulated or what is stored and
it solves a family: remainders (523, 974), balances (525), XOR (1442), parity counts (1248, 1371), tree paths
(437).

## Approaches

### 1. Running prefix sum with a map of how often each prefix sum has occurred

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: prefix_count_map -->

### 2. Extend from every start, keeping a running sum

**Complexity.** O(n²): 4·10⁸ steps at the limit (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

See the table in [problem 523](../0523-continuous-subarray-sum/README.md). *Count or find subarrays with an
exact property of their sum: a hash map over prefix values.*

| Stored in the map | Problems |
|---|---|
| count of each prefix sum | 560, 930 Binary Subarrays With Sum, 1248 Count Number of Nice Subarrays |
| count of each prefix remainder | 974 Subarray Sums Divisible by K |
| first index of each prefix value | 525, 523, 325 (longest subarray) |
| last index of each prefix value | 1590, 209-style shortest subarrays |
| counts along a root path, with backtracking | 437 Path Sum III |

## Edge cases

- `k = 0` with zeros in the array (many subarrays; no empty ones).
- Negative numbers and negative `k`.
- A subarray that starts at index 0.
- The same prefix sum occurring several times.

## Related problems

- 523 Continuous Subarray Sum, 974 Subarray Sums Divisible by K, 437 Path Sum III, 1 Two Sum.
