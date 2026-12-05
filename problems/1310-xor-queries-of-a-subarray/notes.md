## The task

For each query `[left, right]`, return the XOR of `arr[left] … arr[right]`.

## Background

**Prefix XOR works like prefix sums.** Let `prefix[i]` be the XOR of the first `i` elements. XOR has a
special property: anything XORed with itself is 0. So

```text
XOR of arr[left..right] = prefix[right + 1] XOR prefix[left]
```

The elements before `left` appear in both prefixes and cancel out. Each query takes O(1) after one pass to
build the prefixes.

**XOR is its own "subtraction".** For sums you subtract the earlier prefix; for XOR you XOR it again.

**Related:** 303 (range sum), 1442 (count triplets with equal XOR), 1177 (letter parities with XOR), 1738.

## Approaches

### 1. Keep prefix XORs; the XOR of a range is the XOR of two prefixes

**Complexity.** O(n + q) time, O(n) space.

<!-- code: prefix_xor -->

## The general form

*Range queries with an operation you can "undo": prefix values.*

- 1310 XOR Queries of a Subarray (XOR undoes itself).
- 303 Range Sum Query - Immutable (subtraction undoes addition).
- 1442 Count Triplets That Can Form Two Arrays of Equal XOR.
- 1177 Can Make Palindrome from Substring.

## Edge cases

- A range of one element.
- Equal values that cancel.

## Related problems

- 303, 1442, 1177.
