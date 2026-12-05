## The task

For every non-empty subsequence with at most `k` numbers, add its smallest and its largest number. Return the total modulo 10⁹ + 7.

## Background

**Count how often each number is the max and the min.** Sort the numbers. Break ties by sorted position, so each subsequence has exactly one
max and one min.

- The number at position `i` is the max of every subsequence made of it plus up to `k − 1` numbers before it: `Σ C(i, j)` for `j < k`.
- It is the min when the others come after it: the same sum with `n − 1 − i`.

Add `value × (times as max + times as min)`. A single number counts as both, which is right (it adds itself twice).

## Approaches

### 1. Sort; the number at sorted position i is the maximum of every subsequence made of it plus up to k - 1 numbers before it, and the minimum when they come after it; add value times those counts

**Complexity.** O(n log n + n · k).

<!-- code: count_as_min_and_max -->

## The general form

*Sum of min / max over subsequences: sort, then count for each number how many subsequences it is the min or max of.*

- 3428 Maximum and Minimum Sums of at Most Size K Subsequences.
- 891 Sum of Subsequence Widths.

## Edge cases

- Equal numbers.
- `k = 1`.

## Related problems

- 891, 3430.
