## The task

Count triplets of two kinds: one number `x` from one array and a pair `j < k` from the **other** array with
`x² = y_j · y_k`. Count both directions.

## Background

**For a fixed `x`, count pairs with product `x²`.** This is like "two sum", but with a product: walk the
other array, and for each `y`, the partner must be `x² / y` (only if `y` divides `x²` exactly). A count of
values seen so far tells how many earlier partners exist.

**Do it in both directions** and add the results. With arrays of up to 1000 numbers, that is about 2 · 10⁶
steps.

**Large numbers.** `x²` can be 10¹⁰: use 64-bit numbers in Java.

## Approaches

### 1. For each number x in one array, count pairs in the other array whose product is x * x using a count of values seen so far; do it both ways

**Complexity.** O(m · n) time, O(n) space.

<!-- code: square_vs_pairs -->

## The general form

*Count pairs with a given product (or sum): walk once, look up the needed partner in a count map.*

- 1577 Number of Ways Where Square of Number Is Equal to Product of Two Numbers.
- 1 Two Sum.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- Many equal numbers.
- Large values (overflow in 32 bits).

## Related problems

- 1, 1010.
