## The task

Count the non-empty sets of tree nodes with no node next to its parent, whose values add up to a multiple of `k`. Return the count modulo 10⁹ + 7.

## Background

**Tree DP with remainders.** For each node keep two tables indexed by (sum mod `k`):

- `skip[v][r]`: sets inside `v`'s subtree that do not use `v` (the empty set included);
- `take[v][r]`: sets that use `v`.

**Joining a child.** If the parent is skipped, the child may be skipped or taken: combine with `skip + take` of the child. If the parent is taken, the
child must be skipped: combine with the child's `skip`. "Combine" adds remainders mod `k`, like multiplying two polynomials.

Every parent has a smaller label than its children, so going from the last node down to node 1 finishes each child before its parent. The answer is
`skip[0][0] + take[0][0] − 1` (the empty set is removed).

## Approaches

### 1. For each node keep two tables over sum mod k: subsets of its subtree that skip it and that take it; a child joins its parent by combining remainders, where a taken parent can only use the child's 'skip' table; the answer is the remainder-0 count at the root minus the empty set

**Complexity.** O(n · k²).

<!-- code: take_or_skip_by_remainder -->

## The general form

*Counting independent sets on a tree with a sum rule: take/skip DP whose states also carry the sum mod k.*

- 3939 Count Non-Adjacent Subsets in a Rooted Tree.
- 337 House Robber III.

## Edge cases

- `k = 1` (every non-empty independent set counts).

## Related problems

- 337.
