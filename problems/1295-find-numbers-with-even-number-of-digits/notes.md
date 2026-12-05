## The task

Count how many numbers in the array have an **even number of digits**.

## Background

**Counting digits.** Divide by 10 until the number becomes 0, counting the divisions; or convert the number
to text and take its length. (Another way: `floor(log10(x)) + 1`, but floating-point rounding makes it
riskier.)

**With small limits (≤ 10⁵)** one could also check ranges directly: 10–99, 1000–9999, 100000.

**Related digit problems:** 1281, 258, 9 (palindrome number), 7 (reverse integer).

## Approaches

### 1. Count the digits of each number (by division or as text) and count those with an even number of digits

**Complexity.** O(n · number of digits).

<!-- code: count_digits -->

## The general form

*Simple digit questions: divide by 10 in a loop, or use the text form.*

- 1295 Find Numbers with Even Number of Digits.
- 1281 Subtract the Product and Sum of Digits of an Integer.
- 9 Palindrome Number.

## Edge cases

- Powers of ten (10, 100, …) at the boundary between digit counts.

## Related problems

- 1281, 9.
