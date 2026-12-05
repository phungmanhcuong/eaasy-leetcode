## The task

Node values are digits 1–9. A root-to-leaf path is *pseudo-palindromic* if its digits can be rearranged into
a palindrome. Count such paths.

## Background

**When can digits form a palindrome?** When at most one digit appears an odd number of times (it goes in the
middle). See [problem 1400](../1400-construct-k-palindrome-strings/README.md).

**Track only odd/even per digit.** A 9-bit mask: flip bit `d` each time digit `d` appears on the path. At a
leaf, the path works when at most one bit is set. The test "at most one bit set" is
`mask & (mask − 1) == 0` (removing the lowest set bit leaves nothing).

**Related parity-mask problems:** 1371, 1177, 1915.

## Approaches

### 1. Carry a bitmask of digit parities down the tree; at a leaf the path can form a palindrome iff at most one bit is set

**Complexity.** O(n) time, O(height) space.

<!-- code: path_parity_mask -->

## The general form

See [problem 1371](../1371-find-the-longest-substring-containing-vowels-in-even-counts/README.md): parity
bitmasks.

- 1457 Pseudo-Palindromic Paths in a Binary Tree.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.
- 266 Palindrome Permutation.

## Edge cases

- A single node (1).
- Several leaves with different results.

## Related problems

- 1371, 266.
