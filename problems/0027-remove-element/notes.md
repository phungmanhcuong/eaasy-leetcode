## The task

Remove every occurrence of `val` from an array in place. Return `k`, the number of remaining values; they must
occupy the first `k` places, **in any order**. What lies behind them does not matter.

## Background

This is the plainest member of the **in-place compaction** family introduced in problem 26: one index reads, one
index marks where the next kept value goes, and the test for keeping is `x != val`.

The sentence "in any order" in the statement opens a second design: when order is free, a removed slot can be
filled with the **last** element instead of shifting everything after it. That is the *swap-with-last delete*, the
O(1) way to delete from an unordered array, used whenever an array serves as a bag (see 380 Insert Delete
GetRandom O(1)).

The two differ in the number of **writes**:

| | writes | order |
|---|---|---|
| read/write pointers | one per kept element | kept |
| swap with last | one per removed element | not kept |

So the first is better when few elements stay, the second when few elements go.

## Approaches

### 1. Read pointer and write pointer (keeps the order)

Copy each value that is not `val` to the write position.

**Complexity.** Time O(n), space O(1); `n − removed` writes.

**Choose it when** in doubt, or when the order must be kept (a stable removal).

<!-- code: read_write -->

### 2. Overwrite with the last element (order not kept)

When `nums[i]` is `val`, copy the last element of the active part into slot `i` and shrink the active part by
one. Do **not** advance `i`: the element pulled in has not been examined and may itself be `val`.

**Complexity.** Time O(n), space O(1); one write per removed element.

**Choose it when** removals are rare and elements are expensive to move.

<!-- code: swap_with_last -->

## The general form

See the table in [problem 26](../0026-remove-duplicates-from-sorted-array/README.md): *keep the elements that pass
a test, in place*. The swap-with-last variant generalises to **partitioning**: elements that pass go to the front,
the others to the back, by swapping from both ends. That is the core step of quicksort and quickselect (215), of
905 Sort Array By Parity, and, with three regions, of 75 Sort Colors.

## Edge cases

- Empty array.
- `val` absent; every element equal to `val`.
- The last element is also `val` (approach 2 must re-check the slot).

## Related problems

- 26 Remove Duplicates from Sorted Array, 283 Move Zeroes, 75 Sort Colors, 380 Insert Delete GetRandom O(1).
