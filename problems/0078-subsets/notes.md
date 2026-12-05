## The task

Return every subset (the power set) of a list of distinct integers, in any order.

## Background

A set of `n` elements has **2ⁿ subsets**: each element is either in or out, independently. Three ways of
organising these 2ⁿ objects give three algorithms, and each way of *seeing* the power set is reused elsewhere.

**1. A tree of growing prefixes (backtracking).** Extend the current subset only with elements at later
positions (the `start` index of problem 39). Every node of this tree, not only the leaves, is a distinct subset,
so the function records on entry. The tree has exactly 2ⁿ nodes.

**2. Binary numbers.** A subset is an n-bit number: bit `i` set means element `i` is in. Counting from 0 to
2ⁿ − 1 lists every subset once. This *bitmask* representation makes a subset a single integer, with union,
intersection and membership as `|`, `&` and a shift; it is the state encoding of "bitmask DP" over subsets
(n ≤ 20 or so).

**3. Induction on the elements (cascading).** The subsets of `{a₁ … aₖ}` are the subsets of `{a₁ … aₖ₋₁}`, each
once without and once with `aₖ`. Start from `[[]]` and double the list n times. This is the proof that the count
is 2ⁿ, turned into code.

## Approaches

### 1. Backtracking: record every node of the search tree

**Complexity.** 2ⁿ subsets, each copied in O(n): O(n · 2ⁿ). Extra space O(n).

**Choose it when** the subsets must satisfy a condition that allows pruning, or the input has duplicates (90):
both extend this version naturally.

<!-- code: backtracking -->

### 2. One subset per number from 0 to 2ⁿ − 1

**Complexity.** O(n · 2ⁿ), no recursion.

**Choose it when** `n` is small and subsets must be indexed, compared or stored compactly; or as the first step
towards subset DP.

<!-- code: bitmask -->

### 3. Double the list for each element

**Complexity.** O(n · 2ⁿ).

**Choose it when** you want the shortest code, or subsets must be built incrementally as elements arrive.

<!-- code: cascading -->

## The general form

*Enumerate all subsets, or optimise over them:*

- 90 Subsets II: duplicates → sort and skip equal values at the same level (the rule of problem 40).
- 77 Combinations: subsets of one size.
- 784 Letter Case Permutation, 17 Letter Combinations: two (or more) options per position instead of in/out.
- 1863 Sum of All Subset XOR Totals, 2044 Count Number of Maximum Bitwise-OR Subsets: fold a value along the tree.
- 698 Partition to K Equal Sum Subsets, 847 Shortest Path Visiting All Nodes, 943: DP whose state is a bitmask.
- Enumerating the sub-masks of a mask: `sub = (sub − 1) & mask`, total 3ⁿ over all masks.

## Edge cases

- The empty subset and the full set are both included.
- One element: two subsets.
- The count must be exactly 2ⁿ.

## Related problems

- 90 Subsets II, 77 Combinations, 46 Permutations, 39 Combination Sum.
