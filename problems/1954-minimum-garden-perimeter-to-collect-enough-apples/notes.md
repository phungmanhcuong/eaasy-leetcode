## The task

An apple tree stands at every integer point `(i, j)` and has `|i| + |j|` apples. Buy a square plot centred at
`(0, 0)` with corners on integer points. Return the smallest perimeter that holds at least `neededApples` apples.

## Background

**Count the apples in the square from −k to k.** Adding up `|i| + |j|` over all points gives
`2k(k + 1)(2k + 1)` (sum the `|i|` parts over each column and the `|j|` parts over each row).

**It grows like `4k³`**, so `k` stays below about 10⁴ even for `neededApples = 10¹⁵`. Counting `k` up is fast (binary
search also works). The perimeter is `8k`.

## Approaches

### 1. A square from -k to k holds 2k(k + 1)(2k + 1) apples; find the smallest k that is enough (counting up, about 10^4 steps) and return the perimeter 8k

**Complexity.** O(∛neededApples).

<!-- code: grow_square -->

## The general form

*Find the smallest size meeting a total: get a formula for the total, then search the size.*

- 1954 Minimum Garden Perimeter to Collect Enough Apples.
- 441 Arranging Coins.

## Edge cases

- One apple needed (the smallest square, perimeter 8).

## Related problems

- 441.
