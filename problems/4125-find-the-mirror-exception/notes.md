## The task

Find the number whose digit-reversal (leading zeros dropped) is not in the array. At most one value is like that; return it or −1.

## Background

**Look up each reversal in a set.** Reversing 10 gives 1, so drop leading zeros.

## Approaches

### 1. Put all numbers in a set; return the first number whose digit-reversal is not in the set

**Complexity.** O(n).

<!-- code: reverse_and_look_up -->

## The general form

*"Is the partner present?": a set lookup.*

- 4125 Find the Mirror Exception.
- 2442 Count Number of Distinct Integers After Reverse Operations.

## Edge cases

- Palindromes (their reversal is themselves).

## Related problems

- 2442.
