## The task

One operation replaces an element of `arr1` by **any element of `arr2`** (elements of `arr2` may be reused).
Return the minimum number of operations that make `arr1` **strictly increasing**, or −1.

## Background

**What must the state remember?** Processing `arr1` left to right, the only thing the future depends on is
the **value of the last element** of the prefix (it bounds the next one from below). So the DP is a map

```text
best[last value] = fewest operations to make the prefix strictly increasing and end with that value
```

**Two choices for the next element `x`,** from a state `(last, ops)`:

- **keep** `x`, if `x > last`: state `(x, ops)`;
- **replace** it, and then greedily by the **smallest element of `arr2` greater than `last`**: state
  `(that value, ops + 1)`. A smaller last value dominates a larger one at equal cost, so no other
  replacement needs to be considered. Found by binary search in the sorted, de-duplicated `arr2`.

Merge equal last values by keeping the minimum cost. If no state survives, the answer is −1; otherwise the
smallest cost at the end.

**Size of the state.** After each step the possible last values are the kept element or elements of
`arr2`: at most `m + 1` states. O(n · m · log m) in total, 2000 · 2000 · 11 in the worst case; in practice
far fewer states are alive.

**Pruning dominated states.** A state with a larger last value **and** a cost not smaller than another
state is useless; keeping only the Pareto front makes the map small.

**Alternative formulation.** `dp[i][k]` = smallest possible last value after processing `i` elements with
`k` operations: the same information indexed the other way round.

**Same idea, "last value as the key":** 801 (minimum swaps to make sequences increasing: two states), 1218,
300 (patience sorting keeps, for each length, the smallest last value: exactly the dominance argument),
2111.

## Approaches

### 1. DP mapping each possible last value to the fewest operations; for the next element either keep it or replace it by the smallest candidate above the last value

**Complexity.** O(n · m · log m) time in the worst case, O(m) space.

<!-- code: dp_last_value_to_operations -->

## The general form

*Make a sequence increasing with the fewest changes: DP keyed by the last value, dominated states dropped.*

- 1187 Make Array Strictly Increasing (replacements from a pool).
- 801 Minimum Swaps To Make Sequences Increasing (two parallel arrays).
- 300 Longest Increasing Subsequence (keep the most, `n − LIS` changes when any value is allowed).
- 2111 Minimum Operations to Make the Array K-Increasing.
- 1964 Find the Longest Valid Obstacle Course at Each Position.

## Edge cases

- Already strictly increasing (0).
- Equal neighbours (one of them must change).
- `arr2` too small or too low to finish (−1).
- Duplicates in `arr2` (irrelevant after de-duplication).

## Related problems

- 801, 300 Longest Increasing Subsequence, 2111.
