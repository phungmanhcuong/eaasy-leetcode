## The task

With **at most one swap** of two elements, produce the lexicographically **largest** arrangement that is
**smaller** than the given array. If none exists, return the array unchanged.

## Background

The reasoning mirrors "next permutation" (31), with one swap instead of swap-plus-reverse.

**Where to swap.** To stay as large as possible, change the array as far to the **right** as possible. A
position `i` can be lowered only if some smaller value stands to its right. Scan from the right: while
`a[i] ≤ a[i+1]` the suffix is non-decreasing and offers nothing; the first `i` with `a[i] > a[i+1]` is the
rightmost position that can be lowered.

**What to swap in.** Position `i` should receive the **largest value smaller than `a[i]`** from the suffix.
The suffix `a[i+1 …]` is non-decreasing, so that value is the last element below `a[i]`: scan `j` from the
right while `a[j] ≥ a[i]`.

**Duplicates: the leftmost copy.** If the chosen value occurs several times, swapping with its **leftmost**
copy puts the larger `a[i]` at the earliest possible position of the suffix, which makes the result larger
(`[3, 1, 1, 3] → [1, 3, 1, 3]`, not `[1, 1, 3, 3]`).

**Why one swap is not the true previous permutation.** The exact predecessor would also reverse the suffix
to make it descending; with a single swap allowed, the swap above is the best possible.

## Approaches

### 1. Find the rightmost position that can be lowered, swap it with the largest smaller value to its right (the leftmost copy of that value)

**Complexity.** O(n) time.

<!-- code: rightmost_descent -->

## The general form

*Neighbouring arrangements in lexicographic order: scan from the right for the pivot, then choose its
partner.*

- 1053 Previous Permutation With One Swap.
- 31 Next Permutation (pivot, swap, reverse the suffix).
- 556 Next Greater Element III (digits of a number).
- 670 Maximum Swap (one swap, largest result).
- 1850 Minimum Adjacent Swaps to Reach the Kth Smallest Number.

## Edge cases

- A non-decreasing array (no smaller arrangement: unchanged).
- Several copies of the partner value (leftmost).
- The descent at the last two positions.
- A single element.

## Related problems

- 31 Next Permutation, 670 Maximum Swap, 556.
