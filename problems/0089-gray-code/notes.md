## The task

Return a sequence of all 2ⁿ integers with `n` bits that starts at 0, in which every two neighbours differ in
exactly one bit, and whose last and first elements also differ in exactly one bit. Any such sequence is accepted.

## Background

**Gray codes.** Ordinary counting flips many bits at once (`0111 → 1000` flips four). A Gray code orders the
same numbers so that each step flips **one** bit. It was introduced so that mechanical and optical position
encoders never read a wildly wrong value while several bits are changing; it is also used in Karnaugh maps, in
error correction, and to enumerate subsets by adding or removing one element at a time.

**Construction by reflection.** Suppose a Gray code for `n − 1` bits is known. Write it once, then write it again
**in reverse order** with a new top bit set:

```text
n = 2:   00 01 11 10
n = 3:   000 001 011 010 | 110 111 101 100
         (the 2-bit code)  (the same, mirrored, with the top bit 1)
```

Inside each half, neighbours differ in one bit by induction. At the seam the two words are mirror partners: they
differ only in the new bit. The last word is the first word (0) with the top bit set, so the cycle closes. This
is an **inductive construction**: build the object for `n` from the object for `n − 1`, as with subsets in
problem 78.

**The closed form.** The i-th word of this *reflected binary Gray code* is `i XOR (i >> 1)`. Intuition: bit `k`
of the result is 1 exactly when bits `k` and `k + 1` of `i` differ, and counting from `i` to `i + 1` changes
that "differs" relation at exactly one position (where the carry stops).

**A different problem type.** Many answers are valid, so the tests cannot compare with one expected list. The
case file uses a custom checker that verifies the rules: a permutation of 0 … 2ⁿ − 1, starting at 0, with
one-bit steps around the cycle.

## Approaches

### 1. Closed form: i XOR (i >> 1)

**Complexity.** O(2ⁿ) time, one operation per word.

**Choose it when** you know the formula; it also gives random access (the i-th word without the others).

<!-- code: formula -->

### 2. Reflect the sequence and set the next bit

**Complexity.** O(2ⁿ) time; the list doubles `n` times.

**Choose it when** asked this question without the formula in mind: it can be derived on the spot and proved by
induction.

<!-- code: reflect -->

## The general form

*Order all objects of a kind so that neighbours differ by one small change* (a "combinatorial Gray code"):

- 89 Gray Code: bit strings, one bit flip.
- 1238 Circular Permutation in Binary Representation: the same code, rotated to start elsewhere
  (`start XOR gray(i)`).
- 1611 Minimum One Bit Operations to Make Integers Zero: the inverse map (Gray word → index).
- Subsets with one element added or removed per step; permutations by adjacent swaps (Steinhaus-Johnson-Trotter).
- 753 Cracking the Safe: a de Bruijn sequence, the same spirit for overlapping windows.

## Edge cases

- n = 1: `[0, 1]`.
- The last element must differ from the first in one bit (the sequence is a cycle).
- Every value exactly once.

## Related problems

- 1238 Circular Permutation in Binary Representation, 1611, 78 Subsets, 717 1-bit and 2-bit Characters.
