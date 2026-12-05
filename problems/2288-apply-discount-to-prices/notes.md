## The task

A *price* is a word that is a `$` followed only by digits (at least one). Lower every price by `discount` percent and
write it with exactly two decimals. Leave other words unchanged.

## Background

**Check each word.** It must start with `$`, have at least one more character, and the rest must all be digits.

**Work in cents.** `price × (100 − discount)` is the new price in cents, exactly. Then print `cents / 100`, a dot, and
`cents % 100` with two digits. Floating-point numbers could round wrongly for big prices (up to 10 digits).

## Approaches

### 1. A word is a price if it is '$' followed by digits only; work in whole cents (price * (100 - discount)) so there is no rounding error, then print with two decimals

**Complexity.** O(n).

<!-- code: cents -->

## The general form

*Money: compute in whole cents; validate tokens before changing them.*

- 2288 Apply Discount to Prices.
- 2047 Number of Valid Words in a Sentence.

## Edge cases

- A lone `$`.
- `$` in the middle or at the end of a word.
- Very large prices.

## Related problems

- 2047.
