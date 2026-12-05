## The task

Given sorted distinct letters and a length `k`, build an iterator that returns all combinations of `k`
letters in alphabetical order: `next()` returns the next one, `hasNext()` says whether more remain.

## Background

**Option 1: list them all up front.** Generate every combination in order once (backtracking, or a library
function), then hand them out. Simple; memory grows with the number of combinations (at most C(15, 7) =
6,435 here).

**Option 2: compute the next combination from the current one.** Keep the chosen **positions**
`idx[0] < idx[1] < … < idx[k−1]`. To move to the next combination in alphabetical order:

1. find the **rightmost** position that can still move right (the last one can go up to `n − 1`, the one
   before up to `n − 2`, and so on);
2. move it one step right;
3. put every later position right behind it (`idx[j] = idx[j−1] + 1`).

If no position can move, that was the last combination. This uses only O(k) memory and is how
"next combination" works in general, like next permutation (31).

**Example** (`abcde`, k = 3): `abe` → the last position is at its limit, the middle one (b) can move →
`acd`.

**Related:** 77 (all combinations), 31 (next permutation), 1641, 284 (peeking iterator).

## Approaches

### 1. Keep the current combination as indices; to advance, bump the rightmost index that can still grow and reset the ones after it

**Complexity.** O(k) per call, O(k) memory.

**Choose it when** memory matters.

<!-- code: next_combination -->

### 2. Generate every combination in order at construction time and hand them out one by one

**Complexity.** O(C(n, k) · k) to build, O(1) per call.

**Choose it when** simplicity matters.

<!-- code: precomputed_list -->

## The general form

*Step through combinatorial objects in order without storing them all.*

- 1286 Iterator for Combination.
- 77 Combinations.
- 31 Next Permutation.
- 60 Permutation Sequence (jump straight to the k-th one).

## Edge cases

- `k` equal to the string length (one combination).
- `k = 1`.
- Calling `hasNext` after the last combination.

## Related problems

- 77, 31, 60.
