## The task

To *encrypt* a number, replace every digit with its largest digit (523 becomes 555). Return the sum of the encrypted numbers.

## Background

**Largest digit, repeated.** For each number, find its largest digit and write it as many times as the number has digits.

## Approaches

### 1. Encrypting a number writes its largest digit in every place; build that number and add them up

**Complexity.** O(n · d).

<!-- code: repeat_max_digit -->

## The general form

*Digit rewriting: work on the digits, then rebuild the number.*

- 3079 Find the Sum of Encrypted Integers.
- 2535 Difference Between Element Sum and Digit Sum of an Array.

## Edge cases

- One-digit numbers (unchanged).

## Related problems

- 2535.
