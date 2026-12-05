## The task

Return the XOR of `arr1[i] AND arr2[j]` over **every** pair `(i, j)`.

## Background

**Look at one bit at a time.** A bit of `a AND b` is 1 only when both bits are 1. The XOR of all pairs is 1 in
that bit when an **odd** number of pairs have it, which happens exactly when an odd number of `a`s have the bit
**and** an odd number of `b`s have it. That is the same bit of `(XOR of arr1) AND (XOR of arr2)`.

So: XOR each array, then AND the two results. (AND "distributes" over XOR, like multiplication over addition.)

## Approaches

### 1. AND spreads over XOR like multiplication over addition, so the XOR of all pairwise ANDs is (XOR of arr1) AND (XOR of arr2)

**Complexity.** O(m + n).

<!-- code: xor_then_and -->

## The general form

*Sums (or XORs) over all pairs: look for a rule that splits the pair into two separate parts.*

- 1835 Find XOR Sum of All Pairs Bitwise AND.
- 2425 Bitwise XOR of All Pairings.

## Edge cases

- One number in each array.

## Related problems

- 2425.
