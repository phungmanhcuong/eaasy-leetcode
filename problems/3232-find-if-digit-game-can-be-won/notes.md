## The task

Alice takes either all one-digit numbers or all two-digit numbers; Bob gets the rest. Alice wins if her sum is strictly bigger. Can she
win?

## Background

**She picks the bigger group.** That only fails when the two sums are equal.

## Approaches

### 1. Alice takes either all one-digit numbers or all two-digit numbers and Bob gets the rest; she wins unless those two sums are equal

**Complexity.** O(n).

<!-- code: compare_sums -->

## The general form

*Two choices: compute both, compare.*

- 3232 Find if Digit Game Can Be Won.
- 1903 Largest Odd Number in String.

## Edge cases

- Equal sums (false).

## Related problems

- 1903.
