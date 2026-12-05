## The task

Split the numbers into three groups A, B and C (any may be empty). Make `XOR(A) + AND(B) + XOR(C)` as large as possible (an empty group gives 0).

## Background

**Try every B.** With at most 19 numbers, there are about half a million sets.

**Splitting the rest into A and C.** Let `T` be the XOR of the rest. Then `XOR(C) = T ^ XOR(A)`, and `x + (x ^ T) = T + 2 · (x with T's bits
cleared)`. So we want the largest XOR of some of the remaining numbers, looking only at the bits where `T` is 0.

**Largest XOR of a subset: a linear basis.** Insert each number (with `T`'s bits cleared) into an XOR basis, then build the largest value greedily
from the highest basis element down.

## Approaches

### 1. Try every set B for the AND part; the rest R (XOR T) splits into A and C with XOR(A) + XOR(C) = T + 2 * (XOR(A) with T's bits cleared), so find the largest XOR of R's numbers restricted to the bits where T is 0, using a linear basis

**Complexity.** O(2ⁿ · n · B) for `B` bits.

<!-- code: and_set_then_basis -->

## The general form

*Largest XOR of a subset: an XOR linear basis. Two XOR groups from one set: write their sum with the total XOR.*

- 3630 Partition Array for Maximum XOR and AND.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- Every group but one empty.

## Related problems

- 421.
