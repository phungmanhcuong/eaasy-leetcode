## The task

Standing at 0 on a number line, the i-th move (i = 1, 2, 3, …) goes exactly `i` steps, left or right. Return
the minimum number of moves needed to stand on `target`.

## Background

A search over 2ᵏ sign choices collapses into a parity argument.

**1. Symmetry.** Mirroring every move reaches `−target`: solve for `t = |target|`.

**2. All moves to the right give the triangular number** `S = 1 + 2 + … + k = k(k + 1)/2`. Clearly `S ≥ t` is
necessary.

**3. Flipping one move changes the sum by an even amount.** Turning move `i` from right to left changes the
position from `S` to `S − 2i`. So every reachable position after `k` moves has the **same parity as `S`**, and
conversely *every* value `S − 2j` with `0 ≤ j ≤ S` is reachable (any `j` between 0 and `S` is a sum of distinct
numbers from `1 … k`, which is the set of moves to flip).

**Conclusion.** `k` moves suffice exactly when

```text
S = k(k + 1)/2 ≥ t        and        S − t is even
```

and the answer is the smallest such `k`. Starting from the first `k` with `S ≥ t`, at most **two** more moves
are needed: adding an odd move flips the parity of the excess, an even move does not, and among any two
consecutive moves one is odd.

**Examples.** `t = 2`: `k = 2` gives `S = 3`, excess 1 (odd); `k = 3` gives 6, excess 4 → 3 moves
(`+1 −... ` i.e. `1 − 2 + 3`). `t = 5`: `S = 6` (odd excess), `10` (odd), `15` (excess 10) → 5 moves.

**Cost.** The loop runs about `√(2t)` times: 44 723 for `t = 10⁹`. The starting `k` can also be computed with
a square root, making it O(1); compute the root with integers (or correct a floating-point result) to avoid
rounding errors.

## Approaches

### 1. Add steps until the sum reaches the target and the excess is even

**Complexity.** O(√target) time, O(1) space.

**Choose it when** asked this question.

<!-- code: grow_until_parity_matches -->

### 2. Jump to the first k with k(k+1)/2 >= target by a square root, then fix the parity in at most two more steps

**Complexity.** O(1).

**Choose it when** a closed form is requested.

<!-- code: closed_form_start -->

## The general form

*Signs on a fixed set of numbers: the reachable sums share a parity with the total.*

- 754 Reach a Number (signs on 1 … k).
- 494 Target Sum (signs on given numbers: subset-sum DP on `(total + target) / 2`).
- 1049 Last Stone Weight II (minimise |sum with signs|).
- 441 Arranging Coins (the largest k with k(k + 1)/2 ≤ n).
- 2139, 991 (reach a number with other move sets: work backwards).

## Edge cases

- Negative targets (symmetry).
- Triangular targets (no flips needed).
- Targets needing one or two extra moves for parity (2, 5).
- The largest target (the sum exceeds 32 bits).

## Related problems

- 494 Target Sum, 441 Arranging Coins, 1049 Last Stone Weight II.
