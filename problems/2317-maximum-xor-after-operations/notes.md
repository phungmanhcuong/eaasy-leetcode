## The task

One operation picks a number `nums[i]` and any `x`, and sets `nums[i] = nums[i] AND (nums[i] XOR x)`. Return the largest
possible XOR of all numbers after any operations.

## Background

**What the operation can do.** `nums[i] AND (anything)` can only turn bits **off**, and by choosing `x` you can turn off
any set of bits you like.

**What the XOR can reach.** A bit is set in the XOR when an odd number of numbers have it. If a bit appears in at least
one number, turn it off everywhere except in one number: then it is set in the XOR. Bits that appear nowhere can never
be set. So the best XOR is the OR of all numbers.

## Approaches

### 1. The operation can only turn bits off, and it can turn off any bit in any number; so every bit that appears somewhere can be kept in exactly one number: the answer is the OR of all numbers

**Complexity.** O(n).

<!-- code: or_of_all -->

## The general form

*Bit puzzles: work out what an operation can do to each bit on its own.*

- 2317 Maximum XOR After Operations.
- 2275 Largest Combination With Bitwise AND Greater Than Zero.

## Edge cases

- All zeros.

## Related problems

- 2275.
