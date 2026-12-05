## The task

One operation flips one bit of one number. Return the fewest operations so that the XOR of all numbers equals `k`.

## Background

**A flip changes exactly one bit of the total XOR.** So count the bits where (XOR of all numbers) and `k` differ: that is the bit
count of `XOR(all) XOR k`.

## Approaches

### 1. Each flip changes one bit of the total XOR; so the answer is the number of bits where the XOR of all numbers differs from k

**Complexity.** O(n).

<!-- code: differing_bits -->

## The general form

*"Make the XOR equal k": count the bits that differ.*

- 2997 Minimum Number of Operations to Make Array XOR Equal to K.
- 2220 Minimum Bit Flips to Convert Number.

## Edge cases

- Already equal (0).

## Related problems

- 2220.
