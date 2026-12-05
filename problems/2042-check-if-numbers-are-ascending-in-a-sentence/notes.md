## The task

A sentence has words and numbers. Are the numbers strictly increasing from left to right?

## Background

**Split into tokens, keep the numbers, compare neighbours.**

## Approaches

### 1. Split by spaces; for each token that is a number, check it is bigger than the previous number

**Complexity.** O(n).

<!-- code: check_numbers -->

## The general form

*Extract tokens of one kind and check a rule on them.*

- 2042 Check if Numbers Are Ascending in a Sentence.
- 1805 Number of Different Integers in a String.

## Edge cases

- Equal numbers (not strictly increasing).

## Related problems

- 1805.
