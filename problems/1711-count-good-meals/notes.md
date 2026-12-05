## The task

Count pairs of dishes whose deliciousness adds up to a **power of two** (1, 2, 4, 8, …). Answer modulo
10⁹ + 7.

## Background

**There are only 22 possible sums.** Each dish is at most 2²⁰, so a pair adds up to at most 2²¹. For each dish,
try every power of two `p` and count earlier dishes equal to `p − d`: a two-sum lookup, 22 times.

**Count each pair once** by only looking at dishes seen **before** the current one.

## Approaches

### 1. For each dish, look up how many earlier dishes complete it to each power of two (up to 2^21)

**Complexity.** O(22 · n) time, O(n) space.

<!-- code: powers_of_two -->

## The general form

*Pairs whose sum is in a small set of targets: two-sum against each target.*

- 1711 Count Good Meals.
- 1 Two Sum.
- 1679 Max Number of K-Sum Pairs.

## Edge cases

- Zeros (0 + 0 is not a power of two, but 0 + 4 is).
- Many equal dishes.

## Related problems

- 1, 1679.
