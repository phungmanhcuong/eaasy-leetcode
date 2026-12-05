## The task

All numbers are different. Count the tuples `(a, b, c, d)` of four different numbers with `a · b = c · d`.

## Background

**Count pairs by their product.** Two **different** pairs with the same product give a valid set of four
numbers (they cannot share a number, since all numbers differ). If `c` pairs share a product, there are
`c · (c − 1) / 2` ways to choose two of them.

**Each choice gives 8 tuples:** either pair can be `(a, b)`, and each pair can be written in 2 orders:
`2 · 2 · 2 = 8`.

## Approaches

### 1. Count how many pairs give each product; two different pairs with the same product make 8 ordered tuples

**Complexity.** O(n²) time and space.

<!-- code: product_counts -->

## The general form

*Count matching pairs of pairs: group the pairs by their combined value.*

- 1726 Tuple with Same Product.
- 454 4Sum II.

## Edge cases

- No two pairs with the same product (0).

## Related problems

- 454.
