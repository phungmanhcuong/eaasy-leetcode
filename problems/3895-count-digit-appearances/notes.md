## The task

Count how many times `digit` appears in the decimal forms of all the numbers.

## Background

**Digit by digit.** Take each number's last digit with `% 10`, then drop it with `/ 10`. Numbers are at least 1, so there is no lone `0` to handle.

## Approaches

### 1. Peel off each number's digits with % 10 and count the ones equal to digit

**Complexity.** O(n · 7).

<!-- code: count_digits -->

## The general form

*Counting digits: peel them off with % 10 (or turn the number into a string).*

- 3895 Count Digit Appearances.
- 2520 Count the Digits That Divide a Number.

## Edge cases

- Digit 0 inside numbers like 100.

## Related problems

- 2520.
