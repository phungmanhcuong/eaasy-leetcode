## The task

Like [4040](../4040-minimum-operations-to-form-subset-sum-i/), but doublings and halvings may come in any order. Return the fewest operations so that
some subset adds up to exactly `sum`, or −1.

## Background

**Halve first, then double.** A doubling followed by a halving gives back the same number, so a cheapest sequence never does that. Therefore all
halvings come first: `x` becomes `floor(x / 2^b) · 2^a` for `a + b` operations. Halving first can reach new values, for example `5 → 2 → 4`.

**Knapsack.** Each element is left out or used as one of these values at its cost; a DP over totals `0 .. sum` keeps the fewest operations.

## Approaches

### 1. Doubling and then halving just undoes the doubling, so a cheapest sequence does all halvings first: x becomes floor(x / 2^b) * 2^a for b + a operations; run a knapsack over the sum where each element is skipped or used as one of these values

**Complexity.** O(n · S · T), with `T` (about 120 at most) values per element.

<!-- code: halve_then_double_knapsack -->

## The general form

*Simplify operation sequences first (cancel pairs that undo each other), then list what each item can become.*

- 4041 Minimum Operations to Form Subset Sum II.
- 991 Broken Calculator.

## Edge cases

- Only powers of two reachable and an odd `sum` with too few elements (−1).

## Related problems

- 4040, 991.
