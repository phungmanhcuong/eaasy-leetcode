## The task

Count triples `i < j ≤ k` such that `a = arr[i] ^ … ^ arr[j−1]` equals `b = arr[j] ^ … ^ arr[k]`.

## Background

**`a == b` exactly when `a ^ b == 0`.** And `a ^ b` is the XOR of the whole block `arr[i..k]`. So `j` does
not matter at all: whenever the block `arr[i..k]` has XOR 0, **every** `j` between `i + 1` and `k` works,
which is `k − i` choices.

**Blocks with XOR 0 via prefix XORs.** With `prefix[t]` = XOR of the first `t` elements, the block `arr[i..k]`
has XOR 0 exactly when `prefix[i] == prefix[k + 1]`.

**Two versions.**

- Try every `(i, k)` and keep a running XOR: O(n²), fine for `n ≤ 300`.
- In one pass: for each `k`, all earlier equal prefixes at indexes `i₁, i₂, …` add `(k − i₁) + (k − i₂) + …`
  = `count · k − (sum of the indexes)`. Keep both numbers per prefix value: O(n).

**Related prefix-XOR problems:** 1310 (XOR queries), 1371, 1915.

## Approaches

### 1. a == b exactly when the XOR of arr[i..k] is 0, i.e. prefix[i] == prefix[k+1]; every such pair gives k - i choices of j

**Complexity.** O(n) time and space.

<!-- code: equal_prefix_xor -->

### 2. Try every (i, k) with XOR 0 over arr[i..k]; add k - i

**Complexity.** O(n²) time, O(1) space.

<!-- code: all_pairs -->

## The general form

*Subarrays with XOR (or sum) 0: equal prefix values.*

- 1442 Count Triplets That Can Form Two Arrays of Equal XOR.
- 560 Subarray Sum Equals K.
- 1310 XOR Queries of a Subarray.

## Edge cases

- One element (0).
- All elements equal.

## Related problems

- 560, 1310.
