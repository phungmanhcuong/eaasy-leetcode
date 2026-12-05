## The task

Count ordered pairs of positive whole numbers `(a, b)` with `a + b = n` where neither `a` nor `b` has a 0 digit (`n ≤ 10¹⁵`).

## Background

**Add digit by digit, like on paper.** Go from the lowest place up, keeping the carry. At each place, `a` and `b` each either still have a digit
(1–9, no zeros) or have already ended (they contribute 0 from then on). A number can only end after its first digit. The digits plus the carry must
give `n`'s digit there.

**Count paths.** The state is (carry, does `a` still have digits, does `b` still have digits). At the end the carry must be 0.

## Approaches

### 1. Build a and b digit by digit from the lowest place, with a carry; each number uses digits 1-9 until it ends (after which its digits are 0), and the digit sum plus carry must match n's digit; count the ways where both numbers have at least one digit and no carry is left

**Complexity.** O(digits · 81).

<!-- code: digits_with_carry -->

## The general form

*Count pairs with a digit rule that add up to n: digit DP from the lowest place with a carry.*

- 3704 Count No-Zero Pairs That Sum to N.
- 1317 Convert Integer to the Sum of Two No-Zero Integers.

## Edge cases

- Small `n` (`n = 2` has only `1 + 1`).

## Related problems

- 1317.
