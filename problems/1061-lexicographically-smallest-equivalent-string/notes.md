## The task

`s1[i]` and `s2[i]` are equivalent letters; equivalence is reflexive, symmetric and transitive. Replace
every letter of `baseStr` by an equivalent letter so that the result is lexicographically smallest.

## Background

**Each position is independent.** The smallest string replaces each letter by the **smallest letter of its
equivalence class**. So the task is: build the classes, know the minimum of each.

**Union-find with the minimum as root.** Standard union-find lets either root win (by rank or size). Here
the union rule is "**the smaller letter becomes the root**", so `find(c)` *is* the smallest letter
equivalent to `c`. With 26 elements, performance heuristics are irrelevant.

**Graph alternative.** Build a graph on the 26 letters, find the connected components by DFS, and record the
minimum of each component.

**Union-find with a meaningful representative** (minimum, maximum, rightmost free slot) is a small but
useful variation: 1061 (smallest member), 2421 / 1970 (processing by value), "next free position" tricks in
scheduling problems (1488, 2382).

## Approaches

### 1. Union the paired letters, always keeping the smaller letter as the root; map every letter of the base string to its root

**Complexity.** O(n + m) operations on 26 elements.

<!-- code: union_find_smallest_root -->

## The general form

See [problem 990](../0990-satisfiability-of-equality-equations/README.md): equivalence classes of
variables.

- 1061 Lexicographically Smallest Equivalent String (class minimum).
- 990 Satisfiability of Equality Equations.
- 1202 Smallest String With Swaps (sort inside each class of positions).
- 721 Accounts Merge, 839 Similar String Groups.

## Edge cases

- Letters of the base string that appear in no pair (unchanged).
- Chains of equivalences reaching `a`.
- Pairs of identical letters (no effect).

## Related problems

- 990, 1202 Smallest String With Swaps, 721.
