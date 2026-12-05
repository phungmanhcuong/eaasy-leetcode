## The task

Count the non-empty subsequences in which no three numbers in a row have the same parity (all odd or all even). Return the count modulo 10⁹ + 7.

## Background

**What a subsequence needs to remember:** the parity of its last number and whether it ends with one or two numbers of that parity in a row.

**Adding a number `x` of parity `p`:**

- it can start a new subsequence, or follow any subsequence that ends with the other parity: that ends with one `p` in a row;
- it can follow a subsequence ending with exactly one `p`: that ends with two in a row;
- it cannot follow two `p`s in a row.

## Approaches

### 1. Count subsequences by the parity of their last number and whether it ends with one or two numbers of that parity in a row; a new number can start a subsequence, extend one ending with the other parity, or extend a run of one of its own parity

**Complexity.** O(n).

<!-- code: parity_runs -->

## The general form

*Count subsequences with a "no long runs" rule: count by (last kind, current run length).*

- 3686 Number of Stable Subsequences.
- 1987 Number of Unique Good Subsequences.

## Edge cases

- All numbers of one parity.

## Related problems

- 1987.
