## The task

Pick two subsequences (they may overlap or be empty) and XOR their XOR values. Return the largest possible result.

## Background

**It is just "largest XOR of a subset".** Numbers used in both subsequences cancel out, so the result is the XOR of some set of numbers. Any set can
be reached (put it all in one subsequence and leave the other empty).

**Linear basis.** Insert every number into an XOR basis, then build the largest value greedily from the highest bit down.

## Approaches

### 1. The XOR of two subsequences' XORs is again the XOR of some numbers, and every such value is reachable; so the answer is the largest XOR of any subset, found with a linear basis

**Complexity.** O(n · B) for `B` bits.

<!-- code: max_span_xor -->

## The general form

*Largest XOR of any subset: a linear basis over the bits.*

- 3681 Maximum XOR of Subsequences.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- Equal numbers that cancel.

## Related problems

- 3630, 421.
