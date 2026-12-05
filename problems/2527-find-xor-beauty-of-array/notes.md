## The task

For every triple of indexes `(i, j, k)` (repeats allowed), take `((nums[i] | nums[j]) & nums[k])`. Return the XOR of all
of them.

## Background

**Pairs cancel.** XOR-ing the same value twice gives 0. The terms for `(i, j, k)` and `(j, i, k)` are equal, so whenever
`i ≠ j` they cancel. Only `i = j` is left: `(nums[i] & nums[k])`.

**Again.** `nums[i] & nums[k]` equals `nums[k] & nums[i]`, so for `i ≠ k` those cancel too. Only `i = j = k` remains:
`nums[i]` itself. So the answer is the XOR of all numbers.

## Approaches

### 1. Terms ((a | b) & c) for (i, j, k) and (j, i, k) are equal and cancel in XOR; what remains reduces to the XOR of all numbers

**Complexity.** O(n).

<!-- code: xor_all -->

## The general form

*Big XOR sums: look for pairs of equal terms; they cancel.*

- 2527 Find Xor-Beauty of Array.
- 2425 Bitwise XOR of All Pairings.

## Edge cases

- One number.

## Related problems

- 2425.
