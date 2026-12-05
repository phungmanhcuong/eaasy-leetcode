## The task

Rotate every digit of a number by 180°: `0, 1, 8` stay the same; `2 ↔ 5` and `6 ↔ 9` swap; `3, 4, 7` become
invalid. A number is *good* if the rotation is a valid number **different** from the original. Count the good
numbers in `[1, n]`.

## Background

**Classify the digits.**

| Digits | Meaning |
|---|---|
| 0, 1, 8 | valid, unchanged |
| 2, 5, 6, 9 | valid, changed |
| 3, 4, 7 | invalid |

A number is good iff it contains **no** invalid digit and **at least one** changing digit. (No reversal of the
digit order is involved: each digit is rotated in place.)

**Direct check.** Test every number's digits: O(n · digits); with n ≤ 10⁴ nothing more is needed.

**DP on the number's prefix.** A number `x` is its prefix `x / 10` followed by the digit `x % 10`. With three
states per number (invalid, same, different):

```text
state(x) = invalid                         if either part is invalid
           different                       if either part is different
           same                            otherwise
```

Each number costs O(1): the "build the answer for x from x with one digit removed" idea of problem 338
(counting bits: `bits[x] = bits[x >> 1] + (x & 1)`).

**For huge n: digit DP.** Count the valid numbers ≤ n position by position, with the states *(position, is the
prefix still equal to n's prefix, has a changing digit been used)*: O(digits · 10). In closed form for a full
range of `d` digits: `7^d` numbers avoid 3, 4, 7 and `3^d` of them use only 0, 1, 8, so `7^d − 3^d` are good.

## Approaches

### 1. Test the digits of every number: none of 3, 4, 7 and at least one of 2, 5, 6, 9

**Complexity.** O(n log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: check_each_number -->

### 2. The state of x follows from the state of x / 10 and the last digit

**Complexity.** O(n) time, O(n) space.

**Choose it when** showing the prefix DP.

<!-- code: dp_from_shorter_number -->

## The general form

*Count numbers in a range by a property of their digits:*

- 788 Rotated Digits (digit classes).
- 728 Self Dividing Numbers, 1012 Numbers With Repeated Digits.
- 338 Counting Bits (the same prefix recurrence in base 2).
- 246 / 247 / 248 Strobogrammatic Number (rotation **with** reversal).
- 902 Numbers At Most N Given Digit Set, 233 Number of Digit One (digit DP for large n).

## Edge cases

- Numbers made only of 0, 1, 8 (valid but unchanged: not good).
- Any 3, 4 or 7 (invalid regardless of the other digits).
- `n = 1` (0 good numbers).

## Related problems

- 246 Strobogrammatic Number, 338 Counting Bits, 902, 728.
