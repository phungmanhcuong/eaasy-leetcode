## The task

`encoded[i] = arr[i] XOR arr[i + 1]`. Given `encoded` and `arr[0]`, rebuild `arr`.

## Background

**XOR undoes itself.** `(a XOR b) XOR a = b`. So `arr[i + 1] = arr[i] XOR encoded[i]`: start from `arr[0]` and
walk forward.

## Approaches

### 1. Since encoded[i] = arr[i] XOR arr[i+1], each next value is arr[i] XOR encoded[i]

**Complexity.** O(n).

<!-- code: xor_forward -->

## The general form

*Neighbour XORs or differences: rebuild by walking from a known value.*

- 1720 Decode XORed Array.
- 1734 Decode XORed Permutation.

## Edge cases

- One encoded value.

## Related problems

- 1734.
