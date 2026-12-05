## The task

Picking index `i` for the `t`-th time gains `value[i] − decay[i] · (t − 1)`. Make at most `m` picks in total. Return the largest total gain, modulo
10⁹ + 7.

## Background

**Take the best gains overall.** Each index offers a falling list of gains, and the order of picks does not matter. So the answer is the sum of the
`m` largest positive gains among all lists (fewer than `m` if there are not enough positive ones).

**Too many gains to list.** `m` can be 10⁹. Instead, binary-search a threshold `t`: the number of gains at least `t` at index `i` is
`(value[i] − t) / decay[i] + 1`, and their sum is an arithmetic series. Find the largest `t` with at least `m` gains `≥ t`. Take every gain bigger than
`t`, then fill the remaining picks with gains equal to `t`.

## Approaches

### 1. The best plan takes the m largest positive gains overall; binary-search the threshold gain so that about m gains are at least it, count and sum the gains of each index above it with arithmetic-series formulas, and fill the last few picks with the threshold value

**Complexity.** O(n log V), with `V = max(value)`.

<!-- code: threshold_search -->

## The general form

*"Sum of the m largest items" from many falling sequences: binary-search the cut-off value, then count and sum above it.*

- 3971 Maximum Total Value.
- 1648 Sell Diminishing-Valued Colored Balls.

## Edge cases

- Fewer than `m` positive gains (take them all).
- Many gains equal to the threshold.

## Related problems

- 1648.
