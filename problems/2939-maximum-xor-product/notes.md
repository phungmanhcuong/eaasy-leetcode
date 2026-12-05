## The task

Choose `x` with `0 ≤ x < 2ⁿ` to make `(a XOR x) · (b XOR x)` as large as possible. Return it modulo 10⁹ + 7.

## Background

**High bits are fixed.** `x` only has bits below `n`, so `a` and `b` keep their bits from `n` upwards.

**Each lower bit, from the top:**

- If `a` and `b` have the **same** bit, `x` can make it 1 in both. Do it.
- If they **differ**, exactly one of them ends up with a 1, whatever `x` is. Their sum is fixed, and a product with a fixed sum is
  biggest when the two numbers are as close as possible. So give the 1 to the one that is smaller so far.

## Approaches

### 1. Bits from n upwards cannot change; for each lower bit from the top: if a and b agree, set it to 1 in both; if they differ, one of them gets a 1, so give it to the one that is smaller so far (a fixed sum is best split evenly)

**Complexity.** O(n).

<!-- code: balance_bits -->

## The general form

*Largest product with a fixed sum: make the two numbers as equal as possible.*

- 2939 Maximum Xor Product.
- 1318 Minimum Flips to Make a OR b Equal to c.

## Edge cases

- `n = 0` (`x` must be 0).

## Related problems

- 1318.
