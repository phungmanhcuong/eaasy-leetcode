## The task

`n` performers are each sent to one of `x` stages. Every stage with at least one performer becomes a band, and each band gets a score from 1 to
`y`. Count the different outcomes (who goes where, and which scores), modulo 10⁹ + 7.

## Background

**Fix how many stages are used: `k`.**

- Choose those stages: `C(x, k)`.
- Send the performers so every chosen stage gets at least one: the number of *onto* ways. A small DP builds it: each new performer either
  joins one of the `k` stages already in use, or is the first on one of them.
- Score the `k` bands: `yᵏ`.

Add this up for `k` from 1 to `min(n, x)`.

## Approaches

### 1. Choose how many stages k end up with performers: pick the stages C(x, k), spread the n performers onto exactly those k stages (onto counts via DP), and give each band a score y^k; add over k

**Complexity.** O(n · x).

<!-- code: stages_used -->

## The general form

*Count assignments where only the used groups matter: fix the number of used groups, count onto maps (Stirling numbers × k!).*

- 3317 Find the Number of Possible Ways for an Event.
- 1735 Count Ways to Make Array With Product.

## Edge cases

- One stage (one band).

## Related problems

- 1735.
