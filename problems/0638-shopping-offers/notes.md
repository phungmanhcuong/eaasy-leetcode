## The task

There are `n` items with unit prices, and special offers: each offer is a bundle of given quantities of the
items for a fixed price, usable any number of times. Buy **exactly** the quantities in `needs` (never more) for
the lowest total price.

## Background

**An unbounded knapsack with a multi-dimensional capacity.** The "capacity" is the vector of remaining needs,
each offer is an item that consumes part of every coordinate, and single purchases fill whatever is left. With
at most 6 items and needs up to 10 each, the state space is at most 11⁶ ≈ 1.8 million vectors, and far fewer
are reachable in practice.

**Recursion on the remaining needs.**

```text
best(needs) = min(  Σ needs[i]·price[i]                       buy everything singly
                    offer price + best(needs − offer)         for every offer that fits  )
```

- **An offer fits** only if it does not exceed the needs in any item ("you are not allowed to buy more than you
  want, even if that would be cheaper").
- **The baseline** (no offers) is always available, so the recursion needs no separate base case: for the zero
  vector the baseline is 0, and no offer with a positive quantity fits.
- Offers that are more expensive than their contents bought singly are never chosen by the `min`; they can be
  filtered out beforehand as an optimisation.

**Memoise on the state.** The same remaining vector is reached through different orders of applying offers.
The key must be hashable and compared by value: a tuple in Python, a `List<Integer>` (not an array) in Java;
or encode the vector as one integer in base 11.

**Avoiding permutations.** A search that also passes "the index of the first offer still allowed" (as in
combination-sum, problem 39) explores each multiset of offers once; with a memo on the needs it is not
required.

## Approaches

### 1. Depth-first search with a memo on the remaining needs: buy singly, or apply any offer that fits

**Complexity.** (number of reachable need vectors) × (number of offers) × n.

<!-- code: memo_over_needs -->

## The general form

*Minimum cost to reach a multi-dimensional target with reusable bundles: memoised search over the remaining
vector.*

- 638 Shopping Offers.
- 322 Coin Change (one dimension).
- 474 Ones and Zeroes (two dimensions, each bundle once).
- 691 Stickers to Spell Word (state = set of letters still needed, as a bitmask).
- 1125 Smallest Sufficient Team (bundles = people, target = set of skills).

## Edge cases

- No offer is worth using.
- An offer that fits several times.
- An offer larger than the needs in some item (unusable).
- Needs of zero.

## Related problems

- 322 Coin Change, 691 Stickers to Spell Word, 474 Ones and Zeroes, 39 Combination Sum.
