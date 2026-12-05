## The task

Twice, independently, you pick a digit `x` and a digit `y` and replace **every** `x` in `num` by `y`. The
results must not have a leading zero and must not be 0. Return the largest possible difference between the
two results.

## Background

**Make one result as big as possible and the other as small as possible.**

**Biggest:** the first digit (from the left) that is not 9 matters most. Turn it, and every copy of it,
into 9.

**Smallest:** the first digit matters most, but it cannot become 0.

- If it is not 1, turn it (and its copies) into 1.
- If it is already 1, it cannot get smaller; and changing other 1s would also change the first digit. So look
  for the first later digit that is neither 0 nor 1, and turn it (and its copies) into 0.

**Watch the "every copy" rule.** In `9288`, turning the first non-9 digit `2` into 9 gives `9988`... but the
largest first choice is the first non-9 digit from the left, and here that is `2`. Each rule above already
considers the copies.

## Approaches

### 1. Largest: turn the first digit that is not 9 into 9 everywhere. Smallest: if the first digit is not 1 turn it into 1; otherwise turn the first later digit that is not 0 or 1 into 0

**Complexity.** O(number of digits).

<!-- code: best_and_worst_digit -->

## The general form

*Change digits to make a number largest or smallest: the leftmost changeable digit matters most.*

- 1432 Max Difference You Can Get From Changing an Integer.
- 1323 Maximum 69 Number.
- 2566 Maximum Difference by Remapping a Digit.

## Edge cases

- A single digit.
- All nines.
- A leading 1 followed only by 0s and 1s (the smallest stays the number itself).

## Related problems

- 1323, 2566.
