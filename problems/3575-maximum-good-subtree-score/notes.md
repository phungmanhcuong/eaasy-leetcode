## The task

For each node of a rooted tree, choose some nodes in its subtree so that no digit appears twice across all the chosen values (counting every
digit of every value). Its *score* is the largest possible sum of the chosen values. Return the sum of all nodes' scores, modulo 10⁹ + 7.

## Background

**Only the set of used digits matters.** There are 10 digits, so a set of digits is a number from 0 to 1023.

**Tree DP.** For each subtree, `best[mask]` is the largest sum of chosen values that use exactly the digits in `mask`.

- Children are independent, so combine them by splitting a mask into two parts that do not overlap (one from each side). Going over all splits of
  all masks takes about `3¹⁰` steps.
- The node itself can join if its value has no repeated digit and its digits are not used yet.

Each node's score is the best value in its table.

## Approaches

### 1. For each subtree, best[mask] is the largest sum of chosen values whose digits are exactly the set mask (no digit used twice); children combine by splitting the mask into two disjoint parts; the node itself may join if its digits are new; add each subtree's best

**Complexity.** O(n · 3¹⁰).

<!-- code: digit_mask_dp -->

## The general form

*Choices limited by a small shared resource (here 10 digits): DP over the set of resources used, merged across independent parts.*

- 3575 Maximum Good Subtree Score.
- 1125 Smallest Sufficient Team.

## Edge cases

- A value with a repeated digit (never chosen).

## Related problems

- 1125.
