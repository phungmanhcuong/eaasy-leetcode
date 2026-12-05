## The task

A linked list holds the digits of a number, most significant first. Return the list for twice that number.

## Background

**The carry is easy to predict.** Doubling a digit gives at most 18, so the carry into a digit is 1 exactly when the **next**
digit is 5 or more. So one pass from the front works:

- New digit = `(2 · digit) % 10`, plus 1 if the next digit is at least 5.
- If the first digit is at least 5, the result gets an extra leading 1 (add a 0 node in front first; the loop turns it into
  1).

## Approaches

### 1. A digit gets a carry from the next digit exactly when the next digit is 5 or more; so walk once from the front, doubling each digit and adding 1 if the next digit is at least 5; add a new 1 in front if the first digit is at least 5

**Complexity.** O(n).

<!-- code: look_ahead_carry -->

## The general form

*Arithmetic on a list stored most-significant first: predict the carry from the next digit (or reverse the list).*

- 2816 Double a Number Represented as a Linked List.
- 445 Add Two Numbers II.

## Edge cases

- All 9s (one more digit).
- Zero.

## Related problems

- 445.
