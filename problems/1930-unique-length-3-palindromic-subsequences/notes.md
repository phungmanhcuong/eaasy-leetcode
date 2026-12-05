## The task

Count the **different** palindromes of length 3 that appear as subsequences of `s`.

## Background

**A length-3 palindrome is `x ? x`.** For each outer letter `x`, the widest choice is its **first** and **last**
copy: any middle letter between them works. So count the different letters between the first and last `x`, and
add over all 26 letters.

## Approaches

### 1. A palindrome of length 3 is x?x: for each letter x, count the different letters between its first and last copy

**Complexity.** O(26 · n).

<!-- code: outer_letter -->

## The general form

*Count distinct short patterns: fix the outer letters, collect the middles.*

- 1930 Unique Length-3 Palindromic Subsequences.
- 1624 Largest Substring Between Two Equal Characters.

## Edge cases

- A letter appearing once (no palindrome).

## Related problems

- 1624.
