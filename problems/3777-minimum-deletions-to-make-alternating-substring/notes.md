## The task

The string has only `A` and `B`. Queries either flip one letter, or ask: how many letters must be deleted from `s[l..r]` so that no two neighbours are
equal?

## Background

**One deletion per equal pair.** In a run of `m` equal letters, `m − 1` must go, which is the number of equal neighbour pairs in the run. So the answer
is the number of equal neighbour pairs inside the range.

**Keep the pairs in a Fenwick tree.** Mark each pair `(i, i + 1)` with equal letters. Flipping letter `j` can only change the two pairs that touch it.
A range answer is a prefix-sum difference.

## Approaches

### 1. To make a range alternate you must delete one letter from every pair of equal neighbours inside it; keep a Fenwick tree that marks each equal neighbour pair, update the two pairs around a flipped letter, and sum the marks in a range

**Complexity.** O((n + q) log n).

<!-- code: equal_neighbour_pairs -->

## The general form

*Range counts with point updates: a Fenwick tree over "something holds between i and i + 1".*

- 3777 Minimum Deletions to Make Alternating Substring.
- 1758 Minimum Changes To Make Alternating Binary String.

## Edge cases

- A range of one letter (0).

## Related problems

- 1758.
