## The task

There are `2n` balls of `k` colours (`balls[i]` of colour `i`). They are shuffled at random; the first `n` go
into box 1 and the rest into box 2. What is the probability that both boxes contain the same **number of
different colours**?

## Background

**Probability = good outcomes ÷ all outcomes**, when every outcome is equally likely. Treat the balls as
all different (even same-coloured ones); then every way to choose which `n` balls go into box 1 is equally
likely.

**Count colour by colour.** For each colour decide how many of its balls go to box 1: `put` of them. There
are `C(balls[i], put)` ways to pick which ones. Multiply these over all colours. Keep only choices that put
exactly `n` balls in box 1, and record how many colours ended up in each box.

**Size.** At most 8 colours with at most 6 balls each: at most 7⁸ ≈ 5.8 million choices, fewer after
cutting off choices that overfill box 1.

## Approaches

### 1. Decide for each colour how many balls go to box 1; count the ways with binomial coefficients; probability = good ways / all ways

**Complexity.** O(product of (balls[i] + 1)).

<!-- code: colour_by_colour -->

## The general form

*Probability with equally likely outcomes: count good outcomes and all outcomes, grouping identical-looking
ones with binomial coefficients.*

- 1467 Probability of a Two Boxes Having The Same Number of Distinct Balls.
- 62 Unique Paths (counting with binomials).

## Edge cases

- One colour (both boxes always have 1 colour).
- Every colour with exactly 2 balls.

## Related problems

- 62.
