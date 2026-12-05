## The task

Count index groups `p < q < r < s` with at least one index between each pair of neighbours, where `nums[p] · nums[r] = nums[q] · nums[s]`.

## Background

**Turn the product rule into fractions.** `nums[p] · nums[r] = nums[q] · nums[s]` is the same as `nums[p] / nums[q] = nums[s] / nums[r]`. Store
fractions in lowest terms so equal fractions get the same key.

**Walk `r` from left to right.** When `r` moves one step, exactly one new `q` (`q = r − 2`) becomes usable. Add all its pairs `(p, q)` to a count
map. Then every `s` with `s ≥ r + 2` looks up its fraction in the map.

## Approaches

### 1. Rewrite the rule as nums[p] / nums[q] = nums[s] / nums[r]; walk r from left to right, add every (p, q) pair that is now far enough to the left into a map keyed by the reduced fraction, then count each s to the right with the same fraction

**Complexity.** O(n² log V).

<!-- code: ratio_counts -->

## The general form

*Count groups of four with a product rule: split it into two pairs, count one side in a map, look up the other.*

- 3404 Count Special Subsequences.
- 1726 Tuple with Same Product.

## Edge cases

- All values equal.

## Related problems

- 1726.
