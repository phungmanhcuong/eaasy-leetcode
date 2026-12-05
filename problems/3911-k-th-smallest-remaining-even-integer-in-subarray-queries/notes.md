## The task

`nums` is strictly increasing. For each query `[l, r, k]`, remove the numbers of `nums[l..r]` from the list 2, 4, 6, 8, … and return the `k`-th number
that is left.

## Background

**Only even numbers matter.** Odd numbers are not in the list anyway. Because `nums` is sorted, the even numbers of `nums[l..r]` are one block of the
sorted list of all even numbers in `nums`; prefix counts find that block.

**Kth missing.** The `j`-th removed even `E_j` is the `(E_j/2)`-th even number, so `E_j/2 − j` evens survive before it. This only grows with `j`. If
`c` removed evens come before the answer, the answer is the `(k + c)`-th even number, `2(k + c)`. A removed even comes before the answer exactly when
fewer than `k` evens survive before it, so binary search finds `c`.

## Approaches

### 1. The even numbers inside nums[l..r] form one block of the sorted list of all even numbers in nums; the j-th removed even E_j has E_j/2 - j survivors before it, which only grows with j; binary-search how many removed evens come before the answer, then the answer is 2 * (k + that count)

**Complexity.** O(n + q log n).

<!-- code: removed_evens -->

## The general form

*k-th number not in a sorted list: binary search on "how many are missing before this item".*

- 3911 K-th Smallest Remaining Even Integer in Subarray Queries.
- 1539 Kth Missing Positive Number.

## Edge cases

- No even numbers in the subarray (`2k`).
- Very large `k`: the answer is at most 2 · (10⁹ + 10⁵), which still fits in a 32-bit integer.

## Related problems

- 1539.
