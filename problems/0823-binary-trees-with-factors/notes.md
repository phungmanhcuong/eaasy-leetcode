## The task

Given distinct integers greater than 1, count the binary trees that can be built from them (each value may be
used any number of times) in which every non-leaf node equals the **product of its two children**. Answer
modulo 10⁹ + 7.

## Background

**Count trees by their root.** Let `trees(x)` be the number of valid trees whose root is `x`. A tree is either
the single node `x`, or `x` with a left subtree rooted at `a` and a right subtree rooted at `b` with
`a · b = x`, the two subtrees chosen independently:

```text
trees(x) = 1 + Σ over ordered pairs (a, b) in the array with a · b = x of   trees(a) · trees(b)
answer   = Σ trees(x) over all x in the array
```

*Ordered* pairs: swapping different children gives a different tree, so `(2, 3)` and `(3, 2)` both count;
`(a, a)` counts once.

**Order of evaluation.** All values exceed 1, so both children are **smaller** than the parent. Sorting the
array and processing it in increasing order guarantees that `trees(a)` and `trees(b)` are ready: a DP over a
DAG in topological order, where the order is simply numeric.

**Finding the factor pairs.** For each `x`, try every smaller array element `a` that divides `x` and look up
the cofactor `x / a` in a hash map: O(n) per element, O(n²) in total for n ≤ 1000. (Iterating `a` over all
smaller elements produces each ordered pair exactly once, as the left child.)

**Modulo.** Products of two residues need 64-bit arithmetic before reduction.

**Pattern.** *The count for an item is 1 plus a sum of products of counts of smaller items that combine into
it*: 96 (unique BSTs: Catalan numbers by root), 241 (ways to parenthesise), 894 (all full binary trees),
1569.

## Approaches

### 1. Sort; the number of trees rooted at x is 1 plus the sum over factor pairs a * b = x of trees(a) * trees(b)

**Complexity.** O(n²) time, O(n) space.

<!-- code: sorted_dp_factor_pairs -->

## The general form

*Count structures by their root, multiplying the counts of the independent parts:*

- 823 Binary Trees With Factors (children multiply to the root).
- 96 Unique Binary Search Trees (left size × right size).
- 894 All Possible Full Binary Trees, 241 Different Ways to Add Parentheses.
- 1569 Number of Ways to Reorder Array to Get Same BST (with binomial interleavings).
- 377 Combination Sum IV (ordered compositions).

## Edge cases

- No factor relations at all (one tree per value).
- A value with a square root in the array (`a · a`: counted once).
- Unsorted input.
- Large counts (the modulus).

## Related problems

- 96 Unique Binary Search Trees, 894 All Possible Full Binary Trees, 1569.
