## The task

Alice may have held keys too long **any number of times**. Count the possible original words that have at least `k` letters, modulo
10⁹ + 7.

## Background

**All originals.** A run of `L` equal letters could have been 1 to `L` long, independently of the others. So there are
(product of the run lengths) originals in total.

**Remove the ones that are too short.** If there are at least `k` runs, every original already has `k` letters. Otherwise count the originals
with fewer than `k` letters: each run has 1 letter plus 0 to `L − 1` extra, and the extras must stay within `k − 1 − runs`. A DP over runs
counts this; a sliding sum makes each step O(1).

## Approaches

### 1. Each run of L equal letters could have been 1 to L long, so there are (product of run lengths) originals in total; subtract the ones shorter than k, counted with a DP over runs and prefix sums (only needed when there are fewer than k runs)

**Complexity.** O(n + k²).

<!-- code: subtract_short -->

## The general form

*"At least k" counts: count everything, subtract "fewer than k" with a bounded knapsack.*

- 3333 Find the Original Typed String II.
- 3330 Find the Original Typed String I.

## Edge cases

- `k` larger than the word (count only what can reach `k`).

## Related problems

- 3330.
