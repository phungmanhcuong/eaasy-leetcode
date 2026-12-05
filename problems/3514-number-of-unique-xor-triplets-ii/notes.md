## The task

Count the different values of `nums[i] XOR nums[j] XOR nums[k]` with `i ≤ j ≤ k`. Numbers are at most 1500.

## Background

**Few possible values.** Every XOR is below 2048, since no number has a bit above 2¹⁰.

**Two steps.** First collect all pair XORs (at most 2048 different ones). Then XOR each with every number. The order rule `i ≤ j ≤ k` does not
limit anything: XOR does not care about order, and any index may repeat.

## Approaches

### 1. Values are below 2048, so the set of pair XORs has at most 2048 values; build it from all pairs, then XOR each with every number to collect the triplet values

**Complexity.** O(n² + 2048 · n).

<!-- code: pairs_then_third -->

## The general form

*Combine three items when the results live in a small range: build the pair set first, then add the third.*

- 3514 Number of Unique XOR Triplets II.
- 1442 Count Triplets That Can Form Two Arrays of Equal XOR.

## Edge cases

- Repeated values.

## Related problems

- 3513, 1442.
