## The task

Count the subarrays containing **exactly `k` odd numbers**.

## Background

**Map to 0/1.** Replace each number by `x & 1` (1 if odd). The question becomes: subarrays with **sum
exactly `k`** in a binary array: [problem 930](../0930-binary-subarrays-with-sum/README.md) in disguise.

**Prefix counts.** With `P` = number of odd values in the prefix, a subarray `(i, j]` qualifies iff
`P[j] − P[i] = k`; count earlier prefixes with value `P[j] − k`. Since `P` is at most `n`, an array of
counters suffices.

**At-most difference.** "At most `k` odd" is monotone (a sliding window works); exactly `k` =
`atMost(k) − atMost(k − 1)`.

**The even numbers around** the `k` odd values multiply the count: with `a` evens before the first chosen odd
value and `b` after the last, there are `(a + 1)(b + 1)` subarrays for that group: a third, direct way to
count.

## Approaches

### 1. Count earlier prefixes with exactly (current odd count - k) odd numbers

**Complexity.** O(n) time, O(n) space.

<!-- code: prefix_odd_counts -->

### 2. Subarrays with at most k odd numbers minus those with at most k - 1

**Complexity.** O(n) time, O(1) space.

<!-- code: at_most_difference -->

## The general form

See the table in [problem 930](../0930-binary-subarrays-with-sum/README.md).

- 1248 Count Number of Nice Subarrays.
- 930 Binary Subarrays With Sum, 560 Subarray Sum Equals K.
- 992 Subarrays with K Different Integers.

## Edge cases

- No odd number (0).
- `k` larger than the number of odd values (0).
- Even numbers at the ends.

## Related problems

- 930, 560, 992.
