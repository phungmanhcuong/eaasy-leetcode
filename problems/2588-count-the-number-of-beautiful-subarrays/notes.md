## The task

One operation picks two numbers in a subarray and a bit that both have set, and clears that bit in both. A subarray is
*beautiful* if it can be made all zeros. Count the beautiful subarrays.

## Background

**Bits disappear in pairs.** Each operation removes a bit from two numbers at once. So a subarray can be cleared exactly
when every bit is set in an even number of its numbers, which means its XOR is 0.

**Count subarrays with XOR 0.** A subarray's XOR is the XOR of two prefix XORs, so it is 0 when the two prefixes are equal.
Count pairs of equal prefix XORs as you go.

## Approaches

### 1. A subarray can be cleared exactly when every bit appears an even number of times in it, i.e. its XOR is 0; count pairs of equal prefix XORs

**Complexity.** O(n).

<!-- code: prefix_xor -->

## The general form

See [problem 560](../0560-subarray-sum-equals-k/README.md): subarrays with a fixed total: count equal (or matching) prefix
values.

- 2588 Count the Number of Beautiful Subarrays.
- 560 Subarray Sum Equals K.

## Edge cases

- Zeros (every subarray of zeros counts).

## Related problems

- 560.
