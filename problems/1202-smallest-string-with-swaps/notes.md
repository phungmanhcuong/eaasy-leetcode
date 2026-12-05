## The task

Any of the given index pairs may be swapped, any number of times. Return the lexicographically smallest
string obtainable.

## Background

**Swaps along a connected set of positions can produce every arrangement.** Treat positions as nodes and
allowed swaps as edges. Within a connected component, any two positions can be exchanged by a sequence of
swaps along a path, and transpositions generate all permutations: the characters of a component can be
rearranged **arbitrarily**; characters never leave their component.

**So:** for each component, sort its characters and assign them to its positions in increasing order. The
components are independent, and making each as small as possible at its earliest positions gives the
smallest string overall.

**Finding the components.** Union-find over the pairs (or DFS on the graph). Collect the positions of each
root (scanning `i` from 0 gives them in increasing order).

**Cost.** Near-linear for the unions plus sorting inside the components: O(n log n) in total; counting sort
per component (26 letters) makes it O(n + 26 · components).

**The principle "connected by swaps ⇒ freely permutable"** returns in 1722 (minimise Hamming distance
after swaps: compare multisets per component), 2948 (make the smallest array by swapping within a limit:
components of the sorted order), 839, 1061, 765.

## Approaches

### 1. Union the swappable positions; inside each component sort the characters and write them back in increasing position

**Complexity.** O((n + pairs) · α(n) + n log n) time, O(n) space.

<!-- code: union_find_and_sort_groups -->

## The general form

*Elements exchangeable within connected groups: find the groups, optimise inside each independently.*

- 1202 Smallest String With Swaps.
- 1722 Minimize Hamming Distance After Swap Operations.
- 2948 Make Lexicographically Smallest Array by Swapping Elements.
- 1061 Lexicographically Smallest Equivalent String.
- 721 Accounts Merge.

## Edge cases

- No pairs (unchanged).
- Pairs `[i, i]` and repeated pairs.
- Components whose positions are interleaved.
- One big component (the sorted string).

## Related problems

- 1722, 2948, 547 Number of Provinces.
