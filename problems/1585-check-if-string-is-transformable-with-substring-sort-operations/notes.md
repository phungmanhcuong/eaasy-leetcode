## The task

You may pick any substring of the digit string `s` and sort it in increasing order, as often as you like. Can
you turn `s` into `t`?

## Background

**Sorting a piece can be done one neighbour swap at a time** (like bubble sort), and each swap moves a
smaller digit left past a larger one. So the only move that matters is: **a digit may jump left over larger
digits, never over smaller (or equal) ones.**

**Match the digits in order.** Build `t` from the left. For `t`'s next digit `d`, use the leftmost unused
copy of `d` in `s` (using a later copy would never help). It has to move left past everything still unused
in front of it. That is only possible if none of those is **smaller** than `d`.

**Fast check with queues.** Keep, for each digit 0–9, a queue of its unused positions in `s`. "Is there a
smaller unused digit in front?" means: does any queue for `0 … d − 1` have a front position before `d`'s
front position? At most 10 checks per digit.

**Related:** 1505 (moving digits with neighbour swaps), 1850.

## Approaches

### 1. Match t's digits to s's digits left to right (first unused copy each time); a digit can move left only past larger digits, so no smaller unused digit may be in front of it

**Complexity.** O(10 · n) time, O(n) space.

<!-- code: digit_queues -->

## The general form

*Sorting operations = neighbour swaps of out-of-order pairs: an item can only pass items it is smaller than.*

- 1585 Check If String Is Transformable With Substring Sort Operations.
- 1505 Minimum Possible Integer After at Most K Adjacent Swaps On Digits.

## Edge cases

- Different digits in `s` and `t` (false).
- Already equal (true).

## Related problems

- 1505.
