## The task

Add the digit-reversed copy of every number to the array (10 becomes 1). How many different numbers are there now?

## Background

**A set counts the different values.** Put in each number and its reversed copy.

## Approaches

### 1. Put every number and its digit-reversed copy into a set; count the set

**Complexity.** O(n log max).

<!-- code: set_with_reverses -->

## The general form

*Count different values: a set.*

- 2442 Count Number of Distinct Integers After Reverse Operations.
- 7 Reverse Integer.

## Edge cases

- Numbers ending in 0.
- Palindromes (their reverse is the same).

## Related problems

- 7.
