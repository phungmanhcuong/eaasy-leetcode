## The task

A tree has nodes labelled 1 to `n`. Count the paths (between two different nodes) that contain **exactly one** prime label.

## Background

**Cut the tree at the primes.** Remove the prime nodes. The non-prime nodes fall apart into connected pieces. Union-find builds
these pieces and their sizes.

**Every good path has one prime in it.** So count the paths around each prime `p`. Look at the non-prime pieces next to `p`,
of sizes `s₁, s₂, …`:

- Paths that start at `p` and end inside one piece: `s₁ + s₂ + …`.
- Paths that go through `p` from one piece into another: one node from each, so `s₁·s₂ + s₁·s₃ + s₂·s₃ + …`.

Going through the pieces one by one, and multiplying each size by the total of the earlier sizes, adds up both kinds.

## Approaches

### 1. Group the non-prime nodes into connected pieces (union-find); a good path has exactly one prime node, so for each prime count paths that end at it plus paths that pass through it between two different neighbouring pieces

**Complexity.** O(n log log n + n α(n)).

<!-- code: prime_hubs -->

## The general form

*Count paths with exactly one special node: cut the tree at the special nodes, then count around each of them.*

- 2867 Count Valid Paths in a Tree.
- 2421 Number of Good Paths.

## Edge cases

- One node.
- Node 1 (not a prime).

## Related problems

- 2421.
