## The task

A non-negative integer is given as an array of its decimal digits, highest digit first, with no leading zeros.
Add one and return the digits of the result.

## Background

This is the carry loop of problem 2 with the second number equal to 1. Because the number added is so small, the
loop has a shortcut worth seeing:

**A carry only passes through nines.** Adding one changes the last digit; a carry moves left only while the
digits are 9. So: from the right, turn 9s into 0s; the first digit that is not 9 is incremented and the work is
finished. If every digit was 9 (`999 + 1`), the result needs one more digit: `1` followed by zeros.

```text
1 9 9 -> 1 9 0 -> 1 0 0 -> 2 0 0      stop at the first non-nine
9 9 9 -> 0 0 0 -> new array 1 0 0 0
```

**Amortised cost of counting.** How far does the carry run on average? Half of all numbers end in a digit that
absorbs it at once in binary (one in ten is a 9 in decimal); the expected number of digits touched is a constant
(10/9 in base 10, 2 in base 2). That is why incrementing a counter is O(1) *amortised* even though a single
increment can touch every digit: the standard first example of amortised analysis.

Why not convert to an integer, add, convert back? The array may hold 100 digits; that does not fit in 64 bits.

## Approaches

### 1. From the right: stop at the first digit below 9

**Complexity.** O(n) worst case, O(1) on average. The input array is reused; a new array is allocated only when
all digits are 9.

**Choose it when** asked this question.

<!-- code: carry_from_right -->

### 2. General add-a-number with a carry

Let the number to add travel as the carry: at each digit, `carry += digit`, write `carry % 10`, keep
`carry / 10`. Continue while digits or carry remain.

**Complexity.** O(n + number of digits of k) time, O(n) space.

**Choose it when** the added number is arbitrary (989 Add to Array-Form of Integer) or you want one routine for
the family.

<!-- code: general_add -->

## The general form

*Add to a number stored digit by digit:* see problem 2 for the full family. Members where the storage shapes the
solution:

- 369 Plus One Linked List: highest digit first in a singly linked list; find the last non-nine in one pass, or
  reverse.
- 67 Add Binary, 415 Add Strings, 989 Add to Array-Form of Integer.
- 2816 Double a Number Represented as a Linked List: a digit's carry depends only on the next digit.

## Edge cases

- The last digit is 9; several trailing 9s.
- All digits are 9 (the result is longer).
- The number 0.

## Related problems

- 2 Add Two Numbers, 67 Add Binary, 369 Plus One Linked List, 989 Add to Array-Form of Integer.
