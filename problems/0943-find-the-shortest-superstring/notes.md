## The task

Given up to 12 distinct strings, none a substring of another, return a shortest string that contains each of
them as a substring. Any shortest answer is accepted.

## Background

**From strings to an ordering problem.** Because no word contains another, a superstring is determined by the
**order** in which the words start, and consecutive words are merged with their maximal overlap. For an
order `w₁, w₂, …, wₙ`:

```text
length = Σ len(wᵢ) − Σ overlap(wᵢ, wᵢ₊₁)
```

Minimising the length = **maximising the total overlap** along a path that visits every word once: the
travelling-salesman problem (Hamiltonian path of maximum weight) on the complete directed graph with weights
`overlap[i][j]` = longest suffix of `wᵢ` that is a prefix of `wⱼ`.

**Held-Karp bitmask DP.** `n!` orders are too many (12! ≈ 4.8 · 10⁸); the DP needs only *which* words are
used and *which is last*:

```text
best[mask][last] = max over p in mask \ {last} of  best[mask \ {last}][p] + overlap[p][last]
```

`2ⁿ · n` states with `n` transitions: `4096 · 144 ≈ 6 · 10⁵` steps for `n = 12`.

**Reconstruction.** Store the predecessor chosen for each state; from the best `last` at the full mask walk
back, reverse, and glue the words together skipping each overlap.

**Greedy is not optimal.** Repeatedly merging the pair with the largest overlap is a well-known
approximation, but it can miss the optimum (the general problem is NP-hard); the small `n` is what permits an
exact algorithm.

**The DP shape `(visited set, current position)`** solves every "visit all of a few items in the best order"
problem: 847 (shortest path visiting all nodes), 1125 (smallest sufficient team, a set-cover variant), 1723,
1879, 2305.

## Approaches

### 1. Maximise the total overlap of an ordering: DP over (set of words used, last word), then rebuild the string from parent pointers

**Complexity.** O(n² · 2ⁿ) for the DP plus O(n² · L) for the overlaps.

<!-- code: bitmask_tsp -->

## The general form

*Best ordering of a small set: DP over subsets with the last element.*

- 943 Find the Shortest Superstring (maximise overlaps).
- 847 Shortest Path Visiting All Nodes (BFS on the same state space).
- 1879 Minimum XOR Sum of Two Arrays, 1947 (assignment by mask).
- 526 Beautiful Arrangement, 996 Number of Squareful Arrays (count orderings).
- 1125 Smallest Sufficient Team.

## Edge cases

- A single word.
- No overlaps at all (plain concatenation in any order).
- Overlaps that form a cycle (one of them must be given up).
- Words overlapping in both directions.

## Related problems

- 847 Shortest Path Visiting All Nodes, 996 Number of Squareful Arrays, 1125.
