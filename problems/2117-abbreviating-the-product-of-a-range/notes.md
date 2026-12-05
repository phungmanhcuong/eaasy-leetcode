## The task

Multiply all integers from `left` to `right` (up to 10⁴ numbers). Write the product in a short form: remove the
trailing zeros and write their count `C` as `eC`. If what remains has more than 10 digits, show only its first 5 and
last 5 digits, like `12345...67890e7`.

## Background

The product is far too big to compute exactly, so each part of the answer is found on its own.

**Trailing zeros.** Each trailing zero is one factor 2 paired with one factor 5. Count all the 2s and 5s in the range;
the number of zeros is the smaller count. Removing exactly that many 2s and 5s from the numbers removes the zeros.

**The last 5 digits.** Multiply what is left modulo 100,000. The last digits of a product only depend on the last digits
of the factors.

**The first 5 digits.** Add up `log10` of every number. The whole part of the sum tells how many digits the product
has; the fractional part `f` decides the leading digits: they are `10^(f + 4)`, rounded down. (Removing trailing zeros
does not change the leading digits.)

**Small products.** While the product without zeros still has at most 10 digits, keep it exactly and print all of it.

## Approaches

### 1. Trailing zeros = the number of 2-and-5 pairs, so remove that many 2s and 5s; keep the rest of the product exactly while it has at most 10 digits; beyond that, the last 5 digits come from the product mod 100000 and the first 5 from the sum of log10 values

**Complexity.** O(n log right).

<!-- code: log_and_mod -->

## The general form

*Digits of a huge product: trailing digits with modulo, leading digits with logarithms, zeros by counting 2s and 5s.*

- 2117 Abbreviating the Product of a Range.
- 172 Factorial Trailing Zeroes.

## Edge cases

- A product with exactly 10 digits left (printed in full).
- Last 5 digits starting with zeros (`%05d`).

## Related problems

- 172.
