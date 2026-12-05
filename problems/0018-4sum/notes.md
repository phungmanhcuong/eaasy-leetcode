## The task

Return every distinct group of four values from a list that adds up to a target. Each group is listed once; order
is free.

## Background

4Sum is 3Sum (problem 15) with one more outer loop, and it is the point where it pays to see the **recursive
definition** behind the family:

```text
kSum(start, k, target):
    k == 2:  two pointers on the sorted nums[start..]
    k  > 2:  for each distinct nums[i], i >= start:   nums[i] + kSum(i + 1, k - 1, target - nums[i])
```

Each level of recursion removes one value from the problem and one power of n is paid for it: O(n^(k−1)).

**Duplicates** are handled the same way at every level: after sorting, skip a value equal to its left neighbour
*within the same level* (`i > start`, not `i > 0`).

**Overflow.** Values go up to 10⁹ in absolute size and four of them are added: up to 4·10⁹, beyond the 32-bit
range (about 2.1·10⁹). In Java the sums must be `long`. Two of the cases in `cases.json` exist only to catch an
`int` sum that wraps around to the target.

## Approaches

### 1. Sort, fix two values, two pointers

Two nested loops choose the first two values (each skipping repeats), two pointers find the other two.

**Complexity.** Time O(n³) (n ≤ 200: at most 8·10⁶ pointer steps). Extra space for the sort.

**Choose it when** asked exactly 4Sum.

<!-- code: sort_two_pointers -->

### 2. General k-sum by recursion

The definition above, with a cheap pruning test: on sorted data the smallest possible sum of `k` values is
`k × nums[start]` and the largest is `k × nums[last]`; if the target is outside, return at once.

**Complexity.** Time O(n^(k−1)), recursion depth k.

**Choose it when** you want one function for 2Sum, 3Sum, 4Sum and beyond, or when an interviewer follows 4Sum with
"and for five?".

<!-- code: k_sum -->

## The general form

*k values with a given sum:*

- **List the groups:** this recursion; O(n^(k−1)).
- **Only count the groups, values from k different arrays (454 4Sum II):** *meet in the middle*: store all sums of
  the first half in a hash map, look up the complement for all sums of the second half: O(n^(k/2)).
- **Is any subset (of any size) summing to the target? (416, 494):** a different problem: subset-sum dynamic
  programming over the reachable sums.

## Edge cases

- Fewer than four values.
- Many equal values (`[2, 2, 2, 2, 2]` gives one group).
- Sums beyond the 32-bit range.
- Negative target.

## Related problems

- 15 3Sum, 16 3Sum Closest, 454 4Sum II, 1 Two Sum.
