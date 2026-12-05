## The task

Build a trie (prefix tree) of the words. You may order each node's children freely. A pre-order walk lists the words (a node's own word first, then its
children's subtrees in order). Count the pairs listed in the opposite order to `target`, and make that count as small as possible.

## Background

**Three kinds of inverted pairs.** For two words, look at the deepest node whose subtree holds both:

- Both inside the same child subtree: that child decides, so handle it there (recursion).
- One is the node's own word: it always comes first, so these pairs are fixed. Count the words below it that come earlier in `target`.
- They are in two different child subtrees `A` and `B`: the count only depends on whether `A` comes before `B`. If it does, the cost is the number of
  pairs `(a in A, b in B)` with `a` later in `target` than `b`. Sorted position lists give this with two pointers.

**Best order of the children.** A node has at most 10 children (letters `a` to `j`), so a DP over subsets finds the cheapest order: add one child at a
time after all the children placed so far, paying its costs against them.

## Approaches

### 1. Inversions split into three kinds: inside a child's subtree (solved there), a word node against the words below it (fixed), and between two child subtrees (depends only on which goes first); count those pair costs from sorted position lists, and choose the best order of at most 10 children with a DP over subsets

**Complexity.** O(L · 10 + nodes · 2¹⁰ · 10), with `L` the total length of the words.

<!-- code: order_children_by_subset_dp -->

## The general form

*Ordering blocks to minimise pairwise costs: when there are few blocks, DP over subsets of blocks.*

- 4077 Minimize Inversions in a Prefix Tree.
- 2246 Longest Path With Different Adjacent Characters.

## Edge cases

- A word that is a prefix of another (its node has a word and children).
- One child (nothing to order).

## Related problems

- 208.
