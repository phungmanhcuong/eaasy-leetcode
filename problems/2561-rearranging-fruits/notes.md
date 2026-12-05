## The task

Two baskets have the same number of fruits (each fruit is a cost). Swapping fruit `a` from one basket with fruit `b` from
the other costs `min(a, b)`. Make the two baskets equal (the same multiset of costs) as cheaply as possible, or return −1.

## Background

**What must move.** Each cost must appear an even number of times in total, otherwise −1. If basket 1 has `d` more copies
of a cost than basket 2, then `d / 2` of them must cross over. Collect all the copies that must cross, from both baskets:
half of them go one way, half the other way.

**Pair cheap with dear.** Each swap pays its cheaper fruit. Sort the list of extras; the cheapest half pays for all the
swaps.

**A trick: swap through the cheapest fruit.** Instead of swapping `a` and `b` directly, swap each of them with the cheapest
fruit overall (twice), costing `2 · smallest`. So each swap costs `min(cheaper fruit, 2 · smallest)`.

## Approaches

### 1. Every fruit must appear an even number of times in total; list the extra copies each basket must give away; pair the cheapest extras with the dearest ones, paying for each swap either the cheaper fruit or twice the cheapest fruit overall (swapping through it)

**Complexity.** O(n log n).

<!-- code: extras_and_helper -->

## The general form

*Swaps with a price: pair the cheapest with the dearest, and consider routing through the globally cheapest item.*

- 2561 Rearranging Fruits.
- 1247 Minimum Swaps to Make Strings Equal.

## Edge cases

- Already equal (0).
- An odd total for some cost (−1).

## Related problems

- 1247.
