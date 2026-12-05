## The task

From each shop, you can buy apples there, or travel to another shop with empty hands (road cost), buy there, and come back carrying apples (road cost
× tax). The way out and the way back may differ. Return the cheapest total for every shop.

## Background

**Two kinds of distance.** Going out uses plain costs; coming back uses cost × tax. Roads are two-way, so the cheapest way back from `j` to `i` costs
the same as the cheapest loaded way from `i` to `j`.

**From each shop.** Run Dijkstra twice from shop `i` (once per kind of cost). The answer for `i` is the smallest `out[j] + price[j] + back[j]`, and
`j = i` gives buying at home.

## Approaches

### 1. From each shop, run Dijkstra twice: once with plain road costs (going out empty) and once with cost * tax (coming back with apples; roads are two-way, so the way back costs the same as the way there); the answer is the smallest out + price + back over all shops

**Complexity.** O(n · (n + m) log n), with `n ≤ 1000` and `m ≤ 2000`.

<!-- code: two_dijkstras_per_shop -->

## The general form

*Round trips with different costs each way: two shortest-path runs per start, then combine.*

- 3928 Minimum Cost to Buy Apples II.
- 2473 Minimum Cost to Buy Apples (paid; not in this repo).

## Edge cases

- No roads (everyone buys at home).
- A cheaper shop that is only cheap to reach one way.

## Related problems

- 743.
