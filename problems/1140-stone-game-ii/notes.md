## The task

Piles of stones stand in a row. Alice and Bob alternate, Alice first, with `M = 1` initially. On a turn the
player takes **all stones of the first `X` remaining piles** for some `1 ≤ X ≤ 2M`, and then
`M = max(M, X)`. Both play optimally; return the maximum number of stones Alice can get.

## Background

**The state of the game.** Piles are always taken from the front, so the position is described by the index
`i` of the first remaining pile and the current `M`. Whose turn it is does not need to be stored: the
situation is symmetric.

**Zero-sum trick: "my best = what is left − the opponent's best".** Let `best(i, M)` be the most stones the
player **to move** can collect from `piles[i:]`. After taking `X` piles the opponent is the player to move
at `(i + X, max(M, X))` and will collect `best(i + X, max(M, X))`; the current player ends up with
everything else in the suffix:

```text
best(i, M) = suffix[i] − min over X = 1 … 2M of  best(i + X, max(M, X))
best(i, M) = suffix[i]                              if i + 2M ≥ n   (take everything)
```

This formulation avoids alternating max / min levels and separate score differences.

**Size.** `i < n`, and `M` never usefully exceeds `n`: O(n²) states with O(n) choices each: O(n³) = 10⁶ for
`n = 100`.

**The stone-game family.** 877 (ends of a row: interval DP, or the parity argument), 1140 (prefix with a
growing limit), 1406 (take 1-3 from the front), 1510 (square numbers), 1563, 1690, 486 (predict the
winner). All use "value for the player to move" as the DP quantity.

## Approaches

### 1. DP over (start index, M): the player to move takes x piles and gets the suffix total minus the opponent's best from there

**Complexity.** O(n³) time, O(n²) space.

<!-- code: dp_suffix_and_m -->

## The general form

See the table in [problem 913](../0913-cat-and-mouse/README.md): game DP on an acyclic position graph.

- 1140 Stone Game II (state: index and M).
- 1406 Stone Game III (state: index).
- 877 Stone Game, 486 Predict the Winner (state: interval).
- 1510 Stone Game IV (state: stones left; win / lose).
- 1690 Stone Game VII.

## Edge cases

- One pile; two piles (Alice takes everything allowed).
- A very large pile late in the row (Alice may be unable to reach it).
- `2M` reaching the end (take the whole suffix).

## Related problems

- 1406 Stone Game III, 877 Stone Game, 486.
