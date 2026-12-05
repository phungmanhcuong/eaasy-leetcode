## The task

Paint `n` houses in a row (`n` is even) with 3 colours; `cost[i][c]` is the price of painting house `i` with colour `c`. Neighbours must differ, and
two houses at the same distance from the two ends must differ too. Return the least cost.

## Background

**Paint in pairs.** House `i` and house `n − 1 − i` form a pair. Go from the outermost pair inwards. The state is the two colours of the last
pair: 6 valid states.

**Rules for the next pair `(a, b)`:** `a ≠ b` (the pair rule), `a` differs from the left house of the previous pair, and `b` from the right house
(the neighbour rule). The middle two houses are neighbours too, but they are also a pair, so `a ≠ b` already covers them.

## Approaches

### 1. Pair house i with house n - 1 - i and paint the pairs from the outside in; the state is the two colours of the last pair (9 states); a new pair needs two different colours, each different from its neighbour in the last pair

**Complexity.** O(n · 81).

<!-- code: outside_in_pairs -->

## The general form

*Rules that link position `i` with position `n − 1 − i`: walk the pairs together, with both colours in the state.*

- 3429 Paint House IV.
- 256 Paint House (paid; not in this repo).

## Edge cases

- Two houses.

## Related problems

- 1473 Paint House III.
