## The task

Return every structurally different binary search tree that stores exactly the keys 1 … n.

## Background

**A search tree is decided by its root, recursively.** In a binary search tree all keys smaller than the root
are in the left subtree and all larger keys in the right. So choosing the root `r` splits the sorted keys
`lo … hi` into two independent smaller problems:

```text
trees(lo, hi) = { node(r, L, R) : r in lo..hi,  L in trees(lo, r−1),  R in trees(r+1, hi) }
trees(lo, hi) = { empty tree }      when lo > hi
```

Every left result can be combined with every right result: a **product** per root, a **union** over roots. The
count obeys the same recurrence, `C(n) = Σ C(i−1)·C(n−i)`, the **Catalan numbers** 1, 2, 5, 14, 42, 132, 429,
1430 (n = 1 … 8), exactly as for balanced bracket strings in problem 22: a bracket string `( A ) B` and a tree
`node(L, R)` are the same recursive shape.

**The base case returns a list containing "nothing", not an empty list.** With an empty list the loops over
`lefts × rights` would run zero times and a node with a missing child would never be built. The empty range has
exactly **one** tree, the empty one, just as the empty string was the one bracket string with zero pairs.

**"Divide by the root" is interval DP on a sorted key range.** Sub-problems are ranges `(lo, hi)`; there are
O(n²) of them. Without a memo the same range is rebuilt many times.

## Approaches

### 1. Recursion over a range of keys: every key as the root

**Complexity.** The output has Catalan(n) trees of n nodes each; building them costs O(n · Catalan(n)) time and
memory (n ≤ 8: 1430 trees).

**Choose it when** asked this question; each returned tree owns all its nodes.

<!-- code: recursive_ranges -->

### 2. The same with a memo per range (subtrees shared)

Cache the list for each `(lo, hi)`. Trees for a larger range then point to the *same* subtree objects.

**Complexity.** Only one new node per result tree is allocated; the total number of nodes drops from
n · Catalan(n) to about Σ over ranges of their Catalan count.

**Choose it when** the trees are read-only. Sharing is unsafe if a caller later modifies one tree, since the
change would show up in others; say so when you use it.

<!-- code: memo_ranges -->

## The general form

*Build every object that has a "root" splitting it into two independent parts:*

| Problem | Root choice | Parts |
|---|---|---|
| 95 Unique Binary Search Trees II | the root key | smaller keys, larger keys |
| 96 Unique Binary Search Trees | the same, counting | product of counts |
| 22 Generate Parentheses | the partner of the first bracket | inside, after |
| 241 Different Ways to Add Parentheses | the operator applied last | left expression, right expression |
| 894 All Possible Full Binary Trees | size of the left subtree | left, right |

## Edge cases

- n = 1.
- The empty subtree as a list with one `null` element.
- The number of results must be the Catalan number (5 for n = 3, 14 for n = 4).

## Related problems

- 96 Unique Binary Search Trees, 894 All Possible Full Binary Trees, 241 Different Ways to Add Parentheses,
  98 Validate Binary Search Tree.
