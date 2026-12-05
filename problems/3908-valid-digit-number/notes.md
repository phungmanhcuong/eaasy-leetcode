## The task

Is digit `x` somewhere in `n`, but not as its first digit?

## Background

**Look at the digits as text.** Check that `x` appears and that the first character is something else.

## Approaches

### 1. Write n as a string; it is valid when it contains the digit x and its first character is not x

**Complexity.** O(number of digits).

<!-- code: check_digits -->

## The general form

*Digit questions on one number: turn it into a string.*

- 3908 Valid Digit Number.
- 2520 Count the Digits That Divide a Number.

## Edge cases

- `n = 0` with `x = 0` (starts with 0: false).

## Related problems

- 3895.
