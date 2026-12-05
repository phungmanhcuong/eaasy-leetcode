## The task

All given strings are anagrams of each other. Two strings are *similar* if they are equal or one becomes the
other by swapping two of its letters. Strings connected through chains of similar strings form a group. Count
the groups.

## Background

**Groups under "connected through a chain" are connected components.** The strings are nodes; similarity is an
edge. Count the components with union-find or a traversal (the same step as 547 number of provinces, where the
adjacency matrix is given instead of computed).

**Testing similarity.** The strings are anagrams of equal length. A single swap changes exactly two positions,
so

```text
similar(a, b)  ⇔  a and b differ in 0 or exactly 2 positions
```

(Among anagrams, differing in exactly two positions means those two positions hold each other's letters;
differing in exactly one position is impossible.) Count mismatches and stop at the third.

**The graph is implicit.** There is no edge list; the neighbours of a string are found by testing it against
every other string: O(n²) pair tests of O(L) each. With `n ≤ 300` and `L ≤ 300` that is 13.5 million character
comparisons.

**When there are many short strings instead.** If `n` is large and `L` small, generate the `L(L − 1)/2`
single-swap neighbours of each string and look them up in a hash set: O(n · L³). Choosing between "test all
pairs" and "generate neighbours" by the relative sizes is the same trade-off as in 127 (word ladder).

**Union-find detail.** Skipping the similarity test for pairs already in the same set saves work; the number
of groups is `n` minus the number of successful unions.

## Approaches

### 1. Compare every pair of strings; union the similar ones and count the sets

**Complexity.** O(n²·L) time, O(n) space.

**Choose it when** asked this question.

<!-- code: union_find_pairs -->

### 2. Depth-first search over the implicit similarity graph

**Complexity.** O(n²·L) time, O(n) space.

**Choose it when** a traversal is preferred.

<!-- code: dfs_components -->

## The general form

See the union-find table in [problem 684](../0684-redundant-connection/README.md).

*Components of a graph whose edges are defined by a pairwise test:*

- 839 Similar String Groups (two mismatches).
- 547 Number of Provinces (adjacency matrix).
- 947 Most Stones Removed with Same Row or Column (shared row or column).
- 1202 Smallest String With Swaps, 721 Accounts Merge.
- 127 Word Ladder (edges by one substitution; shortest path instead of components).

## Edge cases

- Equal strings (similar).
- Strings that differ in three or more positions but are linked through others.
- A single string.
- Repeated letters.

## Related problems

- 547 Number of Provinces, 947, 1202 Smallest String With Swaps, 854 K-Similar Strings.
