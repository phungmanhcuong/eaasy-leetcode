## The task

A *k-mirror* number reads the same forwards and backwards both in base 10 and in base `k`. Return the sum of the `n`
smallest k-mirror numbers (`n ≤ 30`).

## Background

**Generate only base-10 palindromes.** Checking every number would be far too slow: the answers can be in the
billions. A palindrome is decided by its first half, so build palindromes from their halves: all 1-digit ones, then all
2-digit ones, and so on. Within one length, increasing halves give increasing palindromes, so they come out in order.

**Then test base `k`:** write the number in base `k` and check it reads the same backwards.

## Approaches

### 1. Build base-10 palindromes in increasing order from their first half (shorter lengths first); keep those that also read the same in base k, until n are found

**Complexity.** Proportional to the number of palindromes tried times their length.

<!-- code: build_palindromes -->

## The general form

*Rare numbers with a digit pattern: generate the pattern directly instead of testing every number.*

- 2081 Sum of k-Mirror Numbers.
- 906 Super Palindromes.

## Edge cases

- Sums above 32 bits.

## Related problems

- 906.
