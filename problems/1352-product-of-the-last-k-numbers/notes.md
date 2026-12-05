## The task

Numbers arrive one by one. `getProduct(k)` returns the product of the **last `k`** numbers added.

## Background

**Prefix products, like prefix sums.** Keep `prefix[i]` = product of the first `i` numbers. The product of
the last `k` is `prefix[n] / prefix[n − k]`.

**Zeros break division.** You cannot divide by 0. The fix: when a 0 arrives, **start over** (the list
becomes `[1]`). If a query asks for more numbers than the list has since the last zero, the window includes
that zero, so the answer is 0.

**Big numbers.** The problem guarantees every answer fits in 32 bits, but prefix products can grow larger;
in Java use 64-bit values (the guarantee keeps them in range here).

**Related:** 303 (prefix sums), 238 (product except self), 1310 (prefix XOR).

## Approaches

### 1. Keep prefix products since the last zero; the product of the last k numbers is a division of two prefixes, or 0 if a zero is among them

**Complexity.** O(1) per call, O(n) space.

<!-- code: prefix_products -->

## The general form

*Range queries with an operation you can undo: prefix values (sums, XORs, products without zeros).*

- 1352 Product of the Last K Numbers.
- 303 Range Sum Query - Immutable.
- 1310 XOR Queries of a Subarray.

## Edge cases

- A zero inside the last k numbers (0).
- A zero as the newest number.
- No zeros at all.

## Related problems

- 303, 1310, 238.
