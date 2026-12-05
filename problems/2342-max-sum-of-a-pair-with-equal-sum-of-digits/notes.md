## The task

Find two numbers (at different positions) with the same digit sum and the largest total. Return the total, or −1.

## Background

**Group by digit sum.** In each group the best pair is the two largest numbers. Walking once, keep the largest number
seen per digit sum; each new number pairs with it.

## Approaches

### 1. Group by digit sum; walk the numbers keeping the largest number seen so far for each digit sum; each number pairs with that best one

**Complexity.** O(n log max).

<!-- code: best_per_digit_sum -->

## The general form

*Best pair within a group: remember the best earlier item of each group.*

- 2342 Max Sum of a Pair With Equal Sum of Digits.
- 1. Two Sum.

## Edge cases

- No two numbers share a digit sum (−1).

## Related problems

- 1.
