## The task

Return the numbers 1 … n sorted in **dictionary order** (as if they were strings): `1, 10, 11, …, 19, 2, 20, …`.
Required: O(n) time and O(1) extra space.

## Background

**The digit tree (a trie of the numbers).** Dictionary order on decimal strings is the **preorder** of a tree in
which the children of `x` are `10x, 10x + 1, …, 10x + 9`:

```text
            (root)
     1        2    …    9
 10 11 … 19  20 … 29
100 … 109
```

A node comes before its descendants (`1` before `10`), and subtrees are visited left to right (`19…` before
`2`). Sorting strings would cost O(n log n) comparisons of strings; walking this implicit tree costs O(n).

**Recursive preorder.** `visit(x)`: output `x`, then visit `10x … 10x + 9`, pruning any value above `n`. The
recursion depth is the number of digits.

**The successor function (O(1) space).** The tree is implicit, so the "next node in preorder" can be computed
from the current number alone:

```text
if 10·cur ≤ n:        cur = 10·cur                 (first child)
else:
    while cur ends in 9, or cur == n:   cur = cur / 10      (no next sibling here: go up)
    cur = cur + 1                                           (next sibling)
```

Two reasons to climb: the last digit is 9 (it was the last child), or `cur` is `n` itself (the next sibling
would exceed `n`). The climb is amortised O(1): the walk mirrors a preorder traversal, which crosses each edge
twice.

Computing a traversal's successor directly instead of keeping a stack is the same idea as the Morris traversal
(94) and "next permutation" (31).

## Approaches

### 1. Compute each next number from the current one: go deeper, else move to the next sibling

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** the space requirement is taken literally.

<!-- code: iterative_successor -->

### 2. Preorder traversal of the digit tree

**Complexity.** O(n) time, O(log₁₀ n) recursion stack.

**Choose it when** explaining the structure; it is the clearest form.

<!-- code: dfs_preorder -->

## The general form

*Numbers 1 … n as a 10-ary trie:*

- 386 Lexicographical Numbers (traverse it).
- 440 K-th Smallest in Lexicographical Order (do not traverse: **count** the size of each subtree and skip whole
  subtrees; n up to 10⁹).
- 1415 The k-th Lexicographical String of All Happy Strings (count and skip in a trie of strings).
- 60 Permutation Sequence (the same skip-by-count on the permutation tree).
- 208 Implement Trie (the explicit structure).

## Edge cases

- n below 10 (a single level).
- n exactly a power of ten, and just above one.
- The climb when the current number ends in several 9s (`199 → 2`).
- `cur == n` in the middle of a level.

## Related problems

- 440 K-th Smallest in Lexicographical Order, 208 Implement Trie, 31 Next Permutation, 179 Largest Number.
