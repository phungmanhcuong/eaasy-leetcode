## The task

A number is *self-dividing* if it is divisible by every one of its digits; a number containing the digit 0 is
not. Return all self-dividing numbers in `[left, right]`.

## Background

**Visiting the digits of a number.** The standard loop:

```text
rest = x
while rest > 0:
    digit = rest % 10        the last digit
    rest  = rest / 10        drop it
```

It yields the digits from least to most significant, which does not matter here. Keep the original `x` in a
separate variable: it is needed as the dividend for every test.

**Order of the two checks.** `digit == 0` must be tested **before** `x % digit`, otherwise a zero digit causes
a division by zero. Short-circuit evaluation (`||`, `or`, `all(...)` with `and`) guarantees this.

**The string route** (`str(x)`) reads more easily and costs an allocation per number; both are O(number of
digits).

**No shortcut is needed.** The range holds at most 10⁴ numbers of at most 5 digits. For huge ranges one would
count such numbers with a digit DP over (position, remainder modulo lcm(1…9) = 2520, set of digits used):
the technique of problems 233, 902 and 2376.

## Approaches

### 1. Peel the digits off with % 10 and test each one

**Complexity.** O((right − left) · d) for `d` digits.

**Choose it when** asked this question.

<!-- code: digit_arithmetic -->

### 2. The same test on the decimal string

**Complexity.** The same, with a string per number.

<!-- code: digit_string -->

## The general form

*A property of the decimal digits of each number in a range:*

- 728 Self Dividing Numbers (divisible by each digit).
- 1295 Find Numbers with Even Number of Digits, 2520 Count the Digits That Divide a Number.
- 202 Happy Number, 258 Add Digits (iterate a digit function).
- 9 Palindrome Number, 7 Reverse Integer (rebuild from digits).
- 233 Number of Digit One, 902, 2376 (ranges too large to enumerate: digit DP).

## Edge cases

- Numbers containing 0 (never self-dividing).
- One-digit numbers (always, except 0, which is outside the range).
- A range of a single number.

## Related problems

- 2520 Count the Digits That Divide a Number, 507 Perfect Number, 202 Happy Number.
