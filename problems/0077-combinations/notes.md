## The task

Return all ways to choose `k` numbers from 1 … n, in any order. `[1, 2]` and `[2, 1]` are the same choice.

## Background

**Combinations are increasing sequences.** A set has no order, so each set must be produced once. The standard
device (problem 39): write every combination in **increasing order** and let the search extend a partial
combination only with larger values. A `start` parameter enforces it. The count is the binomial coefficient
`C(n, k) = n! / (k!(n−k)!)`.

**Pruning by "enough left".** Suppose `need` values are still to be chosen. Picking a value `v` requires that
`need − 1` larger values exist: `v ≤ n − need + 1`. Looping beyond that bound explores branches that can never be
completed. For `n = 20, k = 20` the bound turns a search with over a million dead-end nodes into a single path.
A pruning rule of this form ("can the remaining positions still be filled?") exists in most fixed-size
enumeration problems.

**Stepping instead of recursing.** Combinations in dictionary order have a simple successor rule, the same shape
as next-permutation (31): find the rightmost position that can still be increased, increase it, and reset
everything after it to the smallest values allowed. Position `i` (0-based) can hold at most `n − k + 1 + i`.

## Approaches

### 1. Backtracking with a start value and an "enough left" bound

**Complexity.** `C(n, k)` results, each copied in O(k); with the bound no dead ends are entered. Extra space
O(k).

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. Step from one combination to the next

**Complexity.** The same total; no recursion, O(k) state.

**Choose it when** combinations are wanted one at a time (an iterator: 1286 Iterator for Combination) or the
recursion depth is a concern.

<!-- code: lexicographic_next -->

## The general form

*Choose a subset of a fixed size:* `start` index + count-based pruning.

- 78 Subsets: every size (no size test, record at every node).
- 39 / 40 / 216 Combination Sum family: a sum constraint added.
- 1286 Iterator for Combination: approach 2 as a class.
- 46 Permutations: when order matters, the `start` restriction is replaced by a `used` record.

The four basic enumerations to keep apart: **subsets** (2ⁿ), **combinations** (C(n, k)), **permutations** (n!),
**Cartesian products** (product of sizes, problem 17).

## Edge cases

- `k = n`: one combination.
- `k = 1`: n combinations.
- The count must equal `C(n, k)`.

## Related problems

- 78 Subsets, 39 Combination Sum, 216 Combination Sum III, 46 Permutations, 1286 Iterator for Combination.
