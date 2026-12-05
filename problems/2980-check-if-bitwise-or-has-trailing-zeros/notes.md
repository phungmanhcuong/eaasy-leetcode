## The task

Can you choose two or more numbers whose OR ends in a 0 bit (is even)?

## Background

**The last bit of an OR is 0 only if every chosen number ends in 0**, that is, every chosen number is even. So you need at least two
even numbers.

## Approaches

### 1. An OR has a trailing zero exactly when all chosen numbers are even; choosing two even numbers is enough, so check whether there are at least two

**Complexity.** O(n).

<!-- code: two_evens -->

## The general form

*Bit tests on OR/AND: look at one bit position at a time.*

- 2980 Check if Bitwise OR Has Trailing Zeros.
- 2917 Find the K-or of an Array.

## Edge cases

- Exactly one even number (false).

## Related problems

- 2917.
