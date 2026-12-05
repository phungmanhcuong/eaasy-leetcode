## The task

For each query, choose `k < 2^maximumBit` that maximises `(XOR of all numbers) XOR k`; then remove the last
number. Return the `k` for every query.

## Background

**The best XOR is all ones.** Every number is below `2^maximumBit`, so the XOR is too. The largest possible
result is `2^maximumBit − 1` (all ones), reached by `k = x XOR mask`, where `mask` is all ones.

**Removing the last number** is XOR-ing it out again (XOR undoes itself).

## Approaches

### 1. Keep the XOR of the current array; the best k is its complement within maximumBit bits; then drop the last number by XOR-ing it out

**Complexity.** O(n).

<!-- code: xor_complement -->

## The general form

*Maximise `x XOR k` with free choice of k: flip every bit of x within the allowed width.*

- 1829 Maximum XOR for Each Query.
- 1310 XOR Queries of a Subarray.

## Edge cases

- All zeros (k is all ones).

## Related problems

- 1310.
