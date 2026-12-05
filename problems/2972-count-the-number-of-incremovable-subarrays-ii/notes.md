## The task

Same as [problem 2970](../2970-count-the-number-of-incremovable-subarrays-i/README.md), but with up to 10⁵ numbers: count the
subarrays whose removal leaves a strictly increasing array.

## Background

**What is left is a prefix plus a suffix.** Both must be strictly increasing, and the prefix's last number must be smaller than the
suffix's first.

**Already increasing?** Then every subarray works: `n(n + 1)/2`.

**Otherwise, count pairs.** Let `nums[0..i]` be the longest increasing prefix.

- Keeping no suffix: any prefix of length 0 to `i + 1` works (`i + 2` choices).
- Keeping the suffix that starts at `j`: the prefix must end with a number below `nums[j]`. As `j` moves left, `nums[j]` gets
  smaller, so the pointer on the prefix only moves left too.

Stop when the suffix is no longer increasing.

## Approaches

### 1. What is left is a kept prefix plus a kept suffix; both must be increasing and the prefix's last number must be below the suffix's first; walk the suffix start from the right and move a pointer down the prefix to count the prefixes that fit

**Complexity.** O(n).

<!-- code: prefix_suffix_pointers -->

## The general form

*"Remove one middle piece": the rest is prefix + suffix; count matching pairs with two pointers.*

- 2972 Count the Number of Incremovable Subarrays II.
- 1574 Shortest Subarray to be Removed to Make Array Sorted.

## Edge cases

- Already increasing.
- Equal neighbours (not strictly increasing).

## Related problems

- 2970, 1574.
