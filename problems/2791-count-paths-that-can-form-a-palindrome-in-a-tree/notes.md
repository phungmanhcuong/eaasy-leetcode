## The task

A tree is rooted at 0. The edge from node `i` to its parent carries the letter `s[i]`. Count the pairs of nodes `u < v` whose
path letters can be rearranged into a palindrome.

## Background

**Palindrome check by parity.** Letters can form a palindrome when at most one letter appears an odd number of times. So only
the parity (even/odd) of each letter matters: a 26-bit mask.

**Masks from the root.** Let `mask[v]` be the parities on the path from the root to `v`. The shared part of the paths from
the root to `u` and to `v` appears twice and cancels out, so the path `u – v` has parities `mask[u] XOR mask[v]`.

**Counting pairs.** Visit the nodes in any order. For each node, count earlier nodes with the same mask (all even) or a mask
one bit away (one odd letter): 27 lookups.

## Approaches

### 1. Give each node a 26-bit mask: the parity of each letter on its path from the root; a path u-v can be rearranged into a palindrome when mask[u] XOR mask[v] has at most one bit; count earlier nodes with the same mask or one bit off

**Complexity.** O(26 n).

<!-- code: root_masks -->

## The general form

*"Can a path be rearranged into a palindrome": parity masks from the root; a path is the XOR of two masks.*

- 2791 Count Paths That Can Form a Palindrome in a Tree.
- 1915 Number of Wonderful Substrings.

## Edge cases

- A parent with a bigger index than its child.

## Related problems

- 1915.
