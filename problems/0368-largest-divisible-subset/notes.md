## The task

From a set of distinct positive integers, return a largest subset in which **every pair** `(a, b)` satisfies
`a % b == 0` or `b % a == 0`. Any largest subset is accepted.

## Background

**From "every pair" to "a chain".** A condition on all pairs looks expensive. Sorting makes it local: write the
subset in increasing order, `s₁ < s₂ < … < s_k`. If each element divides the **next** one, then by
**transitivity** of divisibility each element divides all later ones, so every pair is fine. Conversely, in a
valid subset the smaller of two elements must divide the larger, so neighbours in sorted order divide each
other. Therefore:

```text
valid subset   ⟺   a chain  s₁ | s₂ | … | s_k   in the sorted array
```

**The DP: longest chain ending at each element.** This is the O(n²) LIS of problem 300 with the relation
"divides" in place of "less than":

```text
len[i] = 1 + max( len[j]  for j < i with a[i] % a[j] == 0 ),   or 1
```

To extend a chain it is enough to test its **largest** element `a[j]`: if `a[j]` divides `a[i]`, so does
everything below it in the chain.

**Returning the subset, not just its size.** Store with each element the index of its **predecessor** in the
best chain (`prev[i]`), remember where the longest chain ends, and walk the links backwards. Parent pointers
are the standard way to recover an optimal solution from a DP that was computed for its value: the same device
prints an actual LIS, an edit script (72), or a shortest path (BFS / Dijkstra).

**Why the LIS speed-up does not apply.** The O(n log n) LIS relies on a *total* order (any two values are
comparable). Divisibility is only a **partial** order (2 and 3 are unrelated), so the "smallest tail per length"
argument breaks down. The quadratic DP is the intended solution (n ≤ 1000).

## Approaches

### 1. Sort; longest divisibility chain ending at each number, with parent links

**Complexity.** O(n²) time, O(n) space.

<!-- code: sort_chain_dp -->

## The general form

See the table in [problem 300](../0300-longest-increasing-subsequence/README.md): *longest chain under a
relation that is transitive*, after sorting so that the relation only points forwards.

- 368 Largest Divisible Subset (divides; return the chain).
- 1048 Longest String Chain (predecessor words; sort by length, hash lookups).
- 354 Russian Doll Envelopes, 1691 Maximum Height by Stacking Cuboids (domination in several coordinates).
- 2901 Longest Unequal Adjacent Groups Subsequence II (reconstruct with parent links).
- 1027 Longest Arithmetic Subsequence (the state needs the difference as well).

## Edge cases

- One element.
- No pair divides (any single element is a largest subset).
- The number 1 (it divides everything and starts every chain).
- Unsorted input.

## Related problems

- 300 Longest Increasing Subsequence, 1048 Longest String Chain, 354 Russian Doll Envelopes, 2901.
