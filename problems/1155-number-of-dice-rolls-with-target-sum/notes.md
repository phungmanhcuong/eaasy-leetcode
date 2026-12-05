## The task

Count the ways to roll `n` dice with `k` faces (1..k) so that the faces sum to `target`, modulo 10⁹ + 7.
Dice are distinguishable.

## Background

**Add one die at a time.** Let `ways[d][s]` be the number of ways for `d` dice to total `s`. The last die
shows some face `f`:

```text
ways[0][0] = 1
ways[d][s] = Σ_{f=1}^{k} ways[d−1][s − f]
```

Only the previous row is needed. O(n · k · target) = 30 · 30 · 1000.

**Sliding window sum.** `ways[d][s]` is the sum of `k` consecutive entries of the previous row; moving from
`s` to `s + 1` adds one entry and drops one. Maintaining the window gives O(n · target), which matters when
`k` is large.

**Order of the loops is what makes the dice distinguishable.** The outer loop is over dice (positions), so
`(1, 6)` and `(6, 1)` are counted separately: an ordered count. Putting the faces in the outer loop instead
would count multisets (the unordered "coin change" count, 518).

**Generating functions.** The answer is the coefficient of `x^target` in `(x + x² + … + x^k)^n`; the DP is
the repeated polynomial multiplication, and a closed form exists by inclusion-exclusion:
`Σ_j (−1)^j C(n, j) C(target − j·k − 1, n − 1)`.

**Relatives.** 518 / 377 (coin change: unordered / ordered counts), 494 (target sum), 1223 (dice roll
simulation with run limits), 1420, 2585.

## Approaches

### 1. DP over the number of dice: ways[s] = sum of the previous row over the k faces

**Complexity.** O(n · k · target) time, O(target) space.

**Choose it when** asked this question.

<!-- code: dp_over_dice -->

### 2. The same DP with a sliding window sum over the previous row

**Complexity.** O(n · target) time.

**Choose it when** the number of faces is large.

<!-- code: dp_with_window_sums -->

## The general form

*Count ordered selections with a bounded choice per position: DP over positions and running total.*

- 1155 Number of Dice Rolls With Target Sum.
- 377 Combination Sum IV (ordered), 518 Coin Change II (unordered).
- 494 Target Sum.
- 1223 Dice Roll Simulation.
- 629 K Inverse Pairs Array (the same window-sum optimisation).

## Edge cases

- `target < n` or `target > n · k` (0).
- `target = n` or `target = n · k` (exactly one way).
- One face (one way iff `target = n`).
- Large counts (the modulus).

## Related problems

- 377 Combination Sum IV, 518 Coin Change II, 1223, 629.
